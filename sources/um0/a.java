package um0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f374251a;

    /* renamed from: b, reason: collision with root package name */
    public final eo.j f374252b;

    public a(String taskName) {
        kotlin.jvm.internal.o.g(taskName, "taskName");
        this.f374251a = taskName;
        eo.j jVar = new eo.j();
        this.f374252b = jVar;
        jVar.b();
    }

    public final void a() {
        m2.j("MicroMsg.CodeUtil", toString(), null);
    }

    public String toString() {
        return "CodeMan task " + this.f374251a + " cost : " + this.f374252b.a();
    }
}
