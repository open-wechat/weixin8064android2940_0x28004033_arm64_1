package com.tencent.mm.plugin.appbrand.media.record;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
class AudioRecordVoIPInterruptListener$CheckInterruptTask extends MainProcessTask {
    public static final Parcelable.Creator<AudioRecordVoIPInterruptListener$CheckInterruptTask> CREATOR = new e0();

    /* renamed from: f, reason: collision with root package name */
    public boolean f80834f = false;

    public AudioRecordVoIPInterruptListener$CheckInterruptTask(k kVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f80834f = parcel.readInt() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        this.f80834f = false;
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        boolean z16 = voipCheckIsDeviceUsingEvent.f52284g.f214313c;
        boolean zH = gp.b.H();
        m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "isVoipUsing:%b, isMultiTalkUsing:%b, isAppBrandVoiceUsing:%b", Boolean.valueOf(z16), Boolean.valueOf(zH), Boolean.valueOf(gp.b.d()));
        this.f80834f = z16 || zH;
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f80834f ? 1 : 0);
    }

    public AudioRecordVoIPInterruptListener$CheckInterruptTask(Parcel parcel) {
        q(parcel);
    }
}
