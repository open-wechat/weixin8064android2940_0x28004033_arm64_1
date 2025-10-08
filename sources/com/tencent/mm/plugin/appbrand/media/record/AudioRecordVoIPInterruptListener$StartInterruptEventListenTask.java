package com.tencent.mm.plugin.appbrand.media.record;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.ExitMultiTalkRoomEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
class AudioRecordVoIPInterruptListener$StartInterruptEventListenTask extends MainProcessTask {
    public static final Parcelable.Creator<AudioRecordVoIPInterruptListener$StartInterruptEventListenTask> CREATOR = new g0();

    /* renamed from: f, reason: collision with root package name */
    public int f80835f = -1;

    /* renamed from: g, reason: collision with root package name */
    public final k f80836g;

    /* renamed from: h, reason: collision with root package name */
    public final IListener f80837h;

    /* renamed from: i, reason: collision with root package name */
    public final IListener f80838i;

    public AudioRecordVoIPInterruptListener$StartInterruptEventListenTask(k kVar) {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f80837h = new IListener<ExitMultiTalkRoomEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.media.record.AudioRecordVoIPInterruptListener$StartInterruptEventListenTask.2
            {
                this.__eventId = -2057571736;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AudioRecordVoIPInterruptListener$StartInterruptEventListenTask.this.c();
                m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "exit multi talk room event", null);
                return false;
            }
        };
        this.f80838i = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.media.record.AudioRecordVoIPInterruptListener$StartInterruptEventListenTask.3
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((VoipEvent) iEvent).f52286g.f214525b;
                AudioRecordVoIPInterruptListener$StartInterruptEventListenTask audioRecordVoIPInterruptListener$StartInterruptEventListenTask = AudioRecordVoIPInterruptListener$StartInterruptEventListenTask.this;
                if (i16 == 11) {
                    m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "stop voIP event", null);
                    audioRecordVoIPInterruptListener$StartInterruptEventListenTask.f80835f = 11;
                    audioRecordVoIPInterruptListener$StartInterruptEventListenTask.c();
                    return true;
                }
                if (i16 != 3) {
                    return false;
                }
                m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "start invite voIP event", null);
                audioRecordVoIPInterruptListener$StartInterruptEventListenTask.f80835f = 3;
                audioRecordVoIPInterruptListener$StartInterruptEventListenTask.c();
                return true;
            }
        };
        this.f80836g = kVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f80835f = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        k kVar = this.f80836g;
        if (kVar != null) {
            int i16 = this.f80835f;
            if (i16 == 11) {
                m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "onInterruptEnd", null);
                kVar.b();
            } else if (i16 == 3) {
                m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "onInterruptBegin", null);
                kVar.a();
            }
            this.f80835f = -1;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "addListener", null);
        com.tencent.mm.sdk.event.d dVar = com.tencent.mm.sdk.event.d.f181880d;
        IListener iListener = this.f80837h;
        if (!dVar.b(iListener)) {
            iListener.alive();
            f0.a().getClass();
            synchronized (f0.class) {
                f0.a().f80872a.add(iListener);
            }
        }
        IListener iListener2 = this.f80838i;
        if (dVar.b(iListener2)) {
            return;
        }
        iListener2.alive();
        f0.a().getClass();
        synchronized (f0.class) {
            f0.a().f80872a.add(iListener2);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f80835f);
    }

    public AudioRecordVoIPInterruptListener$StartInterruptEventListenTask(Parcel parcel) {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f80837h = new IListener<ExitMultiTalkRoomEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.media.record.AudioRecordVoIPInterruptListener$StartInterruptEventListenTask.2
            {
                this.__eventId = -2057571736;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AudioRecordVoIPInterruptListener$StartInterruptEventListenTask.this.c();
                m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "exit multi talk room event", null);
                return false;
            }
        };
        this.f80838i = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.media.record.AudioRecordVoIPInterruptListener$StartInterruptEventListenTask.3
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((VoipEvent) iEvent).f52286g.f214525b;
                AudioRecordVoIPInterruptListener$StartInterruptEventListenTask audioRecordVoIPInterruptListener$StartInterruptEventListenTask = AudioRecordVoIPInterruptListener$StartInterruptEventListenTask.this;
                if (i16 == 11) {
                    m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "stop voIP event", null);
                    audioRecordVoIPInterruptListener$StartInterruptEventListenTask.f80835f = 11;
                    audioRecordVoIPInterruptListener$StartInterruptEventListenTask.c();
                    return true;
                }
                if (i16 != 3) {
                    return false;
                }
                m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "start invite voIP event", null);
                audioRecordVoIPInterruptListener$StartInterruptEventListenTask.f80835f = 3;
                audioRecordVoIPInterruptListener$StartInterruptEventListenTask.c();
                return true;
            }
        };
        q(parcel);
    }
}
