package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.event.IListener;
import java.util.Iterator;

/* loaded from: classes13.dex */
class OpenVoiceVoIPInterruptListener$StopInterruptEventListenTask extends MainProcessTask {
    public static final Parcelable.Creator<OpenVoiceVoIPInterruptListener$StopInterruptEventListenTask> CREATOR = new b3();

    public OpenVoiceVoIPInterruptListener$StopInterruptEventListenTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVoIPInterruptListener", "removeListener", null);
        z2 z2VarA = z2.a();
        z2VarA.getClass();
        synchronized (z2.class) {
            Iterator it = z2VarA.f90736a.iterator();
            while (it.hasNext()) {
                ((IListener) it.next()).dead();
            }
            z2VarA.f90736a.clear();
        }
    }

    public OpenVoiceVoIPInterruptListener$StopInterruptEventListenTask(Parcel parcel) {
        q(parcel);
    }
}
