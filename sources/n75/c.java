package n75;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public float f309339d;

    /* renamed from: e */
    public final boolean f309340e;

    /* renamed from: f */
    public int f309341f;

    /* renamed from: g */
    public long f309342g;

    /* renamed from: h */
    public long f309343h;

    /* renamed from: i */
    public final /* synthetic */ f f309344i;

    public c(f fVar, float f16, boolean z16) {
        this.f309344i = fVar;
        this.f309339d = f16;
        this.f309340e = z16;
        g75.b bVar = fVar.f309349c;
        if (bVar == null) {
            o.o("cValues");
            throw null;
        }
        this.f309341f = bVar.f236617b;
        this.f309343h = AnimationUtils.currentAnimationTimeMillis();
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f309344i;
        if (fVar.f309350d != this || fVar.f309348b.f309330b.f303052h) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j16 = jCurrentAnimationTimeMillis - this.f309343h;
        float fPow = this.f309339d * ((float) Math.pow(0.98f, (jCurrentAnimationTimeMillis - this.f309342g) / (1000.0f / 10)));
        this.f309339d = fPow;
        float f16 = fPow * ((j16 * 1.0f) / 1000);
        if (Math.abs(f16) <= 1.0f) {
            fVar.f309350d = null;
            return;
        }
        this.f309343h = jCurrentAnimationTimeMillis;
        int i16 = this.f309341f + ((int) f16);
        this.f309341f = i16;
        g75.b bVar = fVar.f309349c;
        if (bVar == null) {
            o.o("cValues");
            throw null;
        }
        int i17 = bVar.f236617b * i16;
        WxRefreshLayout wxRefreshLayout = fVar.f309347a;
        if (i17 > 0) {
            wxRefreshLayout.t(i16, true);
            wxRefreshLayout.getF200392w().postDelayed(this, 10);
            return;
        }
        fVar.f309350d = null;
        wxRefreshLayout.t(0, true);
        i75.b contentView = wxRefreshLayout.getContentView();
        View view = contentView != null ? ((o75.b) contentView).f317253i : null;
        int i18 = (int) (-this.f309339d);
        boolean z16 = view instanceof ScrollView;
        boolean z17 = this.f309340e;
        if (z16) {
            if (z17) {
                ((ScrollView) view).smoothScrollBy(0, i18);
            } else {
                ((ScrollView) view).fling(i18);
            }
        } else if (view instanceof AbsListView) {
            ((AbsListView) view).fling(i18);
        } else if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i18);
        } else if (view instanceof NestedScrollView) {
            if (z17) {
                ((NestedScrollView) view).t(0, i18, 250, false);
            } else {
                ((NestedScrollView) view).d(i18);
            }
        } else if (view instanceof RecyclerView) {
            if (z17) {
                ((RecyclerView) view).smoothScrollBy(0, i18);
            } else {
                ((RecyclerView) view).q0(0, i18);
            }
        }
        g75.b bVar2 = fVar.f309349c;
        if (bVar2 == null) {
            o.o("cValues");
            throw null;
        }
        if (!bVar2.f236621f || f16 <= 0.0f) {
            return;
        }
        bVar2.f236621f = false;
    }
}
