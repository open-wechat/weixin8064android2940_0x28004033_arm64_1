package j05;

import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f275515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275516e;

    public h(FrameLayout frameLayout, int i16) {
        this.f275515d = frameLayout;
        this.f275516e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = this.f275515d;
        boolean z16 = frameLayout instanceof ScrollView;
        int i16 = this.f275516e;
        if (z16) {
            ((ScrollView) frameLayout).smoothScrollBy(0, i16);
        } else if (frameLayout instanceof NestedScrollView) {
            ((NestedScrollView) frameLayout).t(0, i16, 250, false);
        }
    }
}
