package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.text.Editable;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.MMEditText;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m6 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f164170d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f164171e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f164172f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMEditText f164173g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164174h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(Continuation continuation, MMEditText mMEditText, TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(3, continuation);
        this.f164173g = mMEditText;
        this.f164174h = textStatusDoWhatActivityV2;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        m6 m6Var = new m6((Continuation) obj3, this.f164173g, this.f164174h);
        m6Var.f164171e = (kotlinx.coroutines.flow.k) obj;
        m6Var.f164172f = obj2;
        return m6Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f164170d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar = (kotlinx.coroutines.flow.k) this.f164171e;
            Editable editable = (Editable) this.f164172f;
            Context context = this.f164173g.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            k64.d dVar = (k64.d) zVar.a((AppCompatActivity) context).a(k64.d.class);
            com.tencent.mm.plugin.appbrand.service.n4 n4Var = this.f164174h.f163624y;
            String wording = editable.toString();
            dVar.getClass();
            kotlin.jvm.internal.o.g(wording, "wording");
            kotlinx.coroutines.flow.l2 l2Var = new kotlinx.coroutines.flow.l2(new k64.c(dVar, wording, n4Var, null));
            this.f164170d = 1;
            if (kVar instanceof kotlinx.coroutines.flow.j3) {
                throw ((kotlinx.coroutines.flow.j3) kVar).f292949d;
            }
            Object objA = l2Var.a(kVar, this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
