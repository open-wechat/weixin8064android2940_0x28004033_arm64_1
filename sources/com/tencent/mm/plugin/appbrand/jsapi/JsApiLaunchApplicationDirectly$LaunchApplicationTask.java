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
class JsApiLaunchApplicationDirectly$LaunchApplicationTask extends AppBrandProxyTransparentUIProcessTask {
    public static final Parcelable.Creator<JsApiLaunchApplicationDirectly$LaunchApplicationTask> CREATOR = new r7();

    /* renamed from: i, reason: collision with root package name */
    public int f74137i;

    /* renamed from: m, reason: collision with root package name */
    public String f74138m;

    /* renamed from: n, reason: collision with root package name */
    public String f74139n;

    /* renamed from: o, reason: collision with root package name */
    public String f74140o;

    /* renamed from: p, reason: collision with root package name */
    public Bundle f74141p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f74142q;

    /* renamed from: r, reason: collision with root package name */
    public Runnable f74143r;

    public JsApiLaunchApplicationDirectly$LaunchApplicationTask(Activity activity) {
        super(activity);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask
    public void b(Parcel parcel) {
        this.f74137i = parcel.readInt();
        this.f74138m = parcel.readString();
        this.f74139n = parcel.readString();
        this.f74140o = parcel.readString();
        this.f74141p = parcel.readBundle();
        this.f74142q = parcel.readByte() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "runInClientProcess", null);
        if (this.f74143r != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "runInClientProcess asyncCallback != null", null);
            ((j7) this.f74143r).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask
    public void d(Context context, com.tencent.mm.plugin.appbrand.ipc.r rVar) {
        String strN;
        q7 q7Var = new q7(this, rVar);
        t7 t7Var = new t7(q7Var);
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = this.f74140o;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = this.f74140o;
        Launch3RdAppEvent launch3RdAppEvent = new Launch3RdAppEvent();
        li liVar = launch3RdAppEvent.f51808g;
        liVar.f213510a = wXMediaMessage;
        liVar.f213511b = this.f74138m;
        liVar.f213512c = this.f74137i;
        liVar.f213513d = context;
        liVar.f213515f = this.f74141p;
        liVar.f213514e = t7Var;
        launch3RdAppEvent.e();
        boolean zU = launch3RdAppEvent.f51809h.f213589a;
        if (!zU) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f74138m) || com.tencent.mm.sdk.platformtools.x8.K0(this.f74139n)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "launchApplication nil appId or parameter.", null);
            } else {
                String str = this.f74138m + "://" + this.f74139n;
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "launchApplication by opensdk failed, try to launch by scheme(%s).", str);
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
                        t7Var.f78558c = false;
                        t7Var.f78557b = false;
                        t7Var.f78559d = false;
                        t7Var.f78556a = false;
                        ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                        Bundle bundle = this.f74141p;
                        ((cs.c) i0Var2).getClass();
                        zU = com.tencent.mm.pluginsdk.model.app.w.u(context, intent, null, t7Var, bundle);
                    }
                }
            }
        }
        t7Var.f78556a = zU;
        t7Var.f78559d = true;
        if (t7Var.f78558c) {
            q7Var.a(zU, t7Var.f78557b);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f74137i);
        parcel.writeString(this.f74138m);
        parcel.writeString(this.f74139n);
        parcel.writeString(this.f74140o);
        parcel.writeBundle(this.f74141p);
        parcel.writeByte(this.f74142q ? (byte) 1 : (byte) 0);
    }

    public JsApiLaunchApplicationDirectly$LaunchApplicationTask(Parcel parcel, l7 l7Var) {
        b(parcel);
    }
}
