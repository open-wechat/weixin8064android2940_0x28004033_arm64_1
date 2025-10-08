package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a21;
import wq4.gy3;
import wq4.h81;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class oc0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f107715d;

    /* renamed from: e */
    public final /* synthetic */ uc0 f107716e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc0(uc0 uc0Var, Continuation continuation) {
        super(2, continuation);
        this.f107716e = uc0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new oc0(this.f107716e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((oc0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h81 h81Var;
        h81 h81Var2;
        jp1 jp1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107715d;
        uc0 uc0Var = this.f107716e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f107715d = 1;
            obj = uc0.s1(uc0Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        a21 a21Var = (a21) obj;
        uc0Var.getClass();
        ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).cf(a21Var != null ? (jp1) a21Var.getCustom(1) : null, true);
        ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Ba((a21Var == null || (jp1Var = (jp1) a21Var.getCustom(1)) == null) ? 0L : jp1Var.getLong(0), a21Var != null ? a21Var.getInteger(32) : 0, a21Var != null ? (gy3) a21Var.getCustom(30) : null);
        x52.nl nlVar = x52.nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) x52.nl.f420467i0).getValue()).p()).intValue() == 1) {
            uc0Var.P = true;
        }
        if ((a21Var != null ? (h81) a21Var.getCustom(8) : null) != null) {
            uc0Var.P = true;
            String string = (a21Var == null || (h81Var2 = (h81) a21Var.getCustom(8)) == null) ? null : h81Var2.getString(0);
            String string2 = (a21Var == null || (h81Var = (h81) a21Var.getCustom(8)) == null) ? null : h81Var.getString(1);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPlugin", "updateBg: show abnormal close page, title:" + string + ", wording:" + string2, null);
            uc0Var.X().f355582g = string;
            uc0Var.X().f355583h = string2;
            uc0Var.f108521r.setText(string);
            TextView textView = uc0Var.f108522s;
            textView.setText(string2);
            textView.setVisibility(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPlugin", "is abnormal close = " + uc0Var.P, null);
        return a21Var;
    }
}
