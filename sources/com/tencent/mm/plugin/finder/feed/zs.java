package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class zs extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ lt f105465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs(lt ltVar) {
        super(0);
        this.f105465d = ltVar;
    }

    @Override // di5.a
    public Object invoke() {
        lt ltVar = this.f105465d;
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = ltVar.f().c();
        if (refreshLoadMoreLayoutC != null) {
            refreshLoadMoreLayoutC.postDelayed(new ys(ltVar), 200L);
        }
        return oh5.f0.f319900a;
    }
}
