package v72;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes14.dex */
public final class o implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f379895a;

    /* renamed from: b, reason: collision with root package name */
    public final n1 f379896b;

    /* renamed from: c, reason: collision with root package name */
    public final w f379897c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f379898d;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f379899e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f379900f;

    /* renamed from: g, reason: collision with root package name */
    public final o0 f379901g;

    /* renamed from: h, reason: collision with root package name */
    public final z0 f379902h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f379903i;

    /* renamed from: j, reason: collision with root package name */
    public final ImageView f379904j;

    /* renamed from: k, reason: collision with root package name */
    public final FinderFixedTextView f379905k;

    /* renamed from: l, reason: collision with root package name */
    public final MMPAGView f379906l;

    /* renamed from: m, reason: collision with root package name */
    public final p0 f379907m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f379908n;

    public o(ConstraintLayout constraintLayout, n1 n1Var, w wVar, TextView textView, FrameLayout frameLayout, WeImageView weImageView, o0 o0Var, z0 z0Var, ImageView imageView, ImageView imageView2, FinderFixedTextView finderFixedTextView, ConstraintLayout constraintLayout2, MMPAGView mMPAGView, p0 p0Var, TextView textView2) {
        this.f379895a = constraintLayout;
        this.f379896b = n1Var;
        this.f379897c = wVar;
        this.f379898d = textView;
        this.f379899e = frameLayout;
        this.f379900f = weImageView;
        this.f379901g = o0Var;
        this.f379902h = z0Var;
        this.f379903i = imageView;
        this.f379904j = imageView2;
        this.f379905k = finderFixedTextView;
        this.f379906l = mMPAGView;
        this.f379907m = p0Var;
        this.f379908n = textView2;
    }

    public static o a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.asi, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.eop;
        View viewA = q5.b.a(viewInflate, R.id.eop);
        if (viewA != null) {
            n1 n1VarA = n1.a(viewA);
            i16 = R.id.f8q;
            View viewA2 = q5.b.a(viewInflate, R.id.f8q);
            if (viewA2 != null) {
                w wVarA = w.a(viewA2);
                i16 = R.id.fa_;
                TextView textView = (TextView) q5.b.a(viewInflate, R.id.fa_);
                if (textView != null) {
                    i16 = R.id.fag;
                    FrameLayout frameLayout = (FrameLayout) q5.b.a(viewInflate, R.id.fag);
                    if (frameLayout != null) {
                        i16 = R.id.fah;
                        WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.fah);
                        if (weImageView != null) {
                            i16 = R.id.fak;
                            View viewA3 = q5.b.a(viewInflate, R.id.fak);
                            if (viewA3 != null) {
                                o0 o0VarA = o0.a(viewA3);
                                i16 = R.id.fal;
                                View viewA4 = q5.b.a(viewInflate, R.id.fal);
                                if (viewA4 != null) {
                                    z0 z0VarA = z0.a(viewA4);
                                    i16 = R.id.faq;
                                    ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.faq);
                                    if (imageView != null) {
                                        i16 = R.id.far;
                                        ImageView imageView2 = (ImageView) q5.b.a(viewInflate, R.id.far);
                                        if (imageView2 != null) {
                                            i16 = R.id.fay;
                                            FinderFixedTextView finderFixedTextView = (FinderFixedTextView) q5.b.a(viewInflate, R.id.fay);
                                            if (finderFixedTextView != null) {
                                                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                                i16 = R.id.f41264fb0;
                                                MMPAGView mMPAGView = (MMPAGView) q5.b.a(viewInflate, R.id.f41264fb0);
                                                if (mMPAGView != null) {
                                                    i16 = R.id.qrl;
                                                    View viewA5 = q5.b.a(viewInflate, R.id.qrl);
                                                    if (viewA5 != null) {
                                                        p0 p0VarA = p0.a(viewA5);
                                                        i16 = R.id.f41265fb1;
                                                        TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.f41265fb1);
                                                        if (textView2 != null) {
                                                            return new o(constraintLayout, n1VarA, wVarA, textView, frameLayout, weImageView, o0VarA, z0VarA, imageView, imageView2, finderFixedTextView, constraintLayout, mMPAGView, p0VarA, textView2);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379895a;
    }
}
