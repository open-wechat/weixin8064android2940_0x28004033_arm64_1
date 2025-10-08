package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class fe extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ge f104262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f104263e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe(ge geVar, s65.q3 q3Var) {
        super(0);
        this.f104262d = geVar;
        this.f104263e = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f104262d.f101373g;
        oe oeVar = r0Var instanceof oe ? (oe) r0Var : null;
        if (oeVar != null) {
            s65.q3 reason = this.f104263e;
            kotlin.jvm.internal.o.g(reason, "reason");
            oeVar.l().setEnableRefresh(reason.f352593f);
            if (!reason.f352593f) {
                RefreshLoadMoreLayout.StickTopLoadingLayout stickTopLoadingLayout = oeVar.l().getStickTopLoadingLayout();
                if (stickTopLoadingLayout != null) {
                    stickTopLoadingLayout.setVisibility(8);
                }
                oeVar.l().setStickTopLoadingLayout(null);
            }
            RecyclerView recyclerView = oeVar.getRecyclerView();
            recyclerView.post(new ke(recyclerView));
        }
        return oh5.f0.f319900a;
    }
}
