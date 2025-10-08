package y62;

import kotlin.Result;

/* loaded from: classes3.dex */
public final class i8 implements wm4.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f430893a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k8 f430894b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f430895c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f430896d;

    public i8(kotlin.jvm.internal.c0 c0Var, k8 k8Var, int i16, kotlinx.coroutines.q qVar) {
        this.f430893a = c0Var;
        this.f430894b = k8Var;
        this.f430895c = i16;
        this.f430896d = qVar;
    }

    public void a() {
        kotlin.jvm.internal.c0 c0Var = this.f430893a;
        if (c0Var.f292771d) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f430894b.f431092m, hashCode() + ", animEnd, count:" + this.f430895c, null);
        c0Var.f292771d = true;
        this.f430896d.resumeWith(Result.m311constructorimpl("f"));
    }
}
