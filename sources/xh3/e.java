package xh3;

import android.util.SparseArray;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import rd5.t0;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f423829a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final SparseArray f423830b = new SparseArray();

    public final void a(int i16, String taskId, boolean z16, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        m2.j("MicroMsg.mix_background.BgMixManager", "notifyFinish, taskId:" + taskId + ", success:" + z16 + ", model:" + captureDataManager$CaptureVideoNormalModel, null);
        ((t0) t0.f344539d).h(new a(i16, taskId, z16, captureDataManager$CaptureVideoNormalModel), "BgMixManager_notifyFinish");
    }

    public final void b(int i16, String taskId) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        m2.j("MicroMsg.mix_background.BgMixManager", "notifyInit, taskId:".concat(taskId), null);
        ((t0) t0.f344539d).h(new b(i16, taskId), "BgMixManager_notifyInit");
    }

    public final void c(int i16, f callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        SparseArray sparseArray = f423830b;
        Set set = (Set) sparseArray.get(i16);
        if (set != null) {
            set.remove(callback);
        }
        boolean z16 = false;
        if (set != null && set.isEmpty()) {
            z16 = true;
        }
        if (z16) {
            sparseArray.remove(i16);
        }
    }
}
