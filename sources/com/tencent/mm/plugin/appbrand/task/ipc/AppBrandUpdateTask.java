package com.tencent.mm.plugin.appbrand.task.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import com.tencent.luggage.sdk.processes.s;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.task.n;
import fe.e;
import hc1.w;
import hc1.x;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB)\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u00a2\u0006\u0004\b\u0014\u0010\u0015B#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u00a2\u0006\u0004\b\u0014\u0010\u0018B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0014\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002H\u00d6\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u00d6\u0001R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/task/ipc/AppBrandUpdateTask;", "Lcom/tencent/mm/plugin/appbrand/task/ipc/AppBrandRegisterTask;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Loh5/f0;", "writeToParcel", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "m", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "x", "()Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "runtimeInfo", "Lcom/tencent/mm/plugin/appbrand/appstorage/ICommLibReader;", "commLibReader", "", "isMagicBrushFrameHost", "isEnteredFullscreenCustomLoading", "<init>", "(Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;Lcom/tencent/mm/plugin/appbrand/appstorage/ICommLibReader;ZZ)V", "Lge/n;", "rt", "(Lge/n;Lcom/tencent/mm/plugin/appbrand/appstorage/ICommLibReader;Z)V", "(Lge/n;Lcom/tencent/mm/plugin/appbrand/appstorage/ICommLibReader;)V", "hc1/w", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandUpdateTask extends AppBrandRegisterTask {
    public static final Parcelable.Creator<AppBrandUpdateTask> CREATOR;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final RuntimeInfo runtimeInfo;

    /* renamed from: n, reason: collision with root package name */
    public final ICommLibReader f83860n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f83861o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f83862p;

    static {
        new w(null);
        CREATOR = new x();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandUpdateTask(RuntimeInfo runtimeInfo, ICommLibReader iCommLibReader, boolean z16, boolean z17) {
        super(runtimeInfo, iCommLibReader);
        o.g(runtimeInfo, "runtimeInfo");
        this.runtimeInfo = runtimeInfo;
        this.f83860n = iCommLibReader;
        this.f83861o = z16;
        this.f83862p = z17;
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageRegisterTask, com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRegisterTask, com.tencent.luggage.sdk.processes.main.LuggageRegisterTask, com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt, com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeParcelable(this.runtimeInfo, i16);
        out.writeParcelable(this.f83860n, i16);
        out.writeInt(this.f83861o ? 1 : 0);
        out.writeInt(this.f83862p ? 1 : 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRegisterTask, com.tencent.luggage.sdk.processes.main.LuggageRegisterTask, com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt
    /* renamed from: x, reason: from getter */
    public RuntimeInfo getRuntimeInfo() {
        return this.runtimeInfo;
    }

    @Override // com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRegisterTask, com.tencent.luggage.sdk.processes.main.LuggageRegisterTask
    public void z(s record) {
        o.g(record, "record");
        super.z(record);
        boolean z16 = record instanceof n;
        n nVar = z16 ? (n) record : null;
        if (nVar != null) {
            nVar.f83894n = this.f83861o;
        }
        n nVar2 = z16 ? (n) record : null;
        if (nVar2 == null) {
            return;
        }
        nVar2.f83890j = this.f83862p;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBrandUpdateTask(ge.n rt5, ICommLibReader iCommLibReader, boolean z16) {
        o.g(rt5, "rt");
        RuntimeInfo runtimeInfoA = e.a(rt5);
        boolean z17 = false;
        if ((rt5 instanceof k6) && ((k6) rt5).n2() != null) {
            z17 = true;
        }
        this(runtimeInfoA, iCommLibReader, z17, z16);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppBrandUpdateTask(ge.n rt5, ICommLibReader iCommLibReader) {
        this(e.a(rt5), iCommLibReader, (rt5 instanceof k6) && ((k6) rt5).n2() != null, false);
        o.g(rt5, "rt");
    }
}
