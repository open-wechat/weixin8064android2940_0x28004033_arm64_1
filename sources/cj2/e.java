package cj2;

import xm2.o9;

/* loaded from: classes2.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f24061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f24062e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(kotlin.jvm.internal.c0 c0Var, String str) {
        super(1);
        this.f24061d = c0Var;
        this.f24062e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o9 view = (o9) obj;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.c0 c0Var = this.f24061d;
        c0Var.f292771d = c0Var.f292771d || kotlin.jvm.internal.o.b(view.getVideoMediaId(), this.f24062e);
        return Boolean.FALSE;
    }
}
