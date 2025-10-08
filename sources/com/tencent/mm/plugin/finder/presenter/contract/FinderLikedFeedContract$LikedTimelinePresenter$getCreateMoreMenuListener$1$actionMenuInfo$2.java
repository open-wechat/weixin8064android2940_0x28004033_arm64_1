package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.h4;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import di5.l;
import j42.a1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import tw4.g4;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/assist/h4;", "actionMenuInfo", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/finder/assist/h4;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderLikedFeedContract$LikedTimelinePresenter$getCreateMoreMenuListener$1$actionMenuInfo$2 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f115751d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f115752e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f115753f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLikedFeedContract$LikedTimelinePresenter$getCreateMoreMenuListener$1$actionMenuInfo$2(g4 g4Var, i1 i1Var, MMActivity mMActivity) {
        super(1);
        this.f115751d = g4Var;
        this.f115752e = i1Var;
        this.f115753f = mMActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h4 actionMenuInfo = (h4) obj;
        o.g(actionMenuInfo, "actionMenuInfo");
        if (!actionMenuInfo.f96725l && this.f115751d.findItem(208) == null) {
            this.f115751d.j(208, actionMenuInfo.f96721h, R.raw.bottomsheet_icon_wework, 0, actionMenuInfo.f96717d);
            a1.y(this.f115752e, this.f115753f);
        }
        return f0.f319900a;
    }
}
