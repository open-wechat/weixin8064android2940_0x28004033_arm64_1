package lm2;

import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public abstract class a implements g {

    /* renamed from: d */
    public final String f298755d;

    public a(String taskId) {
        o.g(taskId, "taskId");
        this.f298755d = taskId;
    }

    @Override // lm2.g
    public String b() {
        return this.f298755d;
    }

    public abstract void c();
}
