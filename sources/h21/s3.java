package h21;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import gl.jc;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;
import wq4.u07;

/* loaded from: classes4.dex */
public class s3 extends p3 {

    /* renamed from: e */
    public static final String[] f258368e = {ht4.l0.getCreateSQLs(b5.f258121x1, "WxaAttributesTable")};

    public s3(ht4.i0 i0Var) {
        super(i0Var, "WxaAttributesTable", jc.F);
        if (!O0() || rg0.j1.u().d().o(com.tencent.mm.storage.y2.APPBRAND_SHORTCUT_URL_UPGRADE_FIXED_BOOLEAN_SYNC, false)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaAttributeDesktopURLFix", "before fix", null);
        Cursor cursorA = i0Var.a("select appInfo from WxaAttributesTable", null, 2);
        if (cursorA == null || cursorA.isClosed()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.WxaAttributeDesktopURLFix", "try fix but db not working", null);
            return;
        }
        if (cursorA.moveToFirst()) {
            LinkedList<Pair> linkedList = new LinkedList();
            do {
                String string = cursorA.getString(0);
                if (!x8.K0(string)) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        String strOptString = jSONObject.optString("Appid");
                        String strOptString2 = jSONObject.optString("RoundedSquareIconUrl");
                        if (!x8.K0(strOptString) && !x8.K0(strOptString2)) {
                            ContentValues contentValues = new ContentValues(1);
                            contentValues.put("roundedSquareIconURL", strOptString2);
                            linkedList.add(Pair.create(strOptString, contentValues));
                        }
                    } catch (Exception unused) {
                    }
                }
            } while (cursorA.moveToNext());
            cursorA.close();
            long jB = i0Var.b(Thread.currentThread().getId());
            for (Pair pair : linkedList) {
                i0Var.e("WxaAttributesTable", (ContentValues) pair.second, "appId=?", new String[]{(String) pair.first});
            }
            i0Var.h(jB);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaAttributeDesktopURLFix", "fix done", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaAttributeDesktopURLFix", "no contacts available", null);
        }
        if (!cursorA.isClosed()) {
            cursorA.close();
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.APPBRAND_SHORTCUT_URL_UPGRADE_FIXED_BOOLEAN_SYNC, Boolean.TRUE);
    }

    public static void X1(s3 s3Var, b5 b5Var) {
        s3Var.getClass();
        if (rg0.j1.a()) {
            com.tencent.mm.plugin.appbrand.appusage.c2 c2Var = new com.tencent.mm.plugin.appbrand.appusage.c2();
            if (x8.K0(b5Var.field_appId)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaAttrStorageWC", "update mess info, appId is null", null);
                return;
            }
            c2Var.field_appId = b5Var.field_appId;
            try {
                JSONObject jSONObject = new JSONObject(b5Var.field_appInfo);
                c2Var.field_wechatPluginApp = jSONObject.optInt("WechatPluginApp", 0);
                c2Var.field_appServiceType = jSONObject.optInt("AppServiceType", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaAttrStorageWC", "parse app info json error", e16);
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(b5Var.field_dynamicInfo).optJSONObject("NewSetting");
                if (jSONObjectOptJSONObject != null) {
                    c2Var.field_maxFileStorageSize = jSONObjectOptJSONObject.optInt("Uint32MaxFileStorageSizeInMB", 10);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaAttrStorageWC", "can't fetch new setting field from json", null);
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaAttrStorageWC", "parse dynamic info json error", e17);
            }
            com.tencent.mm.plugin.appbrand.appusage.d2 d2Var = (com.tencent.mm.plugin.appbrand.appusage.d2) h9.Ma(com.tencent.mm.plugin.appbrand.appusage.d2.class);
            d2Var.getClass();
            if (x8.K0(c2Var.field_appId)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMessInfoStorage", "update info, appId is null", null);
                return;
            }
            boolean z16 = d2Var.get(c2Var, new String[0]);
            c2Var.field_appId = c2Var.field_appId;
            c2Var.field_wechatPluginApp = c2Var.field_wechatPluginApp;
            c2Var.field_appServiceType = c2Var.field_appServiceType;
            c2Var.field_maxFileStorageSize = c2Var.field_maxFileStorageSize;
            if (z16) {
                d2Var.update(c2Var, new String[0]);
            } else {
                d2Var.insert(c2Var);
            }
        }
    }

    @Override // h21.p3, ht4.l0, ht4.g0
    /* renamed from: R0 */
    public boolean delete(b5 b5Var, boolean z16, String... strArr) {
        b5 b5VarG1;
        if (x8.K0(b5Var.field_username)) {
            b5VarG1 = null;
        } else {
            b5Var.field_usernameHash = b5Var.field_username.hashCode();
            b5VarG1 = G1(b5Var.field_username, "appId");
        }
        boolean zDelete = super.delete(b5Var, z16, strArr);
        if (zDelete && b5VarG1 != null && !x8.K0(b5VarG1.field_appId)) {
            ((com.tencent.mm.plugin.appbrand.appusage.d2) h9.Ma(com.tencent.mm.plugin.appbrand.appusage.d2.class)).O0(b5VarG1.field_appId);
        }
        return zDelete;
    }

    @Override // ht4.q0, ht4.j0
    public void add(ht4.o0 o0Var) {
        super.add("MicroMsg.WxaAttrStorageWC.WORKER", o0Var);
    }

    public void c2(b5 b5Var) {
        boolean z16;
        if (rg0.j1.a()) {
            String str = b5Var.field_username;
            String str2 = b5Var.field_nickname;
            String str3 = b5Var.field_bigHeadURL;
            String str4 = b5Var.field_smallHeadURL;
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(str);
            boolean z17 = false;
            boolean z18 = true;
            if (q0VarQ0 == null) {
                q0VarQ0 = new com.tencent.mm.modelavatar.q0();
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z19 = x8.f182599a;
            if (!(str4 == null ? "" : str4).equals(q0VarQ0.d())) {
                q0VarQ0.f66413d = str4;
                z16 = true;
            }
            if (!(str3 != null ? str3 : "").equals(q0VarQ0.c())) {
                q0VarQ0.f66414e = str3;
                z16 = true;
            }
            if (z16) {
                q0VarQ0.f66410a = str;
                q0VarQ0.f66415f = 1;
                q0VarQ0.f66418i = 31;
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.b1.ma().x0(q0VarQ0);
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            if (d3VarN == null) {
                d3VarN = new com.tencent.mm.storage.d3();
            }
            if (((int) d3VarN.f61774x2) == 0) {
                d3VarN.c2(str);
                z17 = true;
            }
            if (str2.equals(d3VarN.S0())) {
                z18 = z17;
            } else {
                d3VarN.U1(str2);
                try {
                    d3VarN.W1(yy0.k.b(str2));
                } catch (UnsatisfiedLinkError unused) {
                }
                try {
                    d3VarN.X1(yy0.k.a(str2));
                } catch (UnsatisfiedLinkError unused2) {
                }
            }
            if (z18) {
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m0(d3VarN);
            }
        }
    }

    @Override // h21.p3
    public boolean e1(String str, com.tencent.mm.protobuf.g gVar, List list, boolean z16) {
        if (!rg0.j1.b().f345558p) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorageWC", "flushAttrs username[%s], account().isInitializedNotifyAllDone()==FALSE", str);
            return false;
        }
        boolean zE1 = super.e1(str, gVar, list, z16);
        if (zE1) {
            ((rd5.t0) rd5.t0.f344539d).h(new t3(this, str), "MicroMsg.WxaAttrStorageWCTHREAD_TAG_POST_FLUSH_ATTRS");
        }
        return zE1;
    }

    @Override // h21.p3
    public boolean x0(final b5 b5Var, final u07 u07Var) {
        boolean zX0 = super.x0(b5Var, u07Var);
        if (zX0 && "WxaAppInfo".equals(u07Var.f411212d)) {
            String str = b5Var.field_appId;
            String str2 = u07Var.f411213e;
            ((rd5.t0) rd5.t0.f344539d).h(new u3(this, str2, str), "MicroMsg.WxaAttrStorageWCTHREAD_TAG_POST_FLUSH_ATTRS");
        } else if (zX0 && "PassThroughInfo".equals(u07Var.f411212d) && !TextUtils.isEmpty(u07Var.f411213e)) {
            ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: h21.s3$$a
                @Override // java.lang.Runnable
                public final void run() {
                    u07 u07Var2 = u07Var;
                    b5 b5Var2 = b5Var;
                    try {
                        String strOptString = new JSONObject(u07Var2.f411213e).optString("expt_info");
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        ((d3) h9.Ma(d3.class)).R0(b5Var2.field_appId, strOptString, a3.f258107g);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorageWC", "try updateExptInfo from attr(%s), get exception:%s", b5Var2.field_appId, e16);
                    }
                }
            }, "MicroMsg.WxaAttrStorageWCTHREAD_TAG_POST_FLUSH_ATTRS");
        }
        return zX0;
    }
}
