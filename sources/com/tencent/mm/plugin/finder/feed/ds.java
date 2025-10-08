package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class ds extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f100736d;

    /* renamed from: e */
    public final /* synthetic */ js f100737e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds(boolean z16, js jsVar) {
        super(0);
        this.f100736d = z16;
        this.f100737e = jsVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f100736d;
        js jsVar = this.f100737e;
        if (z16) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ta(jsVar.f101258d, 6);
            jsVar.f().requestRefresh();
        } else {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ta(jsVar.f101258d, 7);
            RefreshLoadMoreLayout refreshLoadMoreLayoutC = jsVar.i().c();
            if (refreshLoadMoreLayoutC != null) {
                refreshLoadMoreLayoutC.postDelayed(new cs(jsVar), 200L);
            }
        }
        return oh5.f0.f319900a;
    }
}
