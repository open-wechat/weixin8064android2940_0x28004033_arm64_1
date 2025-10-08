package sz1;

import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;

/* loaded from: classes13.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f359813d;

    /* renamed from: e */
    public final /* synthetic */ FaceActionUI f359814e;

    public q(FaceActionUI faceActionUI, int i16) {
        this.f359814e = faceActionUI;
        this.f359813d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        lq2.c.h(this.f359813d);
        this.f359814e.finish();
    }
}
