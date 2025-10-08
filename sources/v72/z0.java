package v72;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;

/* loaded from: classes14.dex */
public final class z0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f380005a;

    /* renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f380006b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderFixedTextView f380007c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f380008d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderFixedTextView f380009e;

    /* renamed from: f, reason: collision with root package name */
    public final FinderFixedTextView f380010f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f380011g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f380012h;

    public z0(RelativeLayout relativeLayout, ConstraintLayout constraintLayout, FinderFixedTextView finderFixedTextView, LinearLayout linearLayout, RelativeLayout relativeLayout2, FinderFixedTextView finderFixedTextView2, FinderFixedTextView finderFixedTextView3, ImageView imageView, ImageView imageView2) {
        this.f380005a = relativeLayout;
        this.f380006b = constraintLayout;
        this.f380007c = finderFixedTextView;
        this.f380008d = linearLayout;
        this.f380009e = finderFixedTextView2;
        this.f380010f = finderFixedTextView3;
        this.f380011g = imageView;
        this.f380012h = imageView2;
    }

    public static z0 a(View view) {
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
                                    return new z0(relativeLayout, constraintLayout, finderFixedTextView, linearLayout, relativeLayout, finderFixedTextView2, finderFixedTextView3, imageView, imageView2);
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
        return this.f380005a;
    }
}
