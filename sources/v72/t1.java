package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;

/* loaded from: classes.dex */
public final class t1 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379953a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f379954b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderFixedTextView f379955c;

    /* renamed from: d, reason: collision with root package name */
    public final FinderFixedTextView f379956d;

    /* renamed from: e, reason: collision with root package name */
    public final HorizontalScrollView f379957e;

    /* renamed from: f, reason: collision with root package name */
    public final FinderFixedTextView f379958f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderFixedTextView f379959g;

    public t1(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, FrameLayout frameLayout, ImageView imageView, FinderFixedTextView finderFixedTextView, FinderFixedTextView finderFixedTextView2, HorizontalScrollView horizontalScrollView, FinderFixedTextView finderFixedTextView3, FinderFixedTextView finderFixedTextView4) {
        this.f379953a = relativeLayout;
        this.f379954b = imageView;
        this.f379955c = finderFixedTextView;
        this.f379956d = finderFixedTextView2;
        this.f379957e = horizontalScrollView;
        this.f379958f = finderFixedTextView3;
        this.f379959g = finderFixedTextView4;
    }

    public static t1 a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i16 = R.id.i0_;
        FrameLayout frameLayout = (FrameLayout) q5.b.a(view, R.id.i0_);
        if (frameLayout != null) {
            i16 = R.id.f43868pn5;
            ImageView imageView = (ImageView) q5.b.a(view, R.id.f43868pn5);
            if (imageView != null) {
                i16 = R.id.pn6;
                FinderFixedTextView finderFixedTextView = (FinderFixedTextView) q5.b.a(view, R.id.pn6);
                if (finderFixedTextView != null) {
                    i16 = R.id.pn9;
                    FinderFixedTextView finderFixedTextView2 = (FinderFixedTextView) q5.b.a(view, R.id.pn9);
                    if (finderFixedTextView2 != null) {
                        i16 = R.id.pn_;
                        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) q5.b.a(view, R.id.pn_);
                        if (horizontalScrollView != null) {
                            i16 = R.id.pna;
                            FinderFixedTextView finderFixedTextView3 = (FinderFixedTextView) q5.b.a(view, R.id.pna);
                            if (finderFixedTextView3 != null) {
                                i16 = R.id.pnb;
                                FinderFixedTextView finderFixedTextView4 = (FinderFixedTextView) q5.b.a(view, R.id.pnb);
                                if (finderFixedTextView4 != null) {
                                    return new t1(relativeLayout, relativeLayout, frameLayout, imageView, finderFixedTextView, finderFixedTextView2, horizontalScrollView, finderFixedTextView3, finderFixedTextView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379953a;
    }
}
