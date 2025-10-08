package wd2;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a21;
import wq4.gy3;
import wq4.h81;
import wq4.jp1;
import x52.nl;

/* loaded from: classes3.dex */
public final class n5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f390982d;

    /* renamed from: e */
    public final /* synthetic */ t5 f390983e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(t5 t5Var, Continuation continuation) {
        super(2, continuation);
        this.f390983e = t5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n5(this.f390983e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h81 h81Var;
        h81 h81Var2;
        jp1 jp1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f390982d;
        t5 t5Var = this.f390983e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f390982d = 1;
            obj = t5.f(t5Var, this);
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
        t5Var.getClass();
        ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).cf(a21Var != null ? (jp1) a21Var.getCustom(1) : null, true);
        ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Ba((a21Var == null || (jp1Var = (jp1) a21Var.getCustom(1)) == null) ? 0L : jp1Var.getLong(0), a21Var != null ? a21Var.getInteger(32) : 0, a21Var != null ? (gy3) a21Var.getCustom(30) : null);
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.f420467i0).getValue()).p()).intValue() == 1) {
            t5Var.E = true;
        }
        if ((a21Var != null ? (h81) a21Var.getCustom(8) : null) != null) {
            t5Var.E = true;
            String string = (a21Var == null || (h81Var2 = (h81) a21Var.getCustom(8)) == null) ? null : h81Var2.getString(0);
            String string2 = (a21Var == null || (h81Var = (h81) a21Var.getCustom(8)) == null) ? null : h81Var.getString(1);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPagePlugin", "updateBg: show abnormal close page, title:" + string + ", wording:" + string2, null);
            t5Var.X().f355582g = string;
            t5Var.X().f355583h = string2;
            t5Var.f391096g.setText(string);
            TextView textView = t5Var.f391097h;
            textView.setText(string2);
            textView.setVisibility(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPagePlugin", "is abnormal close = " + t5Var.E, null);
        return a21Var;
    }
}
