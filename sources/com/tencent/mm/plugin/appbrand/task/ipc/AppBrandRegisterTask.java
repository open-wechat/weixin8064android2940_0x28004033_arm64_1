package com.tencent.mm.plugin.appbrand.task.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.h;
import com.tencent.luggage.sdk.processes.main.LuggageRegisterTask;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import com.tencent.luggage.sdk.processes.s;
import com.tencent.mm.ipcinvoker.i0;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.task.n;
import fe.e;
import hc1.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0018J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0019\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u00d6\u0001R\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/task/ipc/AppBrandRegisterTask;", "Lcom/tencent/luggage/sdk/processes/main/LuggageRegisterTask;", "Lcom/tencent/luggage/sdk/processes/h;", "Lcom/tencent/luggage/sdk/processes/w;", "process", "Loh5/f0;", "y", "Landroid/os/Parcel;", "parcel", "", "flags", "writeToParcel", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "h", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "x", "()Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "runtimeInfo", "Lcom/tencent/mm/plugin/appbrand/appstorage/ICommLibReader;", "commLibReader", "<init>", "(Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;Lcom/tencent/mm/plugin/appbrand/appstorage/ICommLibReader;)V", "Lge/n;", "rt", "(Lge/n;Lcom/tencent/mm/plugin/appbrand/appstorage/ICommLibReader;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class AppBrandRegisterTask extends LuggageRegisterTask {
    public static final Parcelable.Creator<AppBrandRegisterTask> CREATOR = new p();

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final RuntimeInfo runtimeInfo;

    /* renamed from: i, reason: collision with root package name */
    public final ICommLibReader f83852i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandRegisterTask(RuntimeInfo runtimeInfo, ICommLibReader iCommLibReader) {
        super(runtimeInfo);
        o.g(runtimeInfo, "runtimeInfo");
        this.runtimeInfo = runtimeInfo;
        this.f83852i = iCommLibReader;
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageRegisterTask, com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt, com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeParcelable(this.runtimeInfo, i16);
        out.writeParcelable(this.f83852i, i16);
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageRegisterTask, com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt
    /* renamed from: x, reason: from getter */
    public RuntimeInfo getRuntimeInfo() {
        return this.runtimeInfo;
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageRegisterTask, com.tencent.luggage.sdk.processes.main.LuggageMainProcessTaskExt
    public void y(h process) {
        o.g(process, "process");
        super.y(process);
        String strI = process.i();
        if (strI != null) {
            if (strI.length() > 0) {
                i0.a(strI);
            }
        }
    }

    @Override // com.tencent.luggage.sdk.processes.main.LuggageRegisterTask
    public void z(s record) {
        o.g(record, "record");
        n nVar = record instanceof n ? (n) record : null;
        if (nVar == null) {
            return;
        }
        nVar.f83895o = this.f83852i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppBrandRegisterTask(ge.n rt5, ICommLibReader iCommLibReader) {
        this(e.a(rt5), iCommLibReader);
        o.g(rt5, "rt");
    }
}
