package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes9.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f149198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f149199e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cm3.i f149200f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f149201g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(r3 r3Var, b0 b0Var, cm3.i iVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f149198d = r3Var;
        this.f149199e = b0Var;
        this.f149200f = iVar;
        this.f149201g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f149198d, this.f149199e, this.f149200f, this.f149201g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r3 r3Var = this.f149198d;
        if (r3Var != null) {
            r3Var.hide();
        }
        b0 b0Var = this.f149199e;
        u7.h(b0Var.getActivity(), b0Var.getActivity().getResources().getString(R.string.bor));
        oh5.f0 f0Var = oh5.f0.f319900a;
        cm3.i iVar = this.f149200f;
        if (iVar == null) {
            return f0Var;
        }
        boolean z16 = (iVar.f25293r == null || iVar.i().f298767b == null || !ua4.c.b(iVar.i())) ? false : true;
        AppCompatActivity activity = b0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((c3) d05.z.f207384a.a(activity).a(c3.class)).C3(iVar, this.f149201g, z16);
        return f0Var;
    }
}
