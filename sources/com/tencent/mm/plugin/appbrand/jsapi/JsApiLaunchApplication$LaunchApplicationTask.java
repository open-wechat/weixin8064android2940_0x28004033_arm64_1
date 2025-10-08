package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.Launch3RdAppEvent;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask;
import dl.li;
import java.util.List;

/* loaded from: classes15.dex */
class JsApiLaunchApplication$LaunchApplicationTask extends AppBrandProxyTransparentUIProcessTask {
    public static final Parcelable.Creator<JsApiLaunchApplication$LaunchApplicationTask> CREATOR = new c7();

    /* renamed from: i, reason: collision with root package name */
    public int f74115i;

    /* renamed from: m, reason: collision with root package name */
    public String f74116m;

    /* renamed from: n, reason: collision with root package name */
    public String f74117n;

    /* renamed from: o, reason: collision with root package name */
    public String f74118o;

    /* renamed from: p, reason: collision with root package name */
    public Bundle f74119p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f74120q;

    /* renamed from: r, reason: collision with root package name */
    public Runnable f74121r;

    public JsApiLaunchApplication$LaunchApplicationTask(Activity activity) {
        super(activity);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask
    public void b(Parcel parcel) {
        this.f74115i = parcel.readInt();
        this.f74116m = parcel.readString();
        this.f74117n = parcel.readString();
        this.f74118o = parcel.readString();
        this.f74119p = parcel.readBundle();
        this.f74120q = parcel.readByte() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "runInClientProcess", null);
        if (this.f74121r != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "runInClientProcess asyncCallback != null", null);
            ((y6) this.f74121r).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask
    public void d(Context context, com.tencent.mm.plugin.appbrand.ipc.r rVar) {
        String strN;
        e7 e7Var = new e7(new b7(this, rVar));
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = this.f74118o;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = this.f74118o;
        Launch3RdAppEvent launch3RdAppEvent = new Launch3RdAppEvent();
        li liVar = launch3RdAppEvent.f51808g;
        liVar.f213510a = wXMediaMessage;
        liVar.f213511b = this.f74116m;
        liVar.f213512c = this.f74115i;
        liVar.f213513d = context;
        liVar.f213515f = this.f74119p;
        liVar.f213514e = e7Var;
        launch3RdAppEvent.e();
        boolean zU = launch3RdAppEvent.f51809h.f213589a;
        if (!zU) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f74116m) || com.tencent.mm.sdk.platformtools.x8.K0(this.f74117n)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "launchApplication nil appId or parameter.", null);
            } else {
                String str = this.f74116m + "://" + this.f74117n;
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "launchApplication by opensdk failed, try to launch by scheme(%s).", str);
                intent.addFlags(268435456);
                List listW1 = com.tencent.mm.sdk.platformtools.x8.w1(context, intent);
                if ((listW1 != null && !listW1.isEmpty()) || com.tencent.mm.sdk.platformtools.x8.v0(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                    if (TextUtils.isEmpty(intent.getPackage()) && listW1 != null && listW1.size() == 1) {
                        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                        ResolveInfo resolveInfo = (ResolveInfo) listW1.get(0);
                        ((cs.c) i0Var).getClass();
                        strN = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo);
                    } else {
                        strN = intent.getPackage();
                    }
                    String str2 = com.tencent.mm.sdk.platformtools.a3.f181961b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!str2.equals(strN)) {
                        e7Var.f76040c = false;
                        e7Var.f76039b = false;
                        e7Var.f76041d = false;
                        e7Var.f76038a = false;
                        ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                        Bundle bundle = this.f74119p;
                        ((cs.c) i0Var2).getClass();
                        zU = com.tencent.mm.pluginsdk.model.app.w.u(context, intent, null, e7Var, bundle);
                    }
                }
            }
        }
        e7Var.b(zU);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f74115i);
        parcel.writeString(this.f74116m);
        parcel.writeString(this.f74117n);
        parcel.writeString(this.f74118o);
        parcel.writeBundle(this.f74119p);
        parcel.writeByte(this.f74120q ? (byte) 1 : (byte) 0);
    }

    public JsApiLaunchApplication$LaunchApplicationTask(Parcel parcel, a7 a7Var) {
        b(parcel);
    }
}
