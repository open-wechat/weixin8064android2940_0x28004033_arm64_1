package com.tencent.luggage.sdk.processes.main;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.luggage.sdk.processes.h;
import com.tencent.luggage.sdk.processes.r;
import com.tencent.mm.plugin.appbrand.api.OnWeAppFinishedEvent;
import com.tencent.mm.plugin.appbrand.task.e;
import com.tencent.mm.plugin.appbrand.task.j;
import com.tencent.mm.plugin.appbrand.task.n;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.plugin.appbrand.vb;
import com.tencent.mm.sdk.platformtools.m2;
import fe.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\n\u00a2\u0006\u0004\b\u0012\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0012\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004H\u00d6\u0001J\u0019\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u00d6\u0001R\"\u0010\u0011\u001a\u00020\n8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/luggage/sdk/processes/main/LuggageOnRuntimeFinishTask;", "Lcom/tencent/luggage/sdk/processes/main/LuggageMainProcessTaskExt;", "Loh5/f0;", "w", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "g", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "x", "()Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "z", "(Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;)V", "runtimeInfo", "<init>", "Lge/n;", "rt", "(Lge/n;)V", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class LuggageOnRuntimeFinishTask extends LuggageMainProcessTaskExt {
    public static final Parcelable.Creator<LuggageOnRuntimeFinishTask> CREATOR = new f();

    /* renamed from: g, reason: from kotlin metadata */
    public RuntimeInfo runtimeInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuggageOnRuntimeFinishTask(RuntimeInfo runtimeInfo) {
        super(runtimeInfo);
        o.g(runtimeInfo, "runtimeInfo");
        this.runtimeInfo = runtimeInfo;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt, com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        r rVar;
        super.w();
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
        RuntimeInfo runtimeInfo = getRuntimeInfo();
        o.g(runtimeInfo, "runtimeInfo");
        String str = runtimeInfo.f29176e;
        j jVar = (j) ((s0) rVar).g(str);
        n nVar = (n) (jVar != null ? h.f(jVar, str, 0, 2, null) : null);
        StringBuilder sb6 = new StringBuilder("onRuntimeFinish appId=");
        sb6.append(str);
        sb6.append(", record=");
        sb6.append(nVar != null ? Integer.valueOf(nVar.hashCode()) : null);
        m2.j("MicroMsg.AppBrandProcessesManager", sb6.toString(), null);
        if (nVar != null && nVar.f83891k) {
            nVar.f83891k = false;
        }
        e eVar = (e) n0.c(e.class);
        if (eVar != null) {
            e.aa(eVar, runtimeInfo.f29180i, null, 2, null);
        }
        new OnWeAppFinishedEvent(runtimeInfo.f29181m, str).e();
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt, com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        this.runtimeInfo.writeToParcel(out, i16);
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt
    /* renamed from: x, reason: from getter */
    public RuntimeInfo getRuntimeInfo() {
        return this.runtimeInfo;
    }

    public void z(RuntimeInfo runtimeInfo) {
        o.g(runtimeInfo, "<set-?>");
        this.runtimeInfo = runtimeInfo;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LuggageOnRuntimeFinishTask(ge.n rt5) {
        this(fe.e.a(rt5));
        o.g(rt5, "rt");
    }
}
