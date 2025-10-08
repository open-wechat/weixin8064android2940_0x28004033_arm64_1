package com.tencent.luggage.sdk.processes.main;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.luggage.sdk.processes.h;
import com.tencent.luggage.sdk.processes.r;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.vb;
import com.tencent.mm.sdk.platformtools.m2;
import fe.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.d0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\r\u00a2\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0019\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u00d6\u0001R\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/luggage/sdk/processes/main/LuggageMainProcessTaskExt;", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", "w", "Lcom/tencent/luggage/sdk/processes/h;", "Lcom/tencent/luggage/sdk/processes/w;", "process", "y", "Landroid/os/Parcel;", "parcel", "", "flags", "writeToParcel", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "f", "Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "x", "()Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "runtimeInfo", "<init>", "(Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;)V", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class LuggageMainProcessTaskExt extends MainProcessTask {
    public static final Parcelable.Creator<LuggageMainProcessTaskExt> CREATOR = new d();

    /* renamed from: f, reason: from kotlin metadata */
    public final RuntimeInfo runtimeInfo;

    public LuggageMainProcessTaskExt(RuntimeInfo runtimeInfo) {
        o.g(runtimeInfo, "runtimeInfo");
        this.runtimeInfo = runtimeInfo;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        h hVarE;
        r rVar;
        try {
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
            hVarE = rVar.e(getRuntimeInfo().f29175d);
        } catch (Exception unused) {
            m2.s("Luggage.LuggageMainProcessTaskExt", "Main process index list has been changed and give up registering task.The consequence is we can't do clearDuplicatedApp() because runtime record is lost. processIndex:" + getRuntimeInfo().f29175d + ", appId:" + getRuntimeInfo().f29176e, null);
            hVarE = null;
        }
        if (hVarE == null) {
            return;
        }
        m2.j("Luggage.LuggageMainProcessTaskExt", "runInMainProcess: [" + getRuntimeInfo().f29176e + "] run [" + getClass().getSimpleName() + "] by process [" + getRuntimeInfo().f29175d + "][" + hVarE.i() + ']', null);
        try {
            y(hVarE);
        } catch (Throwable th6) {
            Object[] objArr = new Object[5];
            objArr[0] = getClass().getCanonicalName();
            objArr[1] = th6.getMessage();
            objArr[2] = th6.getStackTrace();
            if (n0.h(vb.class)) {
                ((vb) n0.c(vb.class)).waitFor();
            }
            synchronized (r.f29197e) {
                r rVar2 = r.f29198f;
                if (rVar2 == null) {
                    o.o("INSTANCE_");
                    throw null;
                }
                List listK = rVar2.k();
                ArrayList arrayList = new ArrayList(d0.q(listK, 10));
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    arrayList.add(((h) it.next()).toString());
                }
                Iterator it5 = arrayList.iterator();
                if (!it5.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object next = it5.next();
                while (it5.hasNext()) {
                    next = ((String) next) + '\n' + ((String) it5.next());
                }
                objArr[3] = (String) next;
                objArr[4] = getRuntimeInfo();
                m2.e("Luggage.LuggageMainProcessTaskExt", "invoke[%s]: fatal error[%s][%s]\ndump processes[%s]\ndump origin invoke info[%s]", objArr);
                throw th6;
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        this.runtimeInfo.writeToParcel(out, i16);
    }

    /* renamed from: x, reason: from getter */
    public RuntimeInfo getRuntimeInfo() {
        return this.runtimeInfo;
    }

    public void y(h process) {
        o.g(process, "process");
    }
}
