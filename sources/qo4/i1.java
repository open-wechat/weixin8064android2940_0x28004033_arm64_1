package qo4;

import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f338521d;

    public i1(WeakReference weakReference) {
        this.f338521d = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMActivity mMActivity = (MMActivity) this.f338521d.get();
        if (mMActivity == null || mMActivity.isFinishing() || mMActivity.isDestroyed()) {
            return;
        }
        mMActivity.getWindow().getDecorView().setSystemUiVisibility(mMActivity.getWindow().getDecorView().getSystemUiVisibility() | 256);
        int iC = eo.a.c(mMActivity);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FullScreenHelper", "setFullScreenAfterSetContentView to bodyView, height: %d, %d", Integer.valueOf(iC), Integer.valueOf(is4.a.b(mMActivity, 2)));
        mMActivity.getBodyView().setPadding(0, iC - is4.a.b(mMActivity, 2), 0, 0);
    }
}
