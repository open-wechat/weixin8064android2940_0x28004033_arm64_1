package com.tencent.mm.plugin.card.ui.v3;

import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.widget.MemberCardTopCropImageView;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f89916e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MemberCardTopCropImageView f89917f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f89918g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(CardHomePageV3UI cardHomePageV3UI, c75.s0 s0Var, MemberCardTopCropImageView memberCardTopCropImageView, a aVar) {
        super(0);
        this.f89915d = cardHomePageV3UI;
        this.f89916e = s0Var;
        this.f89917f = memberCardTopCropImageView;
        this.f89918g = aVar;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        CardHomePageV3UI cardHomePageV3UI = this.f89915d;
        String str = cardHomePageV3UI.f89855e;
        this.f89916e.s(R.id.bvp, 0);
        MemberCardTopCropImageView memberCardTopCropImageView = this.f89917f;
        memberCardTopCropImageView.setVisibility(0);
        memberCardTopCropImageView.f90093e = cardHomePageV3UI.getResources().getDimensionPixelSize(R.dimen.f36526d7);
        memberCardTopCropImageView.f90092d = cardHomePageV3UI.f89871x;
        memberCardTopCropImageView.setRadius(cardHomePageV3UI.getResources().getDimensionPixelSize(R.dimen.f36550dv));
        memberCardTopCropImageView.getLayoutParams().height = cardHomePageV3UI.f89871x;
        a aVar = this.f89918g;
        String str2 = aVar.a().f400197h;
        if (str2 == null || str2.length() == 0) {
            String str3 = aVar.a().f400198i;
            if (!(str3 == null || str3.length() == 0)) {
                memberCardTopCropImageView.setImageDrawable(sm1.e.a(Color.parseColor(aVar.a().f400198i)));
            }
        } else {
            sm1.e.b(memberCardTopCropImageView, aVar.a().f400197h, cardHomePageV3UI.f89872y, cardHomePageV3UI.f89871x);
        }
        return oh5.f0.f319900a;
    }
}
