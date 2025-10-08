package p93;

import android.widget.FrameLayout;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FrameLayout f325858d;

    /* renamed from: e */
    public final /* synthetic */ MMImageView f325859e;

    /* renamed from: f */
    public final /* synthetic */ WeImageView f325860f;

    /* renamed from: g */
    public final /* synthetic */ String f325861g;

    /* renamed from: h */
    public final /* synthetic */ o f325862h;

    public l(FrameLayout frameLayout, MMImageView mMImageView, WeImageView weImageView, String str, o oVar) {
        this.f325858d = frameLayout;
        this.f325859e = mMImageView;
        this.f325860f = weImageView;
        this.f325861g = str;
        this.f325862h = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int measuredWidth = (int) (this.f325858d.getMeasuredWidth() * 0.75d);
        MMImageView mMImageView = this.f325859e;
        mMImageView.setVisibility(0);
        this.f325860f.setVisibility(8);
        mMImageView.setLayoutParams(new FrameLayout.LayoutParams(measuredWidth, measuredWidth, 17));
        vu0.a.b().g(this.f325861g, mMImageView);
        this.f325862h.getClass();
        if (mMImageView != null) {
            mMImageView.setOutlineProvider(new n(true, true, 4.0f));
        }
        if (mMImageView != null) {
            mMImageView.setClipToOutline(true);
        }
        mMImageView.invalidate();
    }
}
