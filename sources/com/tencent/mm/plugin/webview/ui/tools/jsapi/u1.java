package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.Launch3RdAppEvent;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import dl.li;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import wq4.hr3;

/* loaded from: classes15.dex */
public class u1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f175319d;

    /* renamed from: e */
    public final /* synthetic */ int f175320e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.modelbase.o f175321f;

    /* renamed from: g */
    public final /* synthetic */ v1 f175322g;

    public u1(v1 v1Var, int i16, int i17, com.tencent.mm.modelbase.o oVar) {
        this.f175322g = v1Var;
        this.f175319d = i16;
        this.f175320e = i17;
        this.f175321f = oVar;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        String strN;
        String strN2;
        if (this.f175319d != 0 || this.f175320e != 0) {
            v1 v1Var = this.f175322g;
            y0 y0Var = v1Var.f175352q;
            y0.L3(y0Var, v1Var.f175342d, y0Var.f175440n, 3);
            v1 v1Var2 = this.f175322g;
            v1Var2.f175352q.j5(v1Var2.f175343e, "launchApplication:fail_check fail", null);
            return;
        }
        hr3 hr3Var = (hr3) this.f175321f.f66621b.f66604a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication check result(showType : %d, errCode : %d)", Integer.valueOf(hr3Var.f400985f), Integer.valueOf(hr3Var.f400984e));
        if (hr3Var.f400984e != 0) {
            v1 v1Var3 = this.f175322g;
            y0 y0Var2 = v1Var3.f175352q;
            y0.L3(y0Var2, v1Var3.f175342d, y0Var2.f175440n, 3);
        }
        int i16 = hr3Var.f400984e;
        if (i16 != 0) {
            if (i16 == 2) {
                v1 v1Var4 = this.f175322g;
                v1Var4.f175352q.j5(v1Var4.f175343e, "launchApplication:fail_check fail forbidden scene", null);
                return;
            } else if (i16 != 3) {
                v1 v1Var5 = this.f175322g;
                v1Var5.f175352q.j5(v1Var5.f175343e, "launchApplication:fail_check fail", null);
                return;
            } else {
                v1 v1Var6 = this.f175322g;
                v1Var6.f175352q.j5(v1Var6.f175343e, "launchApplication:fail", null);
                return;
            }
        }
        Context context = this.f175322g.f175352q.f175432d;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            v1 v1Var7 = this.f175322g;
            y0 y0Var3 = v1Var7.f175352q;
            y0.L3(y0Var3, v1Var7.f175342d, y0Var3.f175440n, 2);
            v1 v1Var8 = this.f175322g;
            v1Var8.f175352q.j5(v1Var8.f175343e, "launchApplication:fail_cancel", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication activity finished", null);
            return;
        }
        f8 f8Var = new f8(new t1(this));
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f175322g.f175346h)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication: handle schemeUrl", null);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.f175322g.f175346h));
            intent.addFlags(268435456);
            List listW1 = com.tencent.mm.sdk.platformtools.x8.w1(this.f175322g.f175352q.f175432d, intent);
            if ((listW1 == null || listW1.isEmpty()) && !com.tencent.mm.sdk.platformtools.x8.v0(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                Bundle bundle = this.f175322g.f175347i;
                ((cs.c) i0Var).getClass();
                com.tencent.mm.pluginsdk.model.app.w.y(bundle);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication: handle schemeUrl: list is avaliable", null);
                if (TextUtils.isEmpty(intent.getPackage()) && listW1 != null && listW1.size() == 1) {
                    ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo = (ResolveInfo) listW1.get(0);
                    ((cs.c) i0Var2).getClass();
                    strN2 = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo);
                } else {
                    strN2 = intent.getPackage();
                }
                String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
                if (str == null) {
                    str = "";
                }
                if (!str.equals(strN2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication: handle schemeUrl: launchAppByWeChat, pkg is %s", strN2);
                    ds.i0 i0Var3 = (ds.i0) bv4.n0.c(ds.i0.class);
                    v1 v1Var9 = this.f175322g;
                    f8Var.b(((cs.c) i0Var3).Ka(v1Var9.f175352q.f175432d, intent, null, hr3Var.f400985f, f8Var, v1Var9.f175347i));
                    return;
                }
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f175322g.f175348m) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f175322g.f175349n)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication: handle pkg", null);
            v1 v1Var10 = this.f175322g;
            Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(v1Var10.f175352q.f175432d, v1Var10.f175348m, false);
            if (signatureArrA != null && signatureArrA[0] != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication: handle pkg: pkgSigns is avaliable", null);
                String strG = rj.k.g(signatureArrA[0].toByteArray());
                if (strG == null || !strG.equalsIgnoreCase(this.f175322g.f175349n)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication signature not match", null);
                } else {
                    try {
                        Intent launchIntentForPackage = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().getLaunchIntentForPackage(this.f175322g.f175348m);
                        if (launchIntentForPackage != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication: handle pkg: launchAppByWeChat", null);
                            Bundle bundle2 = new Bundle();
                            com.tencent.mm.pluginsdk.model.app.k1.i(bundle2, this.f175322g.f175350o);
                            launchIntentForPackage.putExtras(bundle2);
                            launchIntentForPackage.addFlags(268435456);
                            ds.i0 i0Var4 = (ds.i0) bv4.n0.c(ds.i0.class);
                            v1 v1Var11 = this.f175322g;
                            Context context2 = v1Var11.f175352q.f175432d;
                            Bundle bundle3 = v1Var11.f175347i;
                            ((cs.c) i0Var4).getClass();
                            f8Var.b(com.tencent.mm.pluginsdk.model.app.w.u(context2, launchIntentForPackage, null, f8Var, bundle3));
                            return;
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "launchApplication getLaunchIntentForPackage, %s", e16.getMessage());
                    }
                }
            }
        }
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = this.f175322g.f175351p;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = this.f175322g.f175351p;
        Launch3RdAppEvent launch3RdAppEvent = new Launch3RdAppEvent();
        li liVar = launch3RdAppEvent.f51808g;
        liVar.f213510a = wXMediaMessage;
        v1 v1Var12 = this.f175322g;
        liVar.f213511b = v1Var12.f175344f;
        liVar.f213512c = hr3Var.f400985f;
        liVar.f213513d = v1Var12.f175352q.f175432d;
        liVar.f213515f = v1Var12.f175347i;
        liVar.f213514e = f8Var;
        launch3RdAppEvent.e();
        boolean zU = launch3RdAppEvent.f51809h.f213589a;
        Object[] objArr = new Object[1];
        objArr[0] = zU ? "1" : "0";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication: handle in EventCenter, r = %s", objArr);
        if (!zU && !com.tencent.mm.sdk.platformtools.x8.K0(this.f175322g.f175344f) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f175322g.f175350o)) {
            String str2 = this.f175322g.f175344f + "://" + this.f175322g.f175350o;
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str2));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication by opensdk failed, try to launch by scheme(%s).", str2);
            intent2.addFlags(268435456);
            List listW12 = com.tencent.mm.sdk.platformtools.x8.w1(this.f175322g.f175352q.f175432d, intent2);
            if ((listW12 != null && !listW12.isEmpty()) || com.tencent.mm.sdk.platformtools.x8.v0(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication: handle in EventCenter: list is avaliable", null);
                if (TextUtils.isEmpty(intent2.getPackage()) && listW12 != null && listW12.size() == 1) {
                    ds.i0 i0Var5 = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo2 = (ResolveInfo) listW12.get(0);
                    ((cs.c) i0Var5).getClass();
                    strN = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo2);
                } else {
                    strN = intent2.getPackage();
                }
                String str3 = com.tencent.mm.sdk.platformtools.a3.f181961b;
                if (!(str3 != null ? str3 : "").equals(strN)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication: handle in EventCenter: launchAppByWeChat, pkg is %s", strN);
                    f8Var.f175002d = false;
                    f8Var.f175000b = false;
                    f8Var.f175003e = false;
                    f8Var.f174999a = false;
                    ds.i0 i0Var6 = (ds.i0) bv4.n0.c(ds.i0.class);
                    v1 v1Var13 = this.f175322g;
                    Context context3 = v1Var13.f175352q.f175432d;
                    Bundle bundle4 = v1Var13.f175347i;
                    ((cs.c) i0Var6).getClass();
                    zU = com.tencent.mm.pluginsdk.model.app.w.u(context3, intent2, null, f8Var, bundle4);
                }
            }
        }
        f8Var.b(zU);
    }
}
