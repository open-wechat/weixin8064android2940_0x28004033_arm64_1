package s65;

import com.tencent.mm.view.PhotoView;

/* loaded from: classes14.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f352455d;

    public g3(h3 h3Var) {
        this.f352455d = h3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h3 h3Var = this.f352455d;
        h3Var.f352493t.W.run();
        PhotoView photoView = h3Var.f352493t;
        photoView.W = null;
        photoView.invalidate();
    }
}
