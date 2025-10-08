package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.ui.AppBrandOpenWeRunSettingUI;

/* loaded from: classes14.dex */
class JsApiOpenWeRunSetting$OpenWeRunSetting extends MainProcessTask {
    public static final Parcelable.Creator<JsApiOpenWeRunSetting$OpenWeRunSetting> CREATOR = new ka();

    /* renamed from: f, reason: collision with root package name */
    public final j0 f74163f;

    /* renamed from: g, reason: collision with root package name */
    public final l f74164g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74165h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f74166i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f74167m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f74168n;

    public JsApiOpenWeRunSetting$OpenWeRunSetting(j0 j0Var, l lVar, int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeRunSetting", "OpenWeRunSetting", null);
        this.f74163f = j0Var;
        this.f74164g = lVar;
        this.f74165h = i16;
        this.f74168n = z16;
    }

    public static void x(JsApiOpenWeRunSetting$OpenWeRunSetting jsApiOpenWeRunSetting$OpenWeRunSetting) {
        if (!jsApiOpenWeRunSetting$OpenWeRunSetting.f74168n || jsApiOpenWeRunSetting$OpenWeRunSetting.f74166i) {
            ((l14.w) ((m14.e) bv4.n0.c(m14.e.class))).getClass();
            boolean zE = com.tencent.mm.plugin.sport.model.c0.e();
            jsApiOpenWeRunSetting$OpenWeRunSetting.f74167m = zE;
            if (jsApiOpenWeRunSetting$OpenWeRunSetting.f74168n && zE) {
                ((l14.w) ((m14.e) bv4.n0.c(m14.e.class))).getClass();
                if (((l14.r) bv4.n0.c(l14.r.class)).aa() != null) {
                    com.tencent.mm.plugin.sport.model.d dVarAa = ((l14.r) bv4.n0.c(l14.r.class)).aa();
                    long jA = dVarAa.a();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.DeviceStepManager", "forceUploadDeviceStep %d", Long.valueOf(jA));
                    dVarAa.d(jA);
                }
            }
        }
        jsApiOpenWeRunSetting$OpenWeRunSetting.c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74166i = parcel.readByte() != 0;
        this.f74167m = parcel.readByte() != 0;
        this.f74168n = parcel.readByte() != 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f74168n;
        j0 j0Var = this.f74163f;
        int i16 = this.f74165h;
        l lVar = this.f74164g;
        if (z16 && !this.f74166i) {
            lVar.a(i16, j0Var.o("fail device not support"));
            r();
            return;
        }
        if (this.f74167m) {
            lVar.a(i16, j0Var.o("ok"));
            r();
            return;
        }
        Context context = lVar.getContext();
        if (context == null) {
            lVar.a(i16, j0Var.o("fail:internal error invalid android context"));
            r();
            return;
        }
        h21.o0 o0Var = (h21.o0) lVar.b(h21.o0.class);
        if (o0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(o0Var.f258266d)) {
            lVar.a(i16, j0Var.o("fail"));
            r();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("OpenWeRunSettingName", o0Var.f258266d);
        intent.setClass(context, AppBrandOpenWeRunSettingUI.class);
        ue.h.a(context).j(intent, new ja(this));
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        ha haVar = new ha(this);
        if (rg0.j1.i().f345513a.f345603d) {
            haVar.run();
        } else {
            rg0.j1.i().m(new ia(this, haVar));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f74166i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f74167m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f74168n ? (byte) 1 : (byte) 0);
    }

    public JsApiOpenWeRunSetting$OpenWeRunSetting(Parcel parcel) {
        q(parcel);
    }
}
