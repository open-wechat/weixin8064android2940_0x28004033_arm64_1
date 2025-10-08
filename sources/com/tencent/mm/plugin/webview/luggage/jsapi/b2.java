package com.tencent.mm.plugin.webview.luggage.jsapi;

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
import com.tencent.mm.sdk.platformtools.x8;
import dl.li;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import wq4.hr3;

/* loaded from: classes15.dex */
public class b2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f172231d;

    /* renamed from: e */
    public final /* synthetic */ int f172232e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.modelbase.o f172233f;

    /* renamed from: g */
    public final /* synthetic */ c2 f172234g;

    public b2(c2 c2Var, int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        this.f172234g = c2Var;
        this.f172231d = i16;
        this.f172232e = i17;
        this.f172233f = oVar;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        String strN;
        Signature[] signatureArrA;
        Signature signature;
        String strN2;
        int i16 = this.f172231d;
        c2 c2Var = this.f172234g;
        if (i16 != 0 || this.f172232e != 0) {
            c2Var.f172247d.a("check fail", null);
            return;
        }
        hr3 hr3Var = (hr3) this.f172233f.f66621b.f66604a;
        int i17 = hr3Var.f400984e;
        if (i17 != 0) {
            if (i17 != 2) {
                c2Var.f172247d.a("check fail", null);
                return;
            } else {
                c2Var.f172247d.a("check fail forbidden scene", null);
                return;
            }
        }
        ds.q0 q0Var = (ds.q0) bv4.n0.c(ds.q0.class);
        a2 a2Var = new a2(this);
        ((cs.q0) q0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.v4 v4Var = new com.tencent.mm.pluginsdk.model.app.v4(a2Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "launchApplication check result(showType : %d, errCode : %d)", Integer.valueOf(hr3Var.f400985f), Integer.valueOf(hr3Var.f400984e));
        if (!x8.K0(c2Var.f172248e)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(c2Var.f172248e));
            intent.addFlags(268435456);
            List listW1 = x8.w1(c2Var.f172249f, intent);
            if ((listW1 != null && !listW1.isEmpty()) || x8.v0(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                if (TextUtils.isEmpty(intent.getPackage()) && listW1 != null && listW1.size() == 1) {
                    ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo = (ResolveInfo) listW1.get(0);
                    ((cs.c) i0Var).getClass();
                    strN2 = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo);
                } else {
                    strN2 = intent.getPackage();
                }
                String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
                if (str == null) {
                    str = "";
                }
                if (!str.equals(strN2)) {
                    v4Var.b(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(c2Var.f172249f, intent, null, hr3Var.f400985f, v4Var, c2Var.f172250g));
                    return;
                }
            }
        }
        if (!x8.K0(c2Var.f172251h) && !x8.K0(c2Var.f172252i) && (signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(c2Var.f172249f, c2Var.f172251h, false)) != null && (signature = signatureArrA[0]) != null) {
            String strG = rj.k.g(signature.toByteArray());
            if (strG == null || !strG.equalsIgnoreCase(c2Var.f172252i)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "launchApplication signature not match", null);
            } else {
                try {
                    Intent launchIntentForPackage = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().getLaunchIntentForPackage(c2Var.f172251h);
                    if (launchIntentForPackage != null) {
                        Bundle bundle = new Bundle();
                        com.tencent.mm.pluginsdk.model.app.k1.i(bundle, c2Var.f172253m);
                        launchIntentForPackage.putExtras(bundle);
                        launchIntentForPackage.addFlags(268435456);
                        ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                        Context context = c2Var.f172249f;
                        Bundle bundle2 = c2Var.f172250g;
                        ((cs.c) i0Var2).getClass();
                        v4Var.b(com.tencent.mm.pluginsdk.model.app.w.u(context, launchIntentForPackage, null, v4Var, bundle2));
                        return;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchApplication", "launchApplication getLaunchIntentForPackage, %s", e16.getMessage());
                }
            }
        }
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = c2Var.f172254n;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = c2Var.f172254n;
        Launch3RdAppEvent launch3RdAppEvent = new Launch3RdAppEvent();
        li liVar = launch3RdAppEvent.f51808g;
        liVar.f213510a = wXMediaMessage;
        liVar.f213511b = c2Var.f172255o;
        liVar.f213512c = hr3Var.f400985f;
        liVar.f213513d = c2Var.f172249f;
        liVar.f213515f = c2Var.f172250g;
        liVar.f213514e = v4Var;
        launch3RdAppEvent.e();
        boolean zU = launch3RdAppEvent.f51809h.f213589a;
        if (!zU && !x8.K0(c2Var.f172255o) && !x8.K0(c2Var.f172253m)) {
            String str2 = c2Var.f172255o + "://" + c2Var.f172253m;
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str2));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "launchApplication by opensdk failed, try to launch by scheme(%s).", str2);
            intent2.addFlags(268435456);
            List listW12 = x8.w1(c2Var.f172249f, intent2);
            if ((listW12 != null && !listW12.isEmpty()) || x8.v0(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                if (TextUtils.isEmpty(intent2.getPackage()) && listW12 != null && listW12.size() == 1) {
                    ds.i0 i0Var3 = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo2 = (ResolveInfo) listW12.get(0);
                    ((cs.c) i0Var3).getClass();
                    strN = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo2);
                } else {
                    strN = intent2.getPackage();
                }
                String str3 = com.tencent.mm.sdk.platformtools.a3.f181961b;
                if (!(str3 != null ? str3 : "").equals(strN)) {
                    v4Var.f178878c = false;
                    v4Var.f178877b = false;
                    v4Var.f178879d = false;
                    v4Var.f178876a = false;
                    ds.i0 i0Var4 = (ds.i0) bv4.n0.c(ds.i0.class);
                    Context context2 = c2Var.f172249f;
                    Bundle bundle3 = c2Var.f172250g;
                    ((cs.c) i0Var4).getClass();
                    zU = com.tencent.mm.pluginsdk.model.app.w.u(context2, intent2, null, v4Var, bundle3);
                }
            }
        }
        v4Var.b(zU);
    }
}
