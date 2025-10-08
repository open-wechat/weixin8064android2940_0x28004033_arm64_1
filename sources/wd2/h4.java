package wd2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import pp2.n7;
import pp2.qa;

/* loaded from: classes.dex */
public final class h4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p4 f390894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f390895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f390896f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(p4 p4Var, boolean z16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f390894d = p4Var;
        this.f390895e = z16;
        this.f390896f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h4(this.f390894d, this.f390895e, this.f390896f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h4 h4Var = (h4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p4 p4Var = this.f390894d;
        kotlinx.coroutines.e1 e1Var = p4Var.f391034s;
        if (e1Var != null) {
            kotlinx.coroutines.o2.a(e1Var, null, 1, null);
        }
        p4Var.f391034s = kotlinx.coroutines.l.b(p4Var.getMainScope(), null, null, new j4(p4Var, null), 3, null);
        boolean z16 = this.f390895e;
        int i16 = this.f390896f;
        if (z16) {
            p4 p4Var2 = this.f390894d;
            d05.e.launchUI$default(p4Var2, null, null, new g4(p4Var2, i16, null), 3, null);
        } else {
            p4Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j(p4Var.f391022d, "showLiveBottomSheet scene : " + i16, null);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) p4Var.getActivity(), 1, false);
            i1Var.f198483x = new l4(p4Var, i16);
            p4Var.f391027i = i1Var;
            i1Var.f198461i = new m4(p4Var);
            i1Var.f198469q = new o4(p4Var, i16);
            i1Var.u();
            p4Var.f391029n = String.valueOf(kc.c());
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            AppCompatActivity activity = p4Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            int i17 = ((p4) ((n7) zVar.a(activity).c(n7.class))).f391033r.f288469b;
            AppCompatActivity activity2 = p4Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            qa.te(qaVar, 3, i17, ((p4) ((n7) zVar.a(activity2).c(n7.class))).f391033r.f288470c, null, 8, null);
        }
        return oh5.f0.f319900a;
    }
}
