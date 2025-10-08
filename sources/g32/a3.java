package g32;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.mo3;

/* loaded from: classes2.dex */
public final class a3 implements u2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f235358a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d3 f235359b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f235360c;

    public a3(kotlin.jvm.internal.c0 c0Var, d3 d3Var, Continuation continuation) {
        this.f235358a = c0Var;
        this.f235359b = d3Var;
        this.f235360c = continuation;
    }

    public void a(int i16, int i17, String str, mo3 mo3Var) {
        kotlin.jvm.internal.c0 c0Var = this.f235358a;
        if (c0Var.f292771d) {
            return;
        }
        d3 d3Var = this.f235359b;
        com.tencent.mm.sdk.platformtools.m2.s(d3Var.f235421z, "runTask: onConcurrentError tabType = " + d3Var.f235402d + ", pullType = " + d3Var.f235403e, null);
        s2 s2Var = new s2();
        s2Var.f235705n = 3;
        this.f235360c.resumeWith(Result.m311constructorimpl(s2Var));
        c0Var.f292771d = true;
    }
}
