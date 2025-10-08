package com.tencent.mm.plugin.appbrand.task.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.main.LuggageStashRuntimeTask;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import com.tencent.luggage.sdk.processes.s;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.task.n;
import fe.e;
import hc1.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0012\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0012\u0010\u0016J\u0019\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u00d6\u0001R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/task/ipc/AppBrandStashRuntimeTask;", "Lcom/tencent/luggage/sdk/processes/main/LuggageStashRuntimeTask;", "Landroid/os/Parcel;", "parcel", "", "flags", "Loh5/f0;", "writeToParcel", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "h", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "x", "()Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "runtimeInfo", "commLibVersion", "", "isMagicBrushFrameHost", "isEnteredFullscreenCustomLoading", "<init>", "(Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;IZZ)V", "Lcom/tencent/mm/plugin/appbrand/k6;", "rt", "(Lcom/tencent/mm/plugin/appbrand/k6;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandStashRuntimeTask extends LuggageStashRuntimeTask {
    public static final Parcelable.Creator<AppBrandStashRuntimeTask> CREATOR = new v();

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final RuntimeInfo runtimeInfo;

    /* renamed from: i, reason: collision with root package name */
    public final int f83856i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f83857m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f83858n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandStashRuntimeTask(RuntimeInfo runtimeInfo, int i16, boolean z16, boolean z17) {
        super(runtimeInfo);
        o.g(runtimeInfo, "runtimeInfo");
        this.runtimeInfo = runtimeInfo;
        this.f83856i = i16;
        this.f83857m = z16;
        this.f83858n = z17;
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageStashRuntimeTask, com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt, com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeParcelable(this.runtimeInfo, i16);
        out.writeInt(this.f83856i);
        out.writeInt(this.f83857m ? 1 : 0);
        out.writeInt(this.f83858n ? 1 : 0);
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageStashRuntimeTask, com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt
    /* renamed from: x, reason: from getter */
    public RuntimeInfo getRuntimeInfo() {
        return this.runtimeInfo;
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageStashRuntimeTask
    public void z(s record) {
        o.g(record, "record");
        boolean z16 = record instanceof n;
        n nVar = z16 ? (n) record : null;
        if (nVar != null) {
            nVar.f83894n = this.f83857m;
        }
        n nVar2 = z16 ? (n) record : null;
        if (nVar2 == null) {
            return;
        }
        nVar2.f83890j = this.f83858n;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBrandStashRuntimeTask(k6 rt5) {
        o.g(rt5, "rt");
        RuntimeInfo runtimeInfoA = e.a(rt5);
        ICommLibReader iCommLibReaderL2 = rt5.l2(false);
        this(runtimeInfoA, iCommLibReaderL2 != null ? iCommLibReaderL2.i() : -1, rt5.n2() != null, false);
    }
}
