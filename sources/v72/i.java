package v72;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes14.dex */
public final class i implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f379746a;

    /* renamed from: b, reason: collision with root package name */
    public final n1 f379747b;

    /* renamed from: c, reason: collision with root package name */
    public final y f379748c;

    /* renamed from: d, reason: collision with root package name */
    public final FinderFixedTextView f379749d;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f379750e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f379751f;

    /* renamed from: g, reason: collision with root package name */
    public final d0 f379752g;

    /* renamed from: h, reason: collision with root package name */
    public final FinderFixedTextView f379753h;

    /* renamed from: i, reason: collision with root package name */
    public final e1 f379754i;

    /* renamed from: j, reason: collision with root package name */
    public final ImageView f379755j;

    /* renamed from: k, reason: collision with root package name */
    public final RipperAnimateView f379756k;

    public i(ConstraintLayout constraintLayout, n1 n1Var, y yVar, FinderFixedTextView finderFixedTextView, FrameLayout frameLayout, WeImageView weImageView, d0 d0Var, FinderFixedTextView finderFixedTextView2, ConstraintLayout constraintLayout2, e1 e1Var, ImageView imageView, RipperAnimateView ripperAnimateView) {
        this.f379746a = constraintLayout;
        this.f379747b = n1Var;
        this.f379748c = yVar;
        this.f379749d = finderFixedTextView;
        this.f379750e = frameLayout;
        this.f379751f = weImageView;
        this.f379752g = d0Var;
        this.f379753h = finderFixedTextView2;
        this.f379754i = e1Var;
        this.f379755j = imageView;
        this.f379756k = ripperAnimateView;
    }

    public static i a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.d6g, viewGroup, false);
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
                y yVarA = y.a(viewA2);
                i16 = R.id.fa_;
                FinderFixedTextView finderFixedTextView = (FinderFixedTextView) q5.b.a(viewInflate, R.id.fa_);
                if (finderFixedTextView != null) {
                    i16 = R.id.fag;
                    FrameLayout frameLayout = (FrameLayout) q5.b.a(viewInflate, R.id.fag);
                    if (frameLayout != null) {
                        i16 = R.id.fah;
                        WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.fah);
                        if (weImageView != null) {
                            i16 = R.id.fak;
                            View viewA3 = q5.b.a(viewInflate, R.id.fak);
                            if (viewA3 != null) {
                                d0 d0VarA = d0.a(viewA3);
                                i16 = R.id.qrk;
                                FinderFixedTextView finderFixedTextView2 = (FinderFixedTextView) q5.b.a(viewInflate, R.id.qrk);
                                if (finderFixedTextView2 != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                    i16 = R.id.qrl;
                                    View viewA4 = q5.b.a(viewInflate, R.id.qrl);
                                    if (viewA4 != null) {
                                        e1 e1VarA = e1.a(viewA4);
                                        i16 = R.id.qrn;
                                        ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.qrn);
                                        if (imageView != null) {
                                            i16 = R.id.qxy;
                                            RipperAnimateView ripperAnimateView = (RipperAnimateView) q5.b.a(viewInflate, R.id.qxy);
                                            if (ripperAnimateView != null) {
                                                return new i(constraintLayout, n1VarA, yVarA, finderFixedTextView, frameLayout, weImageView, d0VarA, finderFixedTextView2, constraintLayout, e1VarA, imageView, ripperAnimateView);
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
        return this.f379746a;
    }
}
