package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import h21.m3;
import r53.i3;
import rg0.j1;

/* loaded from: classes8.dex */
public class JsApiChattingTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiChattingTask> CREATOR = new m();

    /* renamed from: f, reason: collision with root package name */
    public String f75762f;

    /* renamed from: g, reason: collision with root package name */
    public String f75763g;

    /* renamed from: h, reason: collision with root package name */
    public String f75764h;

    /* renamed from: i, reason: collision with root package name */
    public String f75765i;

    /* renamed from: m, reason: collision with root package name */
    public Runnable f75766m;

    public JsApiChattingTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f75762f = parcel.readString();
        this.f75764h = parcel.readString();
        this.f75765i = parcel.readString();
        this.f75763g = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f75766m;
        if (runnable != null) {
            runnable.run();
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        if (!j1.b().f345558p) {
            c();
            return;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f75764h, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            d3 d3Var = new d3(this.f75764h);
            d3Var.setType(0);
            d3Var.U1(this.f75765i);
            ((u1) ((i3) j1.s(i3.class))).fa().h0(d3Var);
            m2.j("MicroMsg.JsApiChattingTask", "%s save to contact_table", this.f75764h);
        }
        if (!x8.K0(this.f75763g)) {
            ((m3) ((z4) bv4.n0.c(z4.class))).ma(this.f75763g, new k(this));
        }
        ((m3) ((z4) bv4.n0.c(z4.class))).ma(this.f75764h, new l(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f75762f);
        parcel.writeString(this.f75764h);
        parcel.writeString(this.f75765i);
        parcel.writeString(this.f75763g);
    }

    public JsApiChattingTask(Parcel parcel) {
        q(parcel);
    }
}
