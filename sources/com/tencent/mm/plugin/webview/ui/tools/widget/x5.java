package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import vj.y9;

/* loaded from: classes7.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f177432d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(y5 y5Var) {
        super(0);
        this.f177432d = y5Var;
    }

    @Override // di5.a
    public Object invoke() {
        y5 y5Var = this.f177432d;
        MPSmileyFooter mPSmileyFooter = (MPSmileyFooter) y5Var.findViewById(R.id.jsc);
        mPSmileyFooter.setExtraAddHeight(y5Var.getNavHeightByDisplay());
        mPSmileyFooter.setFobbidenWhenLandscape(true);
        Context context = mPSmileyFooter.f176876f;
        WeImageView weImageView = (WeImageView) ((ViewGroup) ad.b(context).inflate(R.layout.c2l, mPSmileyFooter)).findViewById(R.id.f39572p9);
        mPSmileyFooter.f176879i = weImageView;
        weImageView.setOnClickListener(new r4(mPSmileyFooter));
        SmileyPanel smileyPanelC = y9.c(context, y5Var.f177446v);
        mPSmileyFooter.f176877g = smileyPanelC;
        smileyPanelC.setEntranceScene(2);
        mPSmileyFooter.f176877g.setSearchSource(6);
        mPSmileyFooter.f176877g.setVisibility(8);
        mPSmileyFooter.f176880m = (LinearLayout) mPSmileyFooter.findViewById(R.id.f43190n12);
        mPSmileyFooter.f176880m.setOnClickListener(null);
        int iG = com.tencent.mm.sdk.platformtools.d2.g(mPSmileyFooter.getContext());
        mPSmileyFooter.f176882o = iG;
        mPSmileyFooter.f176880m.addView(mPSmileyFooter.f176877g, -1, iG);
        mPSmileyFooter.f176877g.c();
        mPSmileyFooter.f176877g.i();
        mPSmileyFooter.e();
        mPSmileyFooter.f176877g.setOnTextOperationListener(new s4(mPSmileyFooter));
        return mPSmileyFooter;
    }
}
