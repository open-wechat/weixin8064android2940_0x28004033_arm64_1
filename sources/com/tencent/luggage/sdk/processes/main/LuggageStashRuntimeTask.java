package com.tencent.luggage.sdk.processes.main;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.luggage.sdk.processes.h;
import com.tencent.luggage.sdk.processes.r;
import com.tencent.luggage.sdk.processes.s;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.vb;
import com.tencent.mm.sdk.platformtools.m2;
import fe.e;
import fe.k;
import ge.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n\u00a2\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0010\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004H\u00d6\u0001J\u0019\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u00d6\u0001R\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/luggage/sdk/processes/main/LuggageStashRuntimeTask;", "Lcom/tencent/luggage/sdk/processes/main/LuggageMainProcessTaskExt;", "Loh5/f0;", "w", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "g", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "x", "()Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "runtimeInfo", "<init>", "(Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;)V", "Lge/n;", "rt", "(Lge/n;)V", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class LuggageStashRuntimeTask extends LuggageMainProcessTaskExt {
    public static final Parcelable.Creator<LuggageStashRuntimeTask> CREATOR = new k();

    /* renamed from: g, reason: from kotlin metadata */
    public final RuntimeInfo runtimeInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuggageStashRuntimeTask(RuntimeInfo runtimeInfo) {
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
        String appId = getRuntimeInfo().f29176e;
        int i16 = getRuntimeInfo().f29177f;
        int i17 = getRuntimeInfo().f29175d;
        String instanceId = getRuntimeInfo().f29180i;
        AppBrandInitConfig initConfig = getRuntimeInfo().f29182n;
        o.g(appId, "appId");
        o.g(instanceId, "instanceId");
        o.g(initConfig, "initConfig");
        m2.j("Luggage.LuggageMiniProgramProcessManager", "stashPersistentApp: appId[%s]versionType[%d]instanceId[%s]processIndex[%d]", appId, Integer.valueOf(i16), instanceId, Integer.valueOf(i17));
        s sVarF = h.f(rVar.e(i17), appId, 0, 2, null);
        if (sVarF == null) {
            sVarF = rVar.e(i17).n(appId, true, i16, instanceId, initConfig);
        } else {
            sVarF.f29204e = true;
        }
        z(sVarF);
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

    public void z(s record) {
        o.g(record, "record");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LuggageStashRuntimeTask(n rt5) {
        this(e.a(rt5));
        o.g(rt5, "rt");
    }
}
