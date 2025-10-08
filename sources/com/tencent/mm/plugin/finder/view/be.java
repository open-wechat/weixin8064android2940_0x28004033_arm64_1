package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vc2;
import wq4.wc2;

/* loaded from: classes2.dex */
public final class be extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f123875d;

    /* renamed from: e */
    public final /* synthetic */ FinderNPSFrameLayout f123876e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f123877f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.j8 f123878g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(FinderNPSFrameLayout finderNPSFrameLayout, c75.s0 s0Var, com.tencent.mm.plugin.finder.feed.j8 j8Var, Continuation continuation) {
        super(2, continuation);
        this.f123876e = finderNPSFrameLayout;
        this.f123877f = s0Var;
        this.f123878g = j8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new be(this.f123876e, this.f123877f, this.f123878g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((be) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f123875d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FinderNPSFrameLayout finderNPSFrameLayout = this.f123876e;
            vc2 vc2Var = finderNPSFrameLayout.f123520m;
            wc2 wc2Var = (vc2Var == null || (list = vc2Var.getList(1)) == null) ? null : (wc2) list.getFirst();
            if (wc2Var != null) {
                finderNPSFrameLayout.f123516f = this.f123877f;
                finderNPSFrameLayout.f123515e = new WeakReference(this.f123878g);
                if (finderNPSFrameLayout.getContext() instanceof Activity) {
                    Context context = finderNPSFrameLayout.getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                    finderNPSFrameLayout.f123517g = (MMActivity) context;
                }
                this.f123875d = 1;
                if (FinderNPSFrameLayout.a(finderNPSFrameLayout, wc2Var, false, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
