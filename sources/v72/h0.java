package v72;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes14.dex */
public final class h0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379734a;

    /* renamed from: b, reason: collision with root package name */
    public final n1 f379735b;

    /* renamed from: c, reason: collision with root package name */
    public final w f379736c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f379737d;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f379738e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f379739f;

    /* renamed from: g, reason: collision with root package name */
    public final o0 f379740g;

    /* renamed from: h, reason: collision with root package name */
    public final z0 f379741h;

    /* renamed from: i, reason: collision with root package name */
    public final p0 f379742i;

    /* renamed from: j, reason: collision with root package name */
    public final FinderFixedTextView f379743j;

    /* renamed from: k, reason: collision with root package name */
    public final TextView f379744k;

    public h0(RelativeLayout relativeLayout, ConstraintLayout constraintLayout, n1 n1Var, w wVar, TextView textView, FrameLayout frameLayout, WeImageView weImageView, o0 o0Var, z0 z0Var, p0 p0Var, FinderFixedTextView finderFixedTextView, RelativeLayout relativeLayout2, TextView textView2) {
        this.f379734a = relativeLayout;
        this.f379735b = n1Var;
        this.f379736c = wVar;
        this.f379737d = textView;
        this.f379738e = frameLayout;
        this.f379739f = weImageView;
        this.f379740g = o0Var;
        this.f379741h = z0Var;
        this.f379742i = p0Var;
        this.f379743j = finderFixedTextView;
        this.f379744k = textView2;
    }

    public static h0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.auq, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.che;
        ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(viewInflate, R.id.che);
        if (constraintLayout != null) {
            i16 = R.id.eop;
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
                                        i16 = R.id.qrl;
                                        View viewA5 = q5.b.a(viewInflate, R.id.qrl);
                                        if (viewA5 != null) {
                                            p0 p0VarA = p0.a(viewA5);
                                            i16 = R.id.f41363fo0;
                                            FinderFixedTextView finderFixedTextView = (FinderFixedTextView) q5.b.a(viewInflate, R.id.f41363fo0);
                                            if (finderFixedTextView != null) {
                                                RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                                                i16 = R.id.f41365fo2;
                                                TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.f41365fo2);
                                                if (textView2 != null) {
                                                    return new h0(relativeLayout, constraintLayout, n1VarA, wVarA, textView, frameLayout, weImageView, o0VarA, z0VarA, p0VarA, finderFixedTextView, relativeLayout, textView2);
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
        return this.f379734a;
    }
}
