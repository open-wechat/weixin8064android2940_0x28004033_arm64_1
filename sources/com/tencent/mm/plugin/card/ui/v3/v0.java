package com.tencent.mm.plugin.card.ui.v3;

import android.content.res.Resources;
import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.widget.MemberCardTopCropImageView;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f90006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemberCardTopCropImageView f90007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f90008f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(VipCardListUI vipCardListUI, MemberCardTopCropImageView memberCardTopCropImageView, t0 t0Var) {
        super(0);
        this.f90006d = vipCardListUI;
        this.f90007e = memberCardTopCropImageView;
        this.f90008f = t0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException, NoSuchAlgorithmException {
        VipCardListUI vipCardListUI = this.f90006d;
        String str = vipCardListUI.f89889m;
        int dimensionPixelSize = vipCardListUI.getResources().getDimensionPixelSize(R.dimen.f36526d7);
        MemberCardTopCropImageView memberCardTopCropImageView = this.f90007e;
        memberCardTopCropImageView.f90093e = dimensionPixelSize;
        memberCardTopCropImageView.f90092d = vipCardListUI.P;
        memberCardTopCropImageView.setRadius(vipCardListUI.getResources().getDimensionPixelSize(R.dimen.f36550dv));
        memberCardTopCropImageView.getLayoutParams().height = vipCardListUI.P;
        t0 t0Var = this.f90008f;
        String str2 = t0Var.a().f395856i;
        if (str2 == null || str2.length() == 0) {
            String str3 = t0Var.a().f395855h;
            if (!(str3 == null || str3.length() == 0)) {
                memberCardTopCropImageView.setImageDrawable(sm1.e.a(Color.parseColor(t0Var.a().f395855h)));
            }
        } else {
            sm1.e.b(memberCardTopCropImageView, t0Var.a().f395856i, vipCardListUI.Q, vipCardListUI.P);
        }
        return oh5.f0.f319900a;
    }
}
