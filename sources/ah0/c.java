package ah0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f3257a;

    /* renamed from: b, reason: collision with root package name */
    public final eo.j f3258b;

    public c(String taskName) {
        kotlin.jvm.internal.o.g(taskName, "taskName");
        this.f3257a = taskName;
        eo.j jVar = new eo.j();
        this.f3258b = jVar;
        jVar.b();
    }

    public final void a() {
        m2.j("MicroMsg.CodeUtil", toString(), null);
    }

    public String toString() {
        return "CodeMan task " + this.f3257a + " cost : " + this.f3258b.a();
    }
}
