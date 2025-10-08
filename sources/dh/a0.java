package dh;

/* loaded from: classes11.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f211309a = new StringBuilder();

    public final void a(String line) {
        kotlin.jvm.internal.o.g(line, "line");
        StringBuilder sb6 = this.f211309a;
        sb6.append(sb6.length() == 0 ? "" : "\n");
        sb6.append(line);
    }

    public String toString() {
        String string = this.f211309a.toString();
        kotlin.jvm.internal.o.f(string, "printer.toString()");
        return string;
    }
}
