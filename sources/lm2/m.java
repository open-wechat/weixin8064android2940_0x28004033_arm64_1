package lm2;

import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public abstract class m implements g {

    /* renamed from: d, reason: collision with root package name */
    public final String f298765d;

    public m(String taskId) {
        o.g(taskId, "taskId");
        this.f298765d = taskId;
    }

    @Override // lm2.g
    public String b() {
        return this.f298765d;
    }

    public abstract g c();

    public abstract void d(g gVar);

    public abstract void e(g gVar);

    public abstract void f(g gVar);
}
