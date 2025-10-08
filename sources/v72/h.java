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
public final class h implements q5.a {

    /* renamed from: a */
    public final ConstraintLayout f379725a;

    /* renamed from: b */
    public final n1 f379726b;

    /* renamed from: c */
    public final FinderFixedTextView f379727c;

    /* renamed from: d */
    public final FrameLayout f379728d;

    /* renamed from: e */
    public final d0 f379729e;

    /* renamed from: f */
    public final FinderFixedTextView f379730f;

    /* renamed from: g */
    public final e1 f379731g;

    /* renamed from: h */
    public final ImageView f379732h;

    /* renamed from: i */
    public final RipperAnimateView f379733i;

    public h(ConstraintLayout constraintLayout, n1 n1Var, FinderFixedTextView finderFixedTextView, FrameLayout frameLayout, WeImageView weImageView, d0 d0Var, FinderFixedTextView finderFixedTextView2, ConstraintLayout constraintLayout2, e1 e1Var, ImageView imageView, RipperAnimateView ripperAnimateView) {
        this.f379725a = constraintLayout;
        this.f379726b = n1Var;
        this.f379727c = finderFixedTextView;
        this.f379728d = frameLayout;
        this.f379729e = d0Var;
        this.f379730f = finderFixedTextView2;
        this.f379731g = e1Var;
        this.f379732h = imageView;
        this.f379733i = ripperAnimateView;
    }

    public static h a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.d57, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.eop;
        View viewA = q5.b.a(viewInflate, R.id.eop);
        if (viewA != null) {
            n1 n1VarA = n1.a(viewA);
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
                        View viewA2 = q5.b.a(viewInflate, R.id.fak);
                        if (viewA2 != null) {
                            d0 d0VarA = d0.a(viewA2);
                            i16 = R.id.qrk;
                            FinderFixedTextView finderFixedTextView2 = (FinderFixedTextView) q5.b.a(viewInflate, R.id.qrk);
                            if (finderFixedTextView2 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                i16 = R.id.qrl;
                                View viewA3 = q5.b.a(viewInflate, R.id.qrl);
                                if (viewA3 != null) {
                                    e1 e1VarA = e1.a(viewA3);
                                    i16 = R.id.qrn;
                                    ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.qrn);
                                    if (imageView != null) {
                                        i16 = R.id.qxy;
                                        RipperAnimateView ripperAnimateView = (RipperAnimateView) q5.b.a(viewInflate, R.id.qxy);
                                        if (ripperAnimateView != null) {
                                            return new h(constraintLayout, n1VarA, finderFixedTextView, frameLayout, weImageView, d0VarA, finderFixedTextView2, constraintLayout, e1VarA, imageView, ripperAnimateView);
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
        return this.f379725a;
    }
}
