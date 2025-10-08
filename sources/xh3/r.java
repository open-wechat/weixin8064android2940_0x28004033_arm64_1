package xh3;

import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;

/* loaded from: classes13.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f423894d;

    /* renamed from: e, reason: collision with root package name */
    public final CaptureDataManager$CaptureVideoNormalModel f423895e;

    public r(String taskId, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        this.f423894d = taskId;
        this.f423895e = captureDataManager$CaptureVideoNormalModel;
    }

    @Override // java.lang.Runnable
    public void run() {
        v.f423900d.remove(this);
        v.f423897a.c(n.f423880a.b(this.f423894d), this.f423895e);
    }
}
