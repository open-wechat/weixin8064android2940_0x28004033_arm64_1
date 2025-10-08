package com.tencent.luggage.sdk.processes.main;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.luggage.sdk.processes.h;
import com.tencent.luggage.sdk.processes.r;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.vb;
import com.tencent.mm.sdk.platformtools.m2;
import fe.b;
import fe.c;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0019\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u00d6\u0001\u00a8\u0006\r"}, d2 = {"Lcom/tencent/luggage/sdk/processes/main/LuggageInitTask;", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", "w", "Landroid/os/Parcel;", "parcel", "", "flags", "writeToParcel", "", "processName", "<init>", "(Ljava/lang/String;)V", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class LuggageInitTask extends MainProcessTask {
    public static final Parcelable.Creator<LuggageInitTask> CREATOR = new b();

    /* renamed from: f, reason: collision with root package name */
    public final String f29166f;

    public LuggageInitTask(String processName) {
        o.g(processName, "processName");
        this.f29166f = processName;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        r rVar;
        m2.j("LuggageInitTask", "runInMainProcess for " + this.f29166f, null);
        if (n0.h(vb.class)) {
            ((vb) n0.c(vb.class)).waitFor();
        }
        synchronized (r.f29197e) {
            rVar = r.f29198f;
            if (rVar == null) {
                o.o("INSTANCE_");
                throw null;
            }
        }
        Iterator it = rVar.h(new c(this)).iterator();
        while (it.hasNext()) {
            ((h) it.next()).s();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f29166f);
    }
}
