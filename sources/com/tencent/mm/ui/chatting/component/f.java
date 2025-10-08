package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

@ym.c(exportInterface = hx4.b.class)
/* loaded from: classes7.dex */
public class f extends a implements hx4.b {

    /* renamed from: e, reason: collision with root package name */
    public ee4.a f187353e = null;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.chatting.nd f187354f = null;

    /* renamed from: g, reason: collision with root package name */
    public final ht4.o0 f187355g = new b(this);

    /* renamed from: h, reason: collision with root package name */
    public final ht4.o0 f187356h = new c(this);

    /* renamed from: i, reason: collision with root package name */
    public final i73.j f187357i = new d(this);

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        ee4.a aVarC = ee4.a.c(this.f186947d.s().h1(), 1);
        this.f187353e = aVarC;
        aVarC.a(1, this.f186947d.s().h1());
        i73.i iVar = (i73.i) bv4.n0.c(i73.i.class);
        i73.j taskListener = this.f187357i;
        ll.o oVar = (ll.o) iVar;
        oVar.getClass();
        kotlin.jvm.internal.o.g(taskListener, "taskListener");
        us4.i.d((LifecycleScope) ((oh5.n) oVar.f298665m).getValue(), null, new ll.h(oVar, taskListener, null), 1, null);
        com.tencent.mm.pluginsdk.model.app.l5.aa().add(this.f187355g);
        com.tencent.mm.pluginsdk.model.app.l5.ga().add(this.f187356h);
        if (this.f187354f == null) {
            this.f187354f = new com.tencent.mm.ui.chatting.nd(this.f186947d);
        }
        com.tencent.mm.ui.chatting.nd.f189801d.a(this.f187354f, null);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        l0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        l0();
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        if (i16 == 210) {
            if (i17 == -1) {
                k0(sn0.g0.ch(intent.getStringExtra("App_MsgTalker"), intent.getLongExtra("App_MsgId", 0L)), null);
                return;
            }
            return;
        }
        if (i16 == 222 && i17 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("service_app_package_name");
            String stringExtra2 = intent.getStringExtra("service_app_openid");
            String stringExtra3 = intent.getStringExtra("service_app_appid");
            Object[] objArr = new Object[4];
            objArr[0] = Boolean.valueOf(this.f187354f != null);
            objArr[1] = stringExtra;
            objArr[2] = stringExtra3;
            objArr[3] = stringExtra2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.AppMsgComponent", "request send wx msg, wxmessage[%b], package[%s], appId[%s], openId[%s]", objArr);
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.AppMsgComponent", "REQUEST_CODE_SERVICE_APP openId is null", null);
                return;
            }
            if (this.f187354f == null || com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                j0(com.tencent.mm.pluginsdk.model.app.w.g(stringExtra3));
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                com.tencent.mm.pluginsdk.model.app.l5.ya().b(stringExtra3);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.AppMsgComponent", "request send wx msg fail, openId is null, go get it", null);
            } else {
                if (this.f187354f.c(stringExtra, stringExtra2)) {
                    return;
                }
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                j0(com.tencent.mm.pluginsdk.model.app.w.g(stringExtra3));
            }
        }
    }

    public void i0(com.tencent.mm.pluginsdk.ui.tools.h7 h7Var) {
        com.tencent.mm.vfs.x1 x1VarM;
        nt0.ub.d().a(38, 1);
        String str = h7Var.f181222a;
        String strE = com.tencent.mm.pluginsdk.model.app.t0.e(nt0.n8.b().d(), com.tencent.mm.vfs.w6.r(str), com.tencent.mm.vfs.w6.o(str));
        long j16 = 0;
        if (com.tencent.mm.vfs.w6.d(str, strE, false) <= 0 && com.tencent.mm.vfs.w6.d(h7Var.f181224c.toString(), strE, false) <= 0) {
            Activity activityG = this.f186947d.g();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activityG);
            b4Var.f198353c = this.f186947d.g().getString(R.string.dbd);
            b4Var.c();
            return;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage(new WXFileObject(strE));
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(strE);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        wXMediaMessage.title = strSubstring;
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
            j16 = x1VarM.f199919c;
        }
        wXMediaMessage.description = com.tencent.mm.sdk.platformtools.x8.e0(j16);
        com.tencent.mm.pluginsdk.model.app.m mVar = new com.tencent.mm.pluginsdk.model.app.m();
        mVar.field_appId = "wx4310bbd51be7d979";
        com.tencent.mm.pluginsdk.model.app.l5.ga().get(mVar, new String[0]);
        com.tencent.mm.pluginsdk.model.app.t0.D(wXMediaMessage, mVar.field_appId, mVar.field_appName, this.f186947d.v(), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j0(com.tencent.mm.pluginsdk.model.app.m r10) {
        /*
            r9 = this;
            java.lang.String r0 = "MicroMsg.ChattingUI.AppMsgComponent"
            r1 = 0
            if (r10 == 0) goto Ld3
            java.lang.String r2 = r10.field_appId
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 == 0) goto Lf
            goto Ld3
        Lf:
            java.lang.String r2 = r10.f250671p1
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 == 0) goto L1d
            java.lang.String r10 = "ForwardUrl is null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r10, r1)
            return
        L1d:
            nx4.c r0 = r9.f186947d
            android.app.Activity r0 = r0.g()
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.a3.e()
            r3 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r2, r3)
            nx4.c r2 = r9.f186947d
            android.app.Activity r2 = r2.g()
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.k2.n(r0, r2)
            java.lang.String r2 = "language_default"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L4c
            java.util.Locale r2 = java.util.Locale.getDefault()
            if (r2 == 0) goto L4c
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.toString()
        L4c:
            nx4.c r2 = r9.f186947d
            java.lang.String r2 = r2.v()
            boolean r2 = com.tencent.mm.storage.d3.E4(r2)
            r4 = 1
            if (r2 == 0) goto L78
            nt0.e r2 = nt0.n8.b()
            nt0.n7 r2 = r2.m()
            nx4.c r5 = r9.f186947d
            java.lang.String r5 = r5.v()
            com.tencent.mm.storage.f2 r2 = (com.tencent.mm.storage.f2) r2
            com.tencent.mm.storage.e2 r2 = r2.G0(r5)
            if (r2 == 0) goto L78
            java.util.List r2 = r2.J0()
            int r2 = r2.size()
            goto L79
        L78:
            r2 = r4
        L79:
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r7 = "jsapi_args_appid"
            java.lang.String r8 = r10.field_appId
            r6.putString(r7, r8)
            java.lang.String r7 = "isFromService"
            r6.putBoolean(r7, r4)
            java.lang.String r7 = "forceHideShare"
            r5.putExtra(r7, r4)
            nx4.c r4 = r9.f186947d
            com.tencent.mm.storage.d3 r4 = r4.s()
            java.lang.String r4 = r4.h1()
            java.lang.String r7 = "sendAppMsgToUserName"
            r6.putString(r7, r4)
            java.lang.String r4 = "jsapiargs"
            r5.putExtra(r4, r6)
            java.lang.String r4 = "show_bottom"
            r5.putExtra(r4, r3)
            java.lang.String r10 = r10.f250671p1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r2, r0}
            java.lang.String r0 = "%s&wxchatmembers=%s&lang=%s"
            java.lang.String r10 = java.lang.String.format(r0, r10)
            java.lang.String r0 = "rawUrl"
            r5.putExtra(r0, r10)
            nx4.c r10 = r9.f186947d
            android.app.Activity r10 = r10.g()
            java.lang.String r0 = "webview"
            java.lang.String r2 = ".ui.tools.WebViewUI"
            oq4.l.j(r10, r0, r2, r5, r1)
            return
        Ld3:
            java.lang.String r10 = "jumpServiceH5 error args"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r10, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.f.j0(com.tencent.mm.pluginsdk.model.app.m):void");
    }

    public void k0(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.pluginsdk.model.app.t4 t4Var) {
        boolean z16;
        Uri uriB;
        ResolveInfo next;
        String strJ = i8Var.j();
        if (i8Var.J0() == 0) {
            nx4.c cVar = this.f186947d;
            int iJ0 = i8Var.J0();
            if (!((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187076s && cVar.A() && strJ != null && iJ0 == 0) {
                strJ = nt0.g9.u(strJ);
            }
        }
        rn0.q qVarU = rn0.q.u(strJ);
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        if (mVarG == null || !com.tencent.mm.pluginsdk.model.app.k1.f(this.f186947d.g(), mVarG.field_packageName)) {
            String strDa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).da(this.f186947d.g(), qVarU.f347415d, StateEvent.Name.MESSAGE);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strDa);
            oq4.l.j(this.f186947d.g(), "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        if (mVarG.field_status == 3) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.AppMsgComponent", "requestAppShow fail, app is in blacklist, packageName = " + mVarG.field_packageName, null);
            return;
        }
        if (!((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).ma(this.f186947d.g(), mVarG)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.AppMsgComponent", "The app %s signature is incorrect.", mVarG.field_appName);
            co.a.makeText(this.f186947d.g(), this.f186947d.q().getString(R.string.fmr, ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ya(this.f186947d.g(), mVarG)), 1).show();
            return;
        }
        if (i8Var.V0().endsWith("@qqim") && mVarG.field_packageName.equals("com.tencent.mobileqq")) {
            Intent intent2 = new Intent("android.intent.action.MAIN", (Uri) null);
            intent2.addCategory("android.intent.category.LAUNCHER");
            intent2.addFlags(268435456);
            PackageManager packageManager = this.f186947d.g().getPackageManager();
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo("com.tencent.mobileqq", 0);
                Intent intent3 = new Intent("android.intent.action.MAIN", (Uri) null);
                intent3.addCategory("android.intent.category.LAUNCHER");
                intent3.setPackage(packageInfo.packageName);
                next = packageManager.queryIntentActivities(intent3, 0).iterator().next();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.AppMsgComponent", e16, "", new Object[0]);
            }
            String str2 = next != null ? next.activityInfo.name : null;
            intent2.setClassName("com.tencent.mobileqq", str2);
            intent2.putExtra(ConstantsAPI.Token.WX_TOKEN_PLATFORMID_KEY, "wechat");
            Object objL = nt0.n8.b().q().l(9, null);
            int iIntValue = (objL == null || !(objL instanceof Integer)) ? 0 : ((Integer) objL).intValue();
            if (iIntValue != 0) {
                try {
                    byte[] bytes = ("" + iIntValue).getBytes(ProtocolPackage.ServerEncoding);
                    byte[] bytes2 = "asdfghjkl;'".getBytes(ProtocolPackage.ServerEncoding);
                    int length = bytes2.length;
                    int i16 = 0;
                    int i17 = 0;
                    while (i16 < length) {
                        byte b16 = bytes2[i16];
                        if (i17 >= bytes.length) {
                            break;
                        }
                        bytes[i17] = (byte) (b16 ^ bytes[i17]);
                        i16++;
                        i17++;
                    }
                    intent2.putExtra("tencent_gif", bytes);
                } catch (UnsupportedEncodingException e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.AppMsgComponent", e17, "", new Object[0]);
                }
            }
            try {
                BaseChattingUIFragment baseChattingUIFragment = this.f186947d.f315264l;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(baseChattingUIFragment, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/AppMsgComponent", "dealOpenQQ", "(Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/pluginsdk/model/app/AppInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                baseChattingUIFragment.startActivity((Intent) arrayList.get(0));
                ie0.a.f(baseChattingUIFragment, "com/tencent/mm/ui/chatting/component/AppMsgComponent", "dealOpenQQ", "(Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/pluginsdk/model/app/AppInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception unused) {
            }
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = qVarU.f347467q;
        String str3 = qVarU.f347459o;
        if (str3 != null && str3.length() > 0) {
            com.tencent.mm.pluginsdk.model.app.d dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVarU.f347459o);
            String str4 = dVarO0 != null ? dVarO0.field_fileFullPath : null;
            wXAppExtendObject.filePath = str4;
            if (com.tencent.mm.vfs.w6.k(str4) && (uriB = com.tencent.mm.sdk.platformtools.i1.b(this.f186947d.g(), new com.tencent.mm.vfs.r6(wXAppExtendObject.filePath))) != null) {
                this.f186947d.g().grantUriPermission(mVarG.field_packageName, uriB, 1);
                wXAppExtendObject.filePath = uriB.toString();
            }
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.mediaObject = wXAppExtendObject;
        wXMediaMessage.title = qVarU.f347423f;
        wXMediaMessage.description = qVarU.f347427g;
        wXMediaMessage.messageAction = qVarU.X;
        wXMediaMessage.messageExt = qVarU.Y;
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        wXMediaMessage.thumbData = com.tencent.mm.vfs.w6.O(com.tencent.mm.modelimage.c2.ya().k3(i8Var, v55.w.f378984i, i8Var.I0()), 0, -1);
        iv4.a.a(new com.tencent.mm.ui.chatting.qd(new com.tencent.mm.ui.chatting.rd(this.f186947d.g()), mVarG.field_openId, mVarG.field_appId, wXMediaMessage, mVarG.field_packageName, t4Var));
    }

    public final void l0() {
        com.tencent.mm.ui.chatting.nd ndVar = this.f187354f;
        if (ndVar != null) {
            com.tencent.mm.ui.chatting.nd.f189801d.j(ndVar);
            ((HashSet) ndVar.f189804c).clear();
            com.tencent.mm.ui.chatting.nd.d(ndVar.f189802a.getContext(), null);
        }
        if (rg0.j1.a()) {
            com.tencent.mm.pluginsdk.model.app.l5.aa().remove(this.f187355g);
            com.tencent.mm.pluginsdk.model.app.l5.ga().remove(this.f187356h);
            i73.i iVar = (i73.i) bv4.n0.c(i73.i.class);
            i73.j taskListener = this.f187357i;
            ll.o oVar = (ll.o) iVar;
            oVar.getClass();
            kotlin.jvm.internal.o.g(taskListener, "taskListener");
            us4.i.d((LifecycleScope) ((oh5.n) oVar.f298665m).getValue(), null, new ll.l(oVar, taskListener, null), 1, null);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.ui.chatting.jd.f189660a.clear();
        com.tencent.mm.ui.chatting.jd.f189661b.clear();
        com.tencent.mm.ui.chatting.jd.f189662c.clear();
    }
}
