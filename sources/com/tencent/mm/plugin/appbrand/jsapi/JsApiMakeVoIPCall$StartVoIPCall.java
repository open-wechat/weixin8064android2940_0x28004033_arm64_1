package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.StartVoipCSResultEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes.dex */
class JsApiMakeVoIPCall$StartVoIPCall extends MainProcessTask {
    public static final Parcelable.Creator<JsApiMakeVoIPCall$StartVoIPCall> CREATOR = new x7();

    /* renamed from: f, reason: collision with root package name */
    public final j0 f74144f;

    /* renamed from: g, reason: collision with root package name */
    public final l f74145g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74146h;

    /* renamed from: i, reason: collision with root package name */
    public int f74147i;

    /* renamed from: m, reason: collision with root package name */
    public final IListener f74148m = new IListener<StartVoipCSResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.appbrand.jsapi.JsApiMakeVoIPCall$StartVoIPCall.1
        {
            this.__eventId = -689945029;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            StartVoipCSResultEvent startVoipCSResultEvent = (StartVoipCSResultEvent) iEvent;
            if (startVoipCSResultEvent == null) {
                return false;
            }
            int i16 = startVoipCSResultEvent.f52199g.f213722a;
            JsApiMakeVoIPCall$StartVoIPCall jsApiMakeVoIPCall$StartVoIPCall = JsApiMakeVoIPCall$StartVoIPCall.this;
            jsApiMakeVoIPCall$StartVoIPCall.f74147i = i16;
            jsApiMakeVoIPCall$StartVoIPCall.f74148m.dead();
            jsApiMakeVoIPCall$StartVoIPCall.c();
            return false;
        }
    };

    public JsApiMakeVoIPCall$StartVoIPCall(j0 j0Var, l lVar, int i16) {
        this.f74144f = j0Var;
        this.f74145g = lVar;
        this.f74146h = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74147i = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        r();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiMakeVoIPCall", "makeVoIPCall = %d", Integer.valueOf(this.f74147i));
        int i16 = this.f74147i;
        j0 j0Var = this.f74144f;
        int i17 = this.f74146h;
        l lVar = this.f74145g;
        if (i16 == 1) {
            lVar.a(i17, j0Var.o("cancel"));
            return;
        }
        if (i16 == 2) {
            lVar.a(i17, j0Var.o("ok"));
            return;
        }
        if (i16 == 3) {
            lVar.a(i17, j0Var.o("fail:network error"));
        } else if (i16 == 4) {
            lVar.a(i17, j0Var.o("fail:param not match"));
        } else {
            lVar.a(i17, j0Var.o("fail:unknow"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        this.f74148m.alive();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f74147i);
    }

    public JsApiMakeVoIPCall$StartVoIPCall(Parcel parcel) {
        q(parcel);
    }
}
