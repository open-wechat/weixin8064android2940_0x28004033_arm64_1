package oe2;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public class t3 extends pj0.r {

    /* renamed from: i, reason: collision with root package name */
    public Continuation f319110i;

    public t3(di5.l task, String id6, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 2) != 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(System.nanoTime());
            sb6.append('}');
            id6 = sb6.toString();
        }
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(id6, "id");
        super(task, id6);
    }

    @Override // pj0.r, pj0.d
    public void a() {
        this.f327761f.invoke(this);
    }

    @Override // pj0.d
    public void b(pj0.u status) {
        kotlin.jvm.internal.o.g(status, "status");
        Continuation continuation = this.f319110i;
        if (continuation != null) {
            continuation.resumeWith(Result.m311constructorimpl(status));
        }
        this.f319110i = null;
    }

    @Override // pj0.r, pj0.d
    public String d() {
        return this.f327762g;
    }

    @Override // pj0.r
    public void e() {
    }

    @Override // pj0.r
    public String toString() {
        return "{token=" + this.f327763h + " id=" + this.f327762g + '}';
    }
}
