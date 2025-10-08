package pp3;

import android.os.CancellationSignal;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsFileListUI;
import com.tencent.mm.ui.widget.dialog.r3;
import rd5.t0;

/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f329663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r3 f329664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FixToolsFileListUI f329665f;

    public k(CancellationSignal cancellationSignal, r3 r3Var, FixToolsFileListUI fixToolsFileListUI) {
        this.f329663d = cancellationSignal;
        this.f329664e = r3Var;
        this.f329665f = fixToolsFileListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zB = yp3.k.b(this.f329663d);
        ((t0) t0.f344539d).B(new j(this.f329664e, zB, this.f329665f));
    }
}
