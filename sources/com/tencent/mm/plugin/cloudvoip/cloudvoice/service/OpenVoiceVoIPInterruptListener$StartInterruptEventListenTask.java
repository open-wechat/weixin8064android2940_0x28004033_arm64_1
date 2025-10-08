package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes13.dex */
class OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask extends MainProcessTask {
    public static final Parcelable.Creator<OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask> CREATOR = new a3();

    /* renamed from: g, reason: collision with root package name */
    public final vw.h f90406g;

    /* renamed from: f, reason: collision with root package name */
    public int f90405f = -1;

    /* renamed from: h, reason: collision with root package name */
    public final IListener f90407h = new IListener<VoipEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.cloudvoip.cloudvoice.service.OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask.2
        {
            this.__eventId = -797557590;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((VoipEvent) iEvent).f52286g.f214525b;
            OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask openVoiceVoIPInterruptListener$StartInterruptEventListenTask = OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask.this;
            if (i16 == 11) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVoIPInterruptListener", "stop voIP event", null);
                openVoiceVoIPInterruptListener$StartInterruptEventListenTask.f90405f = 11;
                openVoiceVoIPInterruptListener$StartInterruptEventListenTask.c();
                return false;
            }
            if (i16 != 3) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVoIPInterruptListener", "start invite voIP event", null);
            openVoiceVoIPInterruptListener$StartInterruptEventListenTask.f90405f = 3;
            openVoiceVoIPInterruptListener$StartInterruptEventListenTask.c();
            return false;
        }
    };

    public OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask(vw.h hVar) {
        this.f90406g = hVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f90405f = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        vw.h hVar = this.f90406g;
        if (hVar != null) {
            int i16 = this.f90405f;
            if (i16 == 11) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVoIPInterruptListener", "onInterruptEnd", null);
                hVar.b();
            } else if (i16 == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVoIPInterruptListener", "onInterruptBegin", null);
                hVar.a();
            }
            this.f90405f = -1;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVoIPInterruptListener", "addListener", null);
        if (com.tencent.mm.sdk.event.d.f181880d.b(this.f90407h)) {
            return;
        }
        this.f90407h.alive();
        z2 z2VarA = z2.a();
        IListener iListener = this.f90407h;
        z2VarA.getClass();
        synchronized (z2.class) {
            z2.a().f90736a.add(iListener);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f90405f);
    }

    public OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask(Parcel parcel) {
        q(parcel);
    }
}
