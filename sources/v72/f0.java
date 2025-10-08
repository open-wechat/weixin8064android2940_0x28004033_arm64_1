package v72;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;

/* loaded from: classes14.dex */
public final class f0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RoundCornerConstraintLayout f379698a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f379699b;

    /* renamed from: c, reason: collision with root package name */
    public final n1 f379700c;

    /* renamed from: d, reason: collision with root package name */
    public final r f379701d;

    /* renamed from: e, reason: collision with root package name */
    public final w f379702e;

    /* renamed from: f, reason: collision with root package name */
    public final FrameLayout f379703f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f379704g;

    /* renamed from: h, reason: collision with root package name */
    public final o0 f379705h;

    /* renamed from: i, reason: collision with root package name */
    public final z0 f379706i;

    /* renamed from: j, reason: collision with root package name */
    public final p0 f379707j;

    /* renamed from: k, reason: collision with root package name */
    public final q1 f379708k;

    public f0(RoundCornerConstraintLayout roundCornerConstraintLayout, ImageView imageView, n1 n1Var, r rVar, w wVar, FrameLayout frameLayout, TextView textView, o0 o0Var, z0 z0Var, RoundCornerConstraintLayout roundCornerConstraintLayout2, p0 p0Var, ConstraintLayout constraintLayout, q1 q1Var) {
        this.f379698a = roundCornerConstraintLayout;
        this.f379699b = imageView;
        this.f379700c = n1Var;
        this.f379701d = rVar;
        this.f379702e = wVar;
        this.f379703f = frameLayout;
        this.f379704g = textView;
        this.f379705h = o0Var;
        this.f379706i = z0Var;
        this.f379707j = p0Var;
        this.f379708k = q1Var;
    }

    public static f0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.aum, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.g9c;
        ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.g9c);
        if (imageView != null) {
            i16 = R.id.eop;
            View viewA = q5.b.a(viewInflate, R.id.eop);
            if (viewA != null) {
                n1 n1VarA = n1.a(viewA);
                i16 = R.id.f41245f85;
                View viewA2 = q5.b.a(viewInflate, R.id.f41245f85);
                if (viewA2 != null) {
                    r rVarA = r.a(viewA2);
                    i16 = R.id.f8q;
                    View viewA3 = q5.b.a(viewInflate, R.id.f8q);
                    if (viewA3 != null) {
                        w wVarA = w.a(viewA3);
                        i16 = R.id.f_i;
                        FrameLayout frameLayout = (FrameLayout) q5.b.a(viewInflate, R.id.f_i);
                        if (frameLayout != null) {
                            i16 = R.id.fa_;
                            TextView textView = (TextView) q5.b.a(viewInflate, R.id.fa_);
                            if (textView != null) {
                                i16 = R.id.fak;
                                View viewA4 = q5.b.a(viewInflate, R.id.fak);
                                if (viewA4 != null) {
                                    o0 o0VarA = o0.a(viewA4);
                                    i16 = R.id.fal;
                                    View viewA5 = q5.b.a(viewInflate, R.id.fal);
                                    if (viewA5 != null) {
                                        z0 z0VarA = z0.a(viewA5);
                                        RoundCornerConstraintLayout roundCornerConstraintLayout = (RoundCornerConstraintLayout) viewInflate;
                                        i16 = R.id.qrl;
                                        View viewA6 = q5.b.a(viewInflate, R.id.qrl);
                                        if (viewA6 != null) {
                                            p0 p0VarA = p0.a(viewA6);
                                            i16 = R.id.fm8;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(viewInflate, R.id.fm8);
                                            if (constraintLayout != null) {
                                                i16 = R.id.fqg;
                                                View viewA7 = q5.b.a(viewInflate, R.id.fqg);
                                                if (viewA7 != null) {
                                                    return new f0(roundCornerConstraintLayout, imageView, n1VarA, rVarA, wVarA, frameLayout, textView, o0VarA, z0VarA, roundCornerConstraintLayout, p0VarA, constraintLayout, q1.a(viewA7));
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
        return this.f379698a;
    }
}
