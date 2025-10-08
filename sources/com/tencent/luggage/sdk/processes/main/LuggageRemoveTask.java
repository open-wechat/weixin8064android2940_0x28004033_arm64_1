package com.tencent.luggage.sdk.processes.main;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.luggage.sdk.processes.h;
import com.tencent.luggage.sdk.processes.r;
import com.tencent.mm.plugin.appbrand.vb;
import fe.e;
import fe.i;
import fe.j;
import ge.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016B\u0019\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0019J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\t\u0010\b\u001a\u00020\u0007H\u00d6\u0001J\u0019\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u00d6\u0001R\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/luggage/sdk/processes/main/LuggageRemoveTask;", "Lcom/tencent/luggage/sdk/processes/main/LuggageMainProcessTaskExt;", "Lcom/tencent/luggage/sdk/processes/h;", "Lcom/tencent/luggage/sdk/processes/w;", "process", "Loh5/f0;", "y", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "g", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "x", "()Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "runtimeInfo", "", "isForDestroy", "<init>", "(Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;Z)V", "Lge/n;", "rt", "(Lge/n;Z)V", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class LuggageRemoveTask extends LuggageMainProcessTaskExt {
    public static final Parcelable.Creator<LuggageRemoveTask> CREATOR = new i();

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final RuntimeInfo runtimeInfo;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f29172h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuggageRemoveTask(RuntimeInfo runtimeInfo, boolean z16) {
        super(runtimeInfo);
        o.g(runtimeInfo, "runtimeInfo");
        this.runtimeInfo = runtimeInfo;
        this.f29172h = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt, com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        this.runtimeInfo.writeToParcel(out, i16);
        out.writeInt(this.f29172h ? 1 : 0);
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt
    /* renamed from: x, reason: from getter */
    public RuntimeInfo getRuntimeInfo() {
        return this.runtimeInfo;
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt
    public void y(h process) {
        r rVar;
        o.g(process, "process");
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
        rVar.i(getRuntimeInfo().f29176e, getRuntimeInfo().f29177f, new j(process));
        if (this.f29172h) {
            new LuggageOnRuntimeFinishTask(getRuntimeInfo()).w();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LuggageRemoveTask(n rt5, boolean z16) {
        this(e.a(rt5), z16);
        o.g(rt5, "rt");
    }
}
