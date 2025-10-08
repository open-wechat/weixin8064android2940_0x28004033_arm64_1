package sn5;

import java.io.PrintWriter;

/* loaded from: classes11.dex */
public final class d extends b {

    /* renamed from: a, reason: collision with root package name */
    public final PrintWriter f357630a;

    public d(PrintWriter printWriter) {
        this.f357630a = printWriter;
    }

    @Override // sn5.b
    public Object a() {
        return this.f357630a;
    }

    @Override // sn5.b
    public void b(Object obj) {
        this.f357630a.println(obj);
    }
}
