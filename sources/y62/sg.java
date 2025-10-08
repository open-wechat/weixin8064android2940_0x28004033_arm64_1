package y62;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.g21;
import wq4.gk1;
import wq4.ik1;
import wq4.iy2;
import wq4.ly2;
import wq4.ny2;
import wq4.ok1;
import wq4.v61;
import wq4.w61;
import wq4.yw3;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class sg extends d72.b {
    public final oh5.g A;
    public final oh5.g B;

    /* renamed from: m */
    public final String f431695m;

    /* renamed from: n */
    public final String f431696n;

    /* renamed from: o */
    public final String f431697o;

    /* renamed from: p */
    public final String f431698p;

    /* renamed from: q */
    public final String f431699q;

    /* renamed from: r */
    public final String f431700r;

    /* renamed from: s */
    public final String f431701s;

    /* renamed from: t */
    public final String f431702t;

    /* renamed from: u */
    public kotlinx.coroutines.q2 f431703u;

    /* renamed from: v */
    public com.tencent.mm.plugin.lite.s f431704v;

    /* renamed from: w */
    public final HashMap f431705w;

    /* renamed from: x */
    public oh5.l f431706x;

    /* renamed from: y */
    public com.tencent.mm.plugin.lite.r f431707y;

    /* renamed from: z */
    public Runnable f431708z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431695m = "LiveGameTeamUpController";
        this.f431696n = "closeSheetDone";
        this.f431697o = "closeSheet";
        this.f431698p = "closePlayTogetherActionSheet";
        this.f431699q = "joinByTeamCondition";
        this.f431700r = "setTeamConditon";
        this.f431701s = "getLiveCookies";
        this.f431702t = "init_data";
        this.f431705w = new HashMap();
        this.A = oh5.h.a(new ig(this));
        this.B = oh5.h.a(new jg(this));
    }

    public static final void N3(sg sgVar) {
        sgVar.getClass();
        Iterator it = ((ArrayList) ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).sb(sgVar.V3())).iterator();
        while (it.hasNext()) {
            Long l16 = (Long) it.next();
            Intent intent = new Intent();
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            kotlin.jvm.internal.o.d(l16);
            long jLongValue = l16.longValue();
            ((com.tencent.mm.feature.lite.i) g0Var).getClass();
            LiteAppCenter.closeWindow(jLongValue, intent);
        }
        Runnable runnable = sgVar.f431708z;
        if (runnable != null) {
            ah0.v.W(runnable);
        }
        sgVar.f431708z = null;
    }

    public static final void O3(sg sgVar, JSONObject jSONObject) throws JSONException {
        sgVar.S3(null);
        if (jSONObject.optBoolean("isCancelPromoting", false)) {
            return;
        }
        String strOptString = jSONObject.optString("toastWording", "");
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        tw4.u7.h(sgVar.B3(), strOptString);
        com.tencent.mm.sdk.platformtools.m2.j(sgVar.f431695m, "toastMsg: " + strOptString, null);
    }

    public static final void P3(sg sgVar, JSONObject jSONObject) {
        oh5.f0 f0Var;
        sgVar.getClass();
        boolean zHas = jSONObject.has("joinTeamMode");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        HashMap map = sgVar.f431705w;
        if (zHas) {
            int iOptInt = jSONObject.optInt("joinTeamMode");
            dg dgVar = (dg) map.get(sgVar.U3());
            if (dgVar != null) {
                dgVar.f430460a = Integer.valueOf(iOptInt);
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                map.put(sgVar.U3(), new dg(Integer.valueOf(iOptInt), null));
            }
            ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) sgVar.business(zd2.z0.class)).f444365i).getValue();
            zw2 zw2Var = ny2Var != null ? (zw2) ny2Var.getCustom(1) : null;
            if (zw2Var != null) {
                zw2Var.set(12, Integer.valueOf(iOptInt));
            }
        }
        if (jSONObject.has("gameTeamUpSpecialGiftSettingDetail")) {
            String strOptString = jSONObject.optString("gameTeamUpSpecialGiftSettingDetail");
            ly2 ly2Var = new ly2();
            byte[] bArrDecode = Base64.decode(strOptString, 2);
            if (bArrDecode == null) {
                ly2Var = null;
            } else {
                try {
                    ly2Var.parseFrom(bArrDecode);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            dg dgVar2 = (dg) map.get(sgVar.U3());
            if (dgVar2 != null) {
                dgVar2.f430461b = ly2Var;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                map.put(sgVar.U3(), new dg(null, ly2Var));
            }
        }
    }

    public static final boolean Q3(sg sgVar, JSONObject jSONObject) throws JSONException {
        ok1 ok1Var;
        sgVar.getClass();
        String strOptString = jSONObject.optString("giftId");
        String strOptString2 = jSONObject.optString("gameTeamInfo");
        ok1 ok1Var2 = new ok1();
        byte[] bArrDecode = Base64.decode(strOptString2, 2);
        if (bArrDecode == null) {
            ok1Var = null;
        } else {
            try {
                ok1Var2.parseFrom(bArrDecode);
                ok1Var = ok1Var2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        boolean zOptBoolean = jSONObject.optBoolean("ignoreInTeamingUp");
        if (md2.j4.f304079a.E()) {
            Context contextB3 = sgVar.B3();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextB3);
            b4Var.f198353c = "ignoreInTeamingUp = " + zOptBoolean;
            b4Var.c();
        }
        if (ok1Var == null) {
            return false;
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = ok1Var.getInteger(0);
        StringBuilder sb6 = new StringBuilder("[onTeamUpClick] teamInfo, status = ");
        sb6.append(f0Var.f292775d);
        sb6.append(", ignoreInTeamingUp = ");
        sb6.append(zOptBoolean);
        sb6.append(", teamUpMode = ");
        iy2 iy2Var = (iy2) ok1Var.getCustom(24);
        sb6.append(iy2Var != null ? Integer.valueOf(iy2Var.getInteger(1)) : "null");
        com.tencent.mm.sdk.platformtools.m2.j(sgVar.f431695m, sb6.toString(), null);
        if (zOptBoolean) {
            f0Var.f292775d = 2;
        }
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            tw4.u7.g(sgVar.B3(), sgVar.B3().getResources().getString(R.string.e4w));
            return false;
        }
        int i17 = f0Var.f292775d;
        if (i17 != 1 && i17 != 2) {
            if (i17 != 3 && i17 != 4) {
                return false;
            }
            new g32.a(((zd2.x0) sgVar.business(zd2.x0.class)).f444313m, ((zd2.x0) sgVar.business(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) sgVar.business(zd2.x0.class)).f444314n), "", ((zd2.v0) sgVar.business(zd2.v0.class)).f444185n).j().K(new mg(sgVar));
            Context contextB32 = sgVar.B3();
            int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(contextB32);
            com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
            Context contextB33 = sgVar.B3();
            iy2 iy2Var2 = (iy2) ok1Var.getCustom(24);
            b4Var2.f198353c = b3Var.i(contextB33, iy2Var2 != null ? iy2Var2.getInteger(1) : 0);
            b4Var2.c();
            return false;
        }
        ng ngVar = new ng(sgVar, ok1Var, f0Var, ((zd2.v0) sgVar.business(zd2.v0.class)).f444216s2, strOptString);
        iy2 iy2Var3 = (iy2) ok1Var.getCustom(24);
        if (iy2Var3 != null && iy2Var3.getInteger(1) == 9) {
            if ((strOptString == null || strOptString.length() == 0) || md2.k4.f304092a.i2(ok1Var, strOptString)) {
                sgVar.S3(null);
            }
            ah0.v.W(ngVar);
        } else {
            iy2 iy2Var4 = (iy2) ok1Var.getCustom(24);
            if (iy2Var4 != null && iy2Var4.getInteger(1) == 4) {
                z = true;
            }
            if (z) {
                sgVar.S3(ngVar);
            } else {
                sgVar.S3(null);
                ah0.v.W(ngVar);
            }
        }
        return true;
    }

    public final void R3() {
        View viewT3 = T3();
        if (viewT3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewT3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController", "checkLocation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewT3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewT3, "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController", "checkLocation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewT32 = T3();
        if (viewT32 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(viewT32, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController", "checkLocation", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewT32.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(viewT32, "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController", "checkLocation", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View viewT33 = T3();
        if (viewT33 != null) {
            viewT33.post(new gg(this));
        }
    }

    public final void S3(Runnable runnable) throws JSONException {
        this.f431708z = runnable;
        StringBuilder sb6 = new StringBuilder("[notifyLiteAppEvent] event:");
        String str = this.f431697o;
        sb6.append(str);
        sb6.append(", data:");
        sb6.append((String) null);
        String string = sb6.toString();
        String str2 = this.f431695m;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_name", str);
        String string2 = jSONObject.toString();
        try {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "invokeLiteApp actionName:frontend/onLiveEvent, query:" + string2, null);
            if (V3().length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e(str2, "invokeLiteApp return", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "invokeLiteApp actionName:frontend/onLiveEvent dispatch", null);
                if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).we(V3())) {
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).lb(V3(), "frontend/onLiveEvent", string2);
                } else {
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).hb(V3(), 10, false, 10L, new kg(this, "frontend/onLiveEvent", string2));
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "invokeLiteApp error: " + th6.getMessage(), null);
        }
        kotlinx.coroutines.q2 q2Var = this.f431703u;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f431703u = ld2.u.p(this, null, null, new hg(this, null), 3, null);
    }

    public final View T3() {
        View viewG3 = G3(R.id.ro9, R.id.ro_);
        if (viewG3 == null) {
            return null;
        }
        viewG3.setOnTouchListener(new fg(this));
        return viewG3;
    }

    public final String U3() {
        String string;
        zw2 zw2Var;
        if (((zd2.v0) business(zd2.v0.class)).P4()) {
            ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444365i).getValue();
            if (ny2Var == null || (zw2Var = (zw2) ny2Var.getCustom(1)) == null || (string = zw2Var.getString(0)) == null) {
                return "";
            }
        } else {
            gk1 gk1Var = ((zd2.v0) business(zd2.v0.class)).f444216s2;
            if ((gk1Var == null || (string = gk1Var.getString(2)) == null) && (string = ((zd2.x0) business(zd2.x0.class)).f444317q.getString(22)) == null) {
                return "";
            }
        }
        return string;
    }

    public final String V3() {
        yw3 lite_app_info;
        FinderJumpInfo finderJumpInfoP4 = ((zd2.v0) business(zd2.v0.class)).p4();
        String string = (finderJumpInfoP4 == null || (lite_app_info = finderJumpInfoP4.getLite_app_info()) == null) ? null : lite_app_info.getString(0);
        return string == null ? "" : string;
    }

    public final void W3(boolean z16, String giftId) throws JSONException {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        boolean zA1 = md2.k4.f304092a.A1();
        String str = this.f431695m;
        if (zA1) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[notifyGiftSendEnd] anchor return", null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z16);
        jSONObject.put("giftId", giftId);
        if (md2.j4.f304079a.E()) {
            Context contextB3 = B3();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextB3);
            b4Var.f198353c = "\u4e00\u8d77\u73a9\u9001\u793c\u7ed3\u679c\u56de\u8c03: " + z16;
            b4Var.c();
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "[notifyGiftSendEnd]  sendGiftResultCallBackId:" + this.f431706x + ", json:" + jSONObject, null);
        oh5.l lVar = this.f431706x;
        if (lVar != null) {
            long jLongValue = ((Number) lVar.f319907d).longValue();
            int iIntValue = ((Number) lVar.f319908e).intValue();
            com.tencent.mm.plugin.lite.s sVar = this.f431704v;
            if (sVar != null) {
                sVar.c(jLongValue, iIntValue, jSONObject.toString());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x032e  */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X3(wq4.ey3 r29, android.os.Bundle r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 980
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.sg.X3(wq4.ey3, android.os.Bundle):void");
    }

    public final void Y3(com.tencent.mm.plugin.lite.s sVar) {
        try {
            if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).we(V3())) {
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jd(V3());
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f431695m, "[onViewUnmount] e: " + th6.getMessage(), null);
        }
        this.f431704v = sVar;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        this.f431705w.clear();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        super.onLiveMsg(g21Var);
        View viewT3 = T3();
        boolean z16 = false;
        if (viewT3 != null && viewT3.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            R3();
        }
        ((zd2.v0) business(zd2.v0.class)).v6(g21Var != null ? (FinderJumpInfo) g21Var.getCustom(45) : null);
        if (((zd2.v0) business(zd2.v0.class)).U5 == null) {
            ((zd2.v0) business(zd2.v0.class)).u6(new ik1());
        }
        ik1 ik1Var = ((zd2.v0) business(zd2.v0.class)).U5;
        if (ik1Var == null) {
            return;
        }
        ik1Var.set(1, g21Var != null ? (FinderJumpInfo) g21Var.getCustom(45) : null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        com.tencent.mm.plugin.finder.live.plugin.v5 v5Var;
        w61 w61Var;
        super.onLiveStart(v61Var);
        ((zd2.v0) business(zd2.v0.class)).v6((v61Var == null || (w61Var = (w61) v61Var.getCustom(85)) == null) ? null : (FinderJumpInfo) w61Var.getCustom(8));
        if (!md2.k4.f304092a.A1() || (v5Var = (com.tencent.mm.plugin.finder.live.plugin.v5) E3(com.tencent.mm.plugin.finder.live.plugin.v5.class)) == null) {
            return;
        }
        Context contextB3 = B3();
        Activity activity = contextB3 instanceof Activity ? (Activity) contextB3 : null;
        v5Var.s1(activity != null ? activity.getIntent() : null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = (com.tencent.mm.plugin.finder.live.view.k0) pluginLayout;
        ((zd2.v0) business(zd2.v0.class)).f444168j3.observe(k0Var, new og(this));
        if (md2.k4.f304092a.A1()) {
            return;
        }
        ((zd2.v0) business(zd2.v0.class)).f444260z2.observe(k0Var, new pg(this));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f431707y = null;
        kotlinx.coroutines.q2 q2Var = this.f431703u;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f431703u = null;
        Y3(null);
        this.f431706x = null;
        this.f431708z = null;
    }
}
