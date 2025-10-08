package t15;

import com.tencent.mm.ui.matrix.MatrixBaseLeakResultUI;

/* loaded from: classes7.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MatrixBaseLeakResultUI f360267d;

    public h(MatrixBaseLeakResultUI matrixBaseLeakResultUI) {
        this.f360267d = matrixBaseLeakResultUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f360267d.f = 2;
    }
}
