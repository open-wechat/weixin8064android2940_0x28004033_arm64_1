package com.tencent.luggage.sdk.processes.main;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.luggage.sdk.processes.r;
import com.tencent.luggage.sdk.processes.s;
import com.tencent.luggage.sdk.processes.t;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.task.j;
import com.tencent.mm.plugin.appbrand.vb;
import com.tencent.mm.sdk.platformtools.m2;
import fe.e;
import fe.h;
import ge.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\r\u00a2\u0006\u0004\b\u0013\u0010\u0014B\u0011\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0013\u0010\u0017J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\t\u0010\b\u001a\u00020\u0007H\u00d6\u0001J\u0019\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u00d6\u0001R\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/luggage/sdk/processes/main/LuggageRegisterTask;", "Lcom/tencent/luggage/sdk/processes/main/LuggageMainProcessTaskExt;", "Lcom/tencent/luggage/sdk/processes/h;", "Lcom/tencent/luggage/sdk/processes/w;", "process", "Loh5/f0;", "y", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "g", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "x", "()Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "runtimeInfo", "<init>", "(Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;)V", "Lge/n;", "rt", "(Lge/n;)V", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class LuggageRegisterTask extends LuggageMainProcessTaskExt {
    public static final Parcelable.Creator<LuggageRegisterTask> CREATOR = new h();

    /* renamed from: g, reason: from kotlin metadata */
    public final RuntimeInfo runtimeInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuggageRegisterTask(RuntimeInfo runtimeInfo) {
        super(runtimeInfo);
        o.g(runtimeInfo, "runtimeInfo");
        this.runtimeInfo = runtimeInfo;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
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

    @Override // com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt
    public void y(com.tencent.luggage.sdk.processes.h process) {
        r rVar;
        o.g(process, "process");
        s sVarF = com.tencent.luggage.sdk.processes.h.f(process, getRuntimeInfo().f29176e, 0, 2, null);
        if (sVarF == null) {
            String appId = getRuntimeInfo().f29176e;
            int i16 = getRuntimeInfo().f29177f;
            String instanceId = getRuntimeInfo().f29180i;
            AppBrandInitConfig initConfig = getRuntimeInfo().f29182n;
            boolean z16 = getRuntimeInfo().f29183o;
            o.g(appId, "appId");
            o.g(instanceId, "instanceId");
            o.g(initConfig, "initConfig");
            sVarF = ((j) process).n(appId, z16, i16, instanceId, initConfig);
        }
        if (getRuntimeInfo().f29177f != sVarF.f29201b) {
            m2.e("Luggage.LuggageRegisterTask", "runInMainProcess appId:" + getRuntimeInfo().f29176e + ", instanceId:" + getRuntimeInfo().f29180i + ", runtimeInfo.versionType(" + getRuntimeInfo().f29177f + ") != record.debugType(" + sVarF.f29201b + ')', null);
            return;
        }
        sVarF.f29204e = getRuntimeInfo().f29183o;
        String str = getRuntimeInfo().f29180i;
        o.g(str, "<set-?>");
        sVarF.f29207h = str;
        AppBrandInitConfig appBrandInitConfig = getRuntimeInfo().f29182n;
        o.g(appBrandInitConfig, "<set-?>");
        sVarF.f29203d = appBrandInitConfig;
        z(sVarF);
        sVarF.f29202c = t.f29210f;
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
        String excludeInstanceId = sVarF.f29207h;
        String appId2 = sVarF.f29200a;
        o.g(excludeInstanceId, "excludeInstanceId");
        o.g(appId2, "appId");
        for (com.tencent.luggage.sdk.processes.h hVar : rVar.k()) {
            if (!o.b(process.i(), hVar.i())) {
                hVar.d(appId2, true);
            } else if (o.b(process, hVar)) {
                hVar.c(excludeInstanceId, appId2, true);
            } else {
                hVar.d(appId2, false);
            }
        }
    }

    public void z(s record) {
        o.g(record, "record");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LuggageRegisterTask(n rt5) {
        this(e.a(rt5));
        o.g(rt5, "rt");
    }
}
