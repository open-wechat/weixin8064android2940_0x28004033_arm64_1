package v72;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.tencent.mm.plugin.finder.live.mic.view.PotholingImageView;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;

/* loaded from: classes3.dex */
public final class c0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RoundCornerConstraintLayout f379658a;

    /* renamed from: b, reason: collision with root package name */
    public final g1 f379659b;

    /* renamed from: c, reason: collision with root package name */
    public final Guideline f379660c;

    /* renamed from: d, reason: collision with root package name */
    public final PotholingImageView f379661d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f379662e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f379663f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f379664g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f379665h;

    public c0(RoundCornerConstraintLayout roundCornerConstraintLayout, g1 g1Var, RoundCornerConstraintLayout roundCornerConstraintLayout2, Guideline guideline, PotholingImageView potholingImageView, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView) {
        this.f379658a = roundCornerConstraintLayout;
        this.f379659b = g1Var;
        this.f379660c = guideline;
        this.f379661d = potholingImageView;
        this.f379662e = imageView;
        this.f379663f = imageView2;
        this.f379664g = imageView3;
        this.f379665h = textView;
    }

    @Override // q5.a
    public View h() {
        return this.f379658a;
    }
}
