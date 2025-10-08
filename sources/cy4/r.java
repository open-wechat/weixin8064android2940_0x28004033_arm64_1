package cy4;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f206895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206896e;

    public r(y yVar, int i16) {
        this.f206895d = yVar;
        this.f206896e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar;
        WeakReference weakReference = this.f206895d.A;
        if (weakReference == null || (mVar = (m) weakReference.get()) == null) {
            return;
        }
        boolean z16 = mVar.f206888u;
        int i16 = this.f206896e;
        if (z16) {
            mVar.getLayoutParams().height = i16;
        } else {
            mVar.f206877g = i16;
            int i17 = (int) (i16 * mVar.f206874d);
            mVar.f206879i = i17;
            mVar.f206880m = (int) (i17 * mVar.f206875e);
            ViewGroup.LayoutParams layoutParams = mVar.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.height = mVar.f206879i;
            layoutParams2.gravity = 80;
            mVar.setLayoutParams(layoutParams2);
        }
        mVar.invalidate();
        oh5.g gVar = y.E;
        m2.j("MicroMsg.ExpandableHalfScreenChattingUIC", "curHeight: " + i16 + " mFullScreenHeight: " + mVar.f206877g + ", mCollapsedScreenHeight: " + mVar.f206879i, null);
    }
}
