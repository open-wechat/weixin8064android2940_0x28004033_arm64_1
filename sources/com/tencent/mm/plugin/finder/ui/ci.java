package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class ci extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121321d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(1);
        this.f121321d = finderShareFeedRelUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List incrementList;
        sf2.j5 j5Var;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121321d;
        String stringExtra = finderShareFeedRelUI.getContext().getIntent().getStringExtra("FLOAT_BALL_KEY");
        if (!(stringExtra == null || stringExtra.length() == 0) && (incrementList = it.getIncrementList()) != null && (j5Var = (sf2.j5) ph5.n0.X(incrementList)) != null) {
            String str = finderShareFeedRelUI.D1;
            if (!(str == null || str.length() == 0) && (j5Var instanceof BaseFinderFeed)) {
                ah0.v.V(new bi(finderShareFeedRelUI, j5Var));
                zk zkVar = finderShareFeedRelUI.A;
                if (zkVar == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                zkVar.r0((BaseFinderFeed) j5Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
