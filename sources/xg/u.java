package xg;

import wk5.i0;

/* loaded from: classes11.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f423316a = new StringBuilder();

    public u a(Object obj) {
        this.f423316a.append(obj);
        return this;
    }

    public u b(String str) {
        StringBuilder sb6 = this.f423316a;
        sb6.append("+ ");
        sb6.append(i0.q("-", 89));
        sb6.append("\n");
        sb6.append("| ");
        sb6.append(str);
        sb6.append(" :");
        sb6.append("\n");
        return this;
    }

    public u c(String str) {
        StringBuilder sb6 = this.f423316a;
        sb6.append("| ");
        sb6.append("  <");
        sb6.append(str);
        sb6.append(">\n");
        return this;
    }

    public void d() {
        try {
            vi.j.c("Matrix.battery.BatteryPrinter", "%s", "\t\n" + this.f423316a.toString());
        } catch (Throwable th6) {
            vi.j.d("Matrix.battery.BatteryPrinter", th6, "log format error", new Object[0]);
        }
    }

    public u e() {
        this.f423316a.append("\t");
        return this;
    }

    public u f() {
        this.f423316a.append(i0.q("*", 91));
        return this;
    }

    public u g(String str) {
        StringBuilder sb6 = this.f423316a;
        sb6.append("| ");
        sb6.append("  -> ");
        sb6.append(str);
        sb6.append("\n");
        return this;
    }

    public u h(String str, String str2) {
        StringBuilder sb6 = this.f423316a;
        sb6.append("| ");
        sb6.append("  -> ");
        sb6.append(str);
        sb6.append("\t= ");
        sb6.append(str2);
        sb6.append("\n");
        return this;
    }

    public u i() {
        String strQ = i0.q("*", 40);
        StringBuilder sb6 = this.f423316a;
        sb6.append(strQ);
        sb6.append(" PowerTest ");
        sb6.append(i0.q("*", 40));
        sb6.append("\n");
        return this;
    }

    public String toString() {
        return this.f423316a.toString();
    }
}
