package v72;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;

/* loaded from: classes14.dex */
public final class v0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379968a;

    /* renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f379969b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderFixedTextView f379970c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f379971d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderFixedTextView f379972e;

    /* renamed from: f, reason: collision with root package name */
    public final FinderFixedTextView f379973f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f379974g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f379975h;

    public v0(RelativeLayout relativeLayout, ConstraintLayout constraintLayout, FinderFixedTextView finderFixedTextView, LinearLayout linearLayout, RelativeLayout relativeLayout2, FinderFixedTextView finderFixedTextView2, FinderFixedTextView finderFixedTextView3, ImageView imageView, ImageView imageView2) {
        this.f379968a = relativeLayout;
        this.f379969b = constraintLayout;
        this.f379970c = finderFixedTextView;
        this.f379971d = linearLayout;
        this.f379972e = finderFixedTextView2;
        this.f379973f = finderFixedTextView3;
        this.f379974g = imageView;
        this.f379975h = imageView2;
    }

    public static v0 a(View view) {
        int i16 = R.id.fa7;
        ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(view, R.id.fa7);
        if (constraintLayout != null) {
            i16 = R.id.fa8;
            FinderFixedTextView finderFixedTextView = (FinderFixedTextView) q5.b.a(view, R.id.fa8);
            if (finderFixedTextView != null) {
                i16 = R.id.fa9;
                LinearLayout linearLayout = (LinearLayout) q5.b.a(view, R.id.fa9);
                if (linearLayout != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) view;
                    i16 = R.id.fap;
                    FinderFixedTextView finderFixedTextView2 = (FinderFixedTextView) q5.b.a(view, R.id.fap);
                    if (finderFixedTextView2 != null) {
                        i16 = R.id.qrm;
                        FinderFixedTextView finderFixedTextView3 = (FinderFixedTextView) q5.b.a(view, R.id.qrm);
                        if (finderFixedTextView3 != null) {
                            i16 = R.id.qag;
                            ImageView imageView = (ImageView) q5.b.a(view, R.id.qag);
                            if (imageView != null) {
                                i16 = R.id.qam;
                                ImageView imageView2 = (ImageView) q5.b.a(view, R.id.qam);
                                if (imageView2 != null) {
                                    return new v0(relativeLayout, constraintLayout, finderFixedTextView, linearLayout, relativeLayout, finderFixedTextView2, finderFixedTextView3, imageView, imageView2);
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
        return this.f379968a;
    }
}
