package com.tencent.mm.plugin.appbrand.media.record;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes13.dex */
class AudioRecordVoIPInterruptListener$StopInterruptEventListenTask extends MainProcessTask {
    public static final Parcelable.Creator<AudioRecordVoIPInterruptListener$StopInterruptEventListenTask> CREATOR = new h0();

    public AudioRecordVoIPInterruptListener$StopInterruptEventListenTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "removeListener", null);
        f0 f0VarA = f0.a();
        f0VarA.getClass();
        synchronized (f0.class) {
            Iterator it = f0VarA.f80872a.iterator();
            while (it.hasNext()) {
                ((IListener) it.next()).dead();
            }
            f0VarA.f80872a.clear();
        }
    }

    public AudioRecordVoIPInterruptListener$StopInterruptEventListenTask(Parcel parcel) {
        q(parcel);
    }
}
