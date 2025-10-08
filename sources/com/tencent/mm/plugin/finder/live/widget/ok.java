package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ok extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f112723d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveInfiniteLoopView f112724e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView, Continuation continuation) {
        super(2, continuation);
        this.f112724e = finderLiveInfiniteLoopView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ok(this.f112724e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ok) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112723d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopView = this.f112724e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = FinderLiveInfiniteLoopView.f111138r;
            if (!finderLiveInfiniteLoopView.e()) {
                return f0Var;
            }
            long j16 = finderLiveInfiniteLoopView.f111145m;
            this.f112723d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        FinderLiveViewPager finderLiveViewPager = finderLiveInfiniteLoopView.f111141f;
        if (finderLiveViewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        int currentItem = finderLiveViewPager.getCurrentItem() + 1;
        f0Var2.f292775d = currentItem;
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f292771d = true;
        if (currentItem >= finderLiveInfiniteLoopView.f111147o.size()) {
            c0Var.f292771d = false;
            f0Var2.f292775d = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveInfiniteLoopView.f111139d, "[startAutoScroll] targetPos = " + f0Var2.f292775d + ", needSmooth = " + c0Var.f292771d, null);
        if (f0Var2.f292775d == finderLiveInfiniteLoopView.f111147o.size() - 1) {
            FinderLiveInfiniteLoopView.b(finderLiveInfiniteLoopView);
            finderLiveInfiniteLoopView.f111143h.post(new mk(finderLiveInfiniteLoopView, f0Var2, c0Var));
        } else {
            int i18 = f0Var2.f292775d;
            if (i18 == 0) {
                FinderLiveInfiniteLoopView.a(finderLiveInfiniteLoopView);
                finderLiveInfiniteLoopView.f111144i.post(new nk(finderLiveInfiniteLoopView, f0Var2, c0Var));
            } else {
                FinderLiveViewPager finderLiveViewPager2 = finderLiveInfiniteLoopView.f111141f;
                if (finderLiveViewPager2 == null) {
                    kotlin.jvm.internal.o.o("viewPager");
                    throw null;
                }
                finderLiveViewPager2.setCurrentItem(i18, c0Var.f292771d);
            }
        }
        return f0Var;
    }
}
