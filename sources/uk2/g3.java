package uk2;

import android.content.Context;
import android.widget.TextView;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f373689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f373690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f373691f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f373692g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(TextView textView, String str, LinkedList linkedList, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f373689d = textView;
        this.f373690e = str;
        this.f373691f = linkedList;
        this.f373692g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g3(this.f373689d, this.f373690e, this.f373691f, this.f373692g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g3 g3Var = (g3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ud2.c1 c1Var = ud2.c1.f372194a;
        TextView textView = this.f373689d;
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        textView.setText(c1Var.p(context, this.f373690e, this.f373691f, this.f373692g));
        return oh5.f0.f319900a;
    }
}
