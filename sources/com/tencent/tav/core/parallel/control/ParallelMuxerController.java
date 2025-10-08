package com.tencent.tav.core.parallel.control;

import android.os.Handler;
import androidx.lifecycle.k0;
import com.tencent.tav.core.AssetParallelSegmentStatus;
import com.tencent.tav.core.parallel.info.PipelineWorkInfo;
import com.tencent.tav.core.parallel.viewmodel.ParallelWorkResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B)\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007R2\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/tav/core/parallel/control/ParallelMuxerController;", "Landroidx/lifecycle/k0;", "", "Lcom/tencent/tav/core/parallel/viewmodel/ParallelWorkResult;", "", "allWorkSuccess", "p0", "Loh5/f0;", "onChanged", "exportSuccess", "exportFail", "Ljava/util/ArrayList;", "Lcom/tencent/tav/core/parallel/info/PipelineWorkInfo;", "Lkotlin/collections/ArrayList;", "exportWork", "Ljava/util/ArrayList;", "getExportWork", "()Ljava/util/ArrayList;", "setExportWork", "(Ljava/util/ArrayList;)V", "Landroid/os/Handler;", "exportHandler", "Landroid/os/Handler;", "getExportHandler", "()Landroid/os/Handler;", "setExportHandler", "(Landroid/os/Handler;)V", "<init>", "(Ljava/util/ArrayList;Landroid/os/Handler;)V", "tav-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ParallelMuxerController implements k0 {
    private Handler exportHandler;
    private ArrayList<PipelineWorkInfo> exportWork;

    public ParallelMuxerController(ArrayList<PipelineWorkInfo> exportWork, Handler handler) {
        o.g(exportWork, "exportWork");
        this.exportWork = exportWork;
        this.exportHandler = handler;
    }

    private final boolean allWorkSuccess() {
        ArrayList<PipelineWorkInfo> arrayList = this.exportWork;
        Object obj = null;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((PipelineWorkInfo) next).getIndicator().getSegmentStatus() != AssetParallelSegmentStatus.AssetReaderStatusWriteFinish) {
                    obj = next;
                    break;
                }
            }
            obj = (PipelineWorkInfo) obj;
        }
        return obj == null;
    }

    public final void exportFail() {
    }

    public final void exportSuccess() {
        Handler handler = this.exportHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.tav.core.parallel.control.ParallelMuxerController.exportSuccess.1
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public final Handler getExportHandler() {
        return this.exportHandler;
    }

    public final ArrayList<PipelineWorkInfo> getExportWork() {
        return this.exportWork;
    }

    public final void setExportHandler(Handler handler) {
        this.exportHandler = handler;
    }

    public final void setExportWork(ArrayList<PipelineWorkInfo> arrayList) {
        o.g(arrayList, "<set-?>");
        this.exportWork = arrayList;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(List<ParallelWorkResult> list) {
        boolean z16 = false;
        if (list != null && list.size() == this.exportWork.size()) {
            z16 = true;
        }
        if (z16) {
            if (allWorkSuccess()) {
                exportSuccess();
            } else {
                exportFail();
            }
        }
    }
}
