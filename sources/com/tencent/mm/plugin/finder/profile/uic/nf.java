package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class nf extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ rf f117174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf(rf rfVar) {
        super(1);
        this.f117174d = rfVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        List incrementList = it.getIncrementList();
        int size = incrementList != null ? incrementList.size() : 0;
        rf rfVar = this.f117174d;
        if (size > 0) {
            d6.handleLoadState$default(rfVar, FinderProfileFeedLoader.State.LOADED, null, 2, null);
        } else {
            d6.handleLoadState$default(rfVar, FinderProfileFeedLoader.State.EMPTY, null, 2, null);
        }
        Activity context = rfVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
        if (n2Var != null) {
            int errCode = it.getErrCode();
            Object cgiProfile = it.getCgiProfile();
            n2Var.D3(5244, errCode, cgiProfile instanceof qp2.g ? (qp2.g) cgiProfile : null);
        }
        Activity context2 = rfVar.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderProfileTabUIC finderProfileTabUIC = (FinderProfileTabUIC) zVar.a((AppCompatActivity) context2).e(FinderProfileTabUIC.class);
        if (finderProfileTabUIC != null) {
            com.tencent.mm.plugin.finder.feed.model.b7 b7Var = it instanceof com.tencent.mm.plugin.finder.feed.model.b7 ? (com.tencent.mm.plugin.finder.feed.model.b7) it : null;
            int i16 = b7Var != null ? b7Var.f101859a : 0;
            if (((Boolean) ((oh5.n) finderProfileTabUIC.f116542w).getValue()).booleanValue()) {
                if (i16 != 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkShopOpGuide shopOpGuideFlag:" + i16 + '!', null);
                } else {
                    com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_PROFILE_SHOP_GUIDE_BOOLEAN_SYNC;
                    Object objM = r2VarD.m(y2Var, Boolean.FALSE);
                    kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) objM).booleanValue()) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkShopOpGuide haveShowGuide!", null);
                    } else {
                        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(finderProfileTabUIC.getContext(), 1, 2);
                        o3Var.m(finderProfileTabUIC.getContext().getResources().getString(R.string.e7y), finderProfileTabUIC.getContext().getResources().getString(R.string.e80));
                        o3Var.u(finderProfileTabUIC.getContext().getResources().getColor(R.color.a6));
                        o3Var.o(5);
                        th thVar = new th(o3Var);
                        uh uhVar = new uh(finderProfileTabUIC, o3Var);
                        o3Var.D = thVar;
                        o3Var.E = uhVar;
                        o3Var.t(s65.x.a(finderProfileTabUIC.getContext(), 314.0f));
                        o3Var.s(com.tencent.mm.ui.ad.b(finderProfileTabUIC.getContext()).inflate(R.layout.b7b, (ViewGroup) null));
                        TextView textView = new TextView(finderProfileTabUIC.getContext());
                        textView.setText(textView.getContext().getResources().getString(R.string.e7z));
                        textView.setTextSize(1, 15.0f);
                        textView.setTextColor(textView.getContext().getResources().getColor(R.color.f5));
                        o3Var.j(textView);
                        o3Var.A();
                        rg0.j1.u().d().x(y2Var, Boolean.TRUE);
                        finderProfileTabUIC.f116545z = true;
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
