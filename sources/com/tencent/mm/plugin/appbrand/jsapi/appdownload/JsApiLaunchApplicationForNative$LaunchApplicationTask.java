package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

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
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.li;
import java.util.List;

/* loaded from: classes15.dex */
class JsApiLaunchApplicationForNative$LaunchApplicationTask extends AppBrandProxyTransparentUIProcessTask {
    public static final Parcelable.Creator<JsApiLaunchApplicationForNative$LaunchApplicationTask> CREATOR = new c1();

    /* renamed from: i, reason: collision with root package name */
    public int f74418i;

    /* renamed from: m, reason: collision with root package name */
    public String f74419m;

    /* renamed from: n, reason: collision with root package name */
    public String f74420n;

    /* renamed from: o, reason: collision with root package name */
    public String f74421o;

    /* renamed from: p, reason: collision with root package name */
    public Bundle f74422p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f74423q;

    /* renamed from: r, reason: collision with root package name */
    public Runnable f74424r;

    public JsApiLaunchApplicationForNative$LaunchApplicationTask(Activity activity) {
        super(activity);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask
    public void b(Parcel parcel) {
        this.f74418i = parcel.readInt();
        this.f74419m = parcel.readString();
        this.f74420n = parcel.readString();
        this.f74421o = parcel.readString();
        this.f74422p = parcel.readBundle();
        this.f74423q = parcel.readByte() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask
    public void c() {
        m2.j("MicroMsg.JsApiLaunchApplicationForNative", "runInClientProcess", null);
        if (this.f74424r != null) {
            m2.j("MicroMsg.JsApiLaunchApplicationForNative", "runInClientProcess asyncCallback != null", null);
            ((y0) this.f74424r).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask
    public void d(Context context, com.tencent.mm.plugin.appbrand.ipc.r rVar) {
        String strN;
        e1 e1Var = new e1(new b1(this, rVar));
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = this.f74421o;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = this.f74421o;
        Launch3RdAppEvent launch3RdAppEvent = new Launch3RdAppEvent();
        li liVar = launch3RdAppEvent.f51808g;
        liVar.f213510a = wXMediaMessage;
        liVar.f213511b = this.f74419m;
        liVar.f213512c = this.f74418i;
        liVar.f213513d = context;
        liVar.f213515f = this.f74422p;
        liVar.f213514e = e1Var;
        launch3RdAppEvent.e();
        boolean zU = launch3RdAppEvent.f51809h.f213589a;
        if (!zU) {
            if (x8.K0(this.f74419m) || x8.K0(this.f74420n)) {
                m2.j("MicroMsg.JsApiLaunchApplicationForNative", "launchApplication nil appId or parameter.", null);
            } else {
                String str = this.f74419m + "://" + this.f74420n;
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                m2.j("MicroMsg.JsApiLaunchApplicationForNative", "launchApplication by opensdk failed, try to launch by scheme(%s).", str);
                intent.addFlags(268435456);
                List listW1 = x8.w1(context, intent);
                if ((listW1 != null && !listW1.isEmpty()) || x8.v0(a3.f181960a)) {
                    if (TextUtils.isEmpty(intent.getPackage()) && listW1 != null && listW1.size() == 1) {
                        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                        ResolveInfo resolveInfo = (ResolveInfo) listW1.get(0);
                        ((cs.c) i0Var).getClass();
                        strN = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo);
                    } else {
                        strN = intent.getPackage();
                    }
                    String str2 = a3.f181961b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!str2.equals(strN)) {
                        e1Var.f74492c = false;
                        e1Var.f74491b = false;
                        e1Var.f74493d = false;
                        e1Var.f74490a = false;
                        ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                        Bundle bundle = this.f74422p;
                        ((cs.c) i0Var2).getClass();
                        zU = com.tencent.mm.pluginsdk.model.app.w.u(context, intent, null, e1Var, bundle);
                    }
                }
            }
        }
        e1Var.b(zU);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f74418i);
        parcel.writeString(this.f74419m);
        parcel.writeString(this.f74420n);
        parcel.writeString(this.f74421o);
        parcel.writeBundle(this.f74422p);
        parcel.writeByte(this.f74423q ? (byte) 1 : (byte) 0);
    }

    public JsApiLaunchApplicationForNative$LaunchApplicationTask(Parcel parcel, a1 a1Var) {
        b(parcel);
    }
}
