package gu2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMDotView;
import com.tencent.mm.ui.base.MMFlipper;

/* loaded from: classes9.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f256107a;

    /* renamed from: b, reason: collision with root package name */
    public final MMDotView f256108b;

    /* renamed from: c, reason: collision with root package name */
    public final MMFlipper f256109c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f256110d;

    public a(LinearLayout linearLayout, LinearLayout linearLayout2, MMDotView mMDotView, MMFlipper mMFlipper, ImageView imageView) {
        this.f256107a = linearLayout;
        this.f256108b = mMDotView;
        this.f256109c = mMFlipper;
        this.f256110d = imageView;
    }

    public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.f44492s0, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.bh7;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.bh7);
        if (linearLayout != null) {
            i16 = R.id.bh8;
            MMDotView mMDotView = (MMDotView) q5.b.a(viewInflate, R.id.bh8);
            if (mMDotView != null) {
                i16 = R.id.bh9;
                MMFlipper mMFlipper = (MMFlipper) q5.b.a(viewInflate, R.id.bh9);
                if (mMFlipper != null) {
                    i16 = R.id.p1b;
                    ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.p1b);
                    if (imageView != null) {
                        return new a((LinearLayout) viewInflate, linearLayout, mMDotView, mMFlipper, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f256107a;
    }
}
