package com.tencent.mm.plugin.card.ui.v3;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.widget.MemberCardTopCropImageView;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;
import wq4.br;

/* loaded from: classes4.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponCardListUI f89904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemberCardTopCropImageView f89905e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ br f89906f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(CouponCardListUI couponCardListUI, MemberCardTopCropImageView memberCardTopCropImageView, br brVar) {
        super(0);
        this.f89904d = couponCardListUI;
        this.f89905e = memberCardTopCropImageView;
        this.f89906f = brVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException, NoSuchAlgorithmException {
        CouponCardListUI couponCardListUI = this.f89904d;
        m2.j(couponCardListUI.f89874m, "view height: " + couponCardListUI.I + ", view width: " + couponCardListUI.f89873J, null);
        int dimensionPixelSize = couponCardListUI.getResources().getDimensionPixelSize(R.dimen.f36526d7);
        MemberCardTopCropImageView memberCardTopCropImageView = this.f89905e;
        memberCardTopCropImageView.f90093e = dimensionPixelSize;
        memberCardTopCropImageView.f90092d = couponCardListUI.I;
        memberCardTopCropImageView.setRadius(couponCardListUI.getResources().getDimensionPixelSize(R.dimen.f36462bl));
        ViewGroup.LayoutParams layoutParams = memberCardTopCropImageView.getLayoutParams();
        int i16 = couponCardListUI.I;
        layoutParams.height = i16;
        String str = this.f89906f.f395856i;
        if (str == null) {
            return null;
        }
        um1.b0.c(this.f89905e, str, 0.0f, false, 0, couponCardListUI.f89873J, i16, 28, null);
        return oh5.f0.f319900a;
    }
}
