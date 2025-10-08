package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes3.dex */
public final class o2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderObject f112661d;

    /* renamed from: e */
    public final /* synthetic */ EasySimpleLivingCardView f112662e;

    /* renamed from: f */
    public final /* synthetic */ z2 f112663f;

    public o2(FinderObject finderObject, EasySimpleLivingCardView easySimpleLivingCardView, z2 z2Var) {
        this.f112661d = finderObject;
        this.f112662e = easySimpleLivingCardView;
        this.f112663f = z2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EasySimpleLivingCardView easySimpleLivingCardView = this.f112662e;
        FinderObject finderObject = this.f112661d;
        if (finderObject == null || !easySimpleLivingCardView.isShown()) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveAfterNextLiveInfoWidget", "paly live when feed = " + finderObject + ", view isShown = " + easySimpleLivingCardView.isShown(), null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAfterNextLiveInfoWidget", "play Live", null);
        z2 z2Var = this.f112663f;
        y00.i0 i0VarDa = z2Var.f113755g;
        if (i0VarDa == null) {
            y00.l0 l0Var = (y00.l0) bv4.n0.c(y00.l0.class);
            Context context = z2Var.f113749a.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            i0VarDa = ((v00.q) l0Var).da((AppCompatActivity) context);
            ((fg2.i0) i0VarDa).e(null);
        }
        z2Var.f113755g = i0VarDa;
        y00.i0 i0Var = z2Var.f113755g;
        if (i0Var != null) {
            ((fg2.i0) i0Var).f(y00.a.f428569d, 10);
        }
        y00.i0 i0Var2 = z2Var.f113755g;
        if (i0Var2 != null) {
            FinderObject finderObject2 = this.f112661d;
            y00.i0.b(i0Var2, finderObject2, this.f112662e, new m2(z2Var, finderObject2), new n2(z2Var, finderObject2), null, false, 48, null);
        }
    }
}
