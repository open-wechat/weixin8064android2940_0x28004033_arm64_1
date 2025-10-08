package d82;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.TextureView;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.rtmp.ui.TXCloudVideoView;
import vt.i0;
import wt.e0;

/* loaded from: classes13.dex */
public final class g extends c {

    /* renamed from: v, reason: collision with root package name */
    public final Activity f208989v;

    /* renamed from: w, reason: collision with root package name */
    public FrameLayout f208990w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f208991x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, Activity activity) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f208989v = activity;
        this.f208991x = oh5.h.a(new f(context));
    }

    @Override // b82.b, a82.a
    public void c() {
        g82.a aVar = g82.a.f236748a;
        try {
            new e(this).invoke();
        } catch (Throwable th6) {
            m2.e("FinderLiveFluentUtil", "safeInvoke exception ", th6);
        }
    }

    @Override // d82.c, b82.a
    public void k() {
        ViewTreeObserver viewTreeObserver;
        WindowManager.LayoutParams layoutParamsA = g82.a.f236748a.a();
        this.f208990w = new FrameLayout(this.f13021d);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(w() ? this.f13023f : q().width(), w() ? this.f13024g : q().height());
        if (!w()) {
            layoutParams.gravity = 17;
        }
        FrameLayout frameLayout = this.f208990w;
        if (frameLayout != null) {
            frameLayout.addView(this.f208983s, layoutParams);
        }
        ((WindowManager) ((oh5.n) this.f208991x).getValue()).addView(this.f208990w, layoutParamsA);
        FrameLayout frameLayout2 = this.f208983s;
        if (frameLayout2 == null || (viewTreeObserver = frameLayout2.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnPreDrawListener(new d(this));
    }

    @Override // d82.c, b82.a
    public Rect n() {
        Point point;
        Point point2;
        e82.a aVar = this.f13032r;
        Integer numValueOf = (aVar == null || (point2 = aVar.f219752e) == null) ? null : Integer.valueOf(point2.x);
        if (!(numValueOf == null || numValueOf.intValue() != 0)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : lk.e(a3.f181960a, R.dimen.f37282yp);
        e82.a aVar2 = this.f13032r;
        Integer numValueOf2 = (aVar2 == null || (point = aVar2.f219752e) == null) ? null : Integer.valueOf(point.y);
        if (!(numValueOf2 == null || numValueOf2.intValue() != 0)) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : lk.e(a3.f181960a, R.dimen.f37281yo);
        Point pointO = ((i0) ((e0) n0.c(e0.class))).da().O(this.f13023f, new Point(iIntValue, iIntValue2));
        Integer numValueOf3 = Integer.valueOf(nk.c(this.f208989v) / 2);
        numValueOf3.intValue();
        if (!(true ^ w())) {
            numValueOf3 = null;
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : 0;
        m2.j(this.f13022e, "calculateTargetRect floatBallPos: " + pointO + ", navigateHeight: " + iIntValue3 + ", windowSize: " + iIntValue + ", " + iIntValue2, null);
        int i16 = pointO.x;
        int i17 = pointO.y;
        return new Rect(i16, i17 + iIntValue3, iIntValue + i16, i17 + iIntValue2 + iIntValue3);
    }

    @Override // d82.c, b82.a
    public String r() {
        return "SwitchInWindowDirector";
    }

    @Override // d82.c, b82.a
    public long t() {
        return 240L;
    }

    @Override // d82.c
    public void x() {
        TextureView videoView;
        Bitmap bitmap;
        TXCloudVideoView tXCloudVideoView = this.f208985u;
        if (tXCloudVideoView == null || (videoView = tXCloudVideoView.getVideoView()) == null || (bitmap = videoView.getBitmap()) == null) {
            return;
        }
        ImageView imageViewV = v();
        imageViewV.setImageBitmap(bitmap);
        e82.a aVar = this.f13032r;
        if (aVar != null) {
            View view = aVar.f219751d;
            wi0.a aVar2 = view instanceof wi0.a ? (wi0.a) view : null;
            if (aVar2 != null) {
                View viewFindViewWithTag = aVar2.findViewWithTag("nearby-live-fluent-preview-view-tag");
                if (viewFindViewWithTag != null) {
                    aVar2.removeView(viewFindViewWithTag);
                }
                imageViewV.setTag("nearby-live-fluent-preview-view-tag");
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(s().width(), s().height());
                layoutParams.addRule(13);
                aVar2.addView(imageViewV, layoutParams);
            }
        }
    }

    @Override // d82.c
    public Bitmap y() {
        e82.a aVar = this.f13032r;
        if ((aVar != null ? aVar.f219753f : null) == null) {
            return super.y();
        }
        if (aVar != null) {
            return aVar.f219753f;
        }
        return null;
    }
}
