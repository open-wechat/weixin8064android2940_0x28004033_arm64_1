package sn5;

import java.io.PrintStream;

/* loaded from: classes11.dex */
public final class c extends b {

    /* renamed from: a, reason: collision with root package name */
    public final PrintStream f357629a;

    public c(PrintStream printStream) {
        this.f357629a = printStream;
    }

    @Override // sn5.b
    public Object a() {
        return this.f357629a;
    }

    @Override // sn5.b
    public void b(Object obj) {
        this.f357629a.println(obj);
    }
}
