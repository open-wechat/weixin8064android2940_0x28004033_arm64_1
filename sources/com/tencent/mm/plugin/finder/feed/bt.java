package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class bt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f100553d;

    /* renamed from: e */
    public final /* synthetic */ lt f100554e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt(boolean z16, lt ltVar) {
        super(0);
        this.f100553d = z16;
        this.f100554e = ltVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f100553d;
        lt ltVar = this.f100554e;
        if (z16) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ta(ltVar.f101451d, 6);
            ltVar.f101456i.requestRefresh();
        } else {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ta(ltVar.f101451d, 7);
            RefreshLoadMoreLayout refreshLoadMoreLayoutC = ltVar.f().c();
            if (refreshLoadMoreLayoutC != null) {
                refreshLoadMoreLayoutC.postDelayed(new at(ltVar), 200L);
            }
        }
        return oh5.f0.f319900a;
    }
}
