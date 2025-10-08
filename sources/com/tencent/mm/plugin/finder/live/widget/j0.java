package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jp1;

/* loaded from: classes.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f112131d;

    /* renamed from: e, reason: collision with root package name */
    public int f112132e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f112133f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f112133f = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f112133f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        jp1 jp1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112132e;
        n0 n0Var = this.f112133f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = n0Var.getContext();
            Context context2 = n0Var.getContext();
            com.tencent.mm.ui.widget.dialog.r3 r3VarD = com.tencent.mm.ui.widget.dialog.r3.d(context, context2 != null ? context2.getString(R.string.f9y) : null, false, 0, null);
            r3VarD.show();
            tb2.e buContext = n0Var.getBuContext();
            byte[] bArr = buContext != null ? ((zd2.x0) buContext.a(zd2.x0.class)).f444314n : null;
            tb2.e buContext2 = n0Var.getBuContext();
            long j16 = (buContext2 == null || (jp1Var = ((zd2.x0) buContext2.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
            tb2.e buContext3 = n0Var.getBuContext();
            long j17 = buContext3 != null ? ((zd2.x0) buContext3.a(zd2.x0.class)).f444313m : 0L;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            i0 i0Var = new i0(this.f112133f, bArr, j16, j17, null);
            this.f112131d = r3VarD;
            this.f112132e = 1;
            objG = kotlinx.coroutines.l.g(o0Var, i0Var, this);
            if (objG == aVar) {
                return aVar;
            }
            r3Var = r3VarD;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f112131d;
            ResultKt.throwOnFailure(obj);
            objG = obj;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        r3Var.hide();
        r3Var.dismiss();
        if (zBooleanValue) {
            n0Var.d();
            tw4.u7.i(n0Var.getContext(), n0Var.getContext().getString(R.string.ddx), R.raw.icons_outlined_done);
            di5.l directJoinListener = n0Var.getDirectJoinListener();
            if (directJoinListener != null) {
                directJoinListener.invoke(Boolean.TRUE);
            }
        } else {
            tw4.u7.g(n0Var.getContext(), n0Var.getContext().getString(R.string.ddu));
            di5.l directJoinListener2 = n0Var.getDirectJoinListener();
            if (directJoinListener2 != null) {
                directJoinListener2.invoke(Boolean.FALSE);
            }
        }
        return oh5.f0.f319900a;
    }
}
