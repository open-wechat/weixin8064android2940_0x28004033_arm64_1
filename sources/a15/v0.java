package a15;

import android.content.Context;

/* loaded from: classes6.dex */
public final class v0 implements yt4.l0 {

    /* renamed from: a */
    public final /* synthetic */ a1 f666a;

    /* renamed from: b */
    public final /* synthetic */ p35.j f667b;

    /* renamed from: c */
    public final /* synthetic */ Context f668c;

    /* renamed from: d */
    public final /* synthetic */ String f669d;

    public v0(a1 a1Var, p35.j jVar, Context context, String str) {
        this.f666a = a1Var;
        this.f667b = jVar;
        this.f668c = context;
        this.f669d = str;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            String str = a1.f577r;
            a1 a1Var = this.f666a;
            a1Var.getClass();
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            Context context = this.f668c;
            ((m70.g) b0Var).ma(context, new w0(context, this.f669d, a1Var, this.f667b), new x0(context));
        }
    }
}
