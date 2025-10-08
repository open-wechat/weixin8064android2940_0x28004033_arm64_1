package hr4;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f264608a = new LinkedList();

    public static void a(int i16, String str, String str2) {
        p0 p0Var = (p0) p0.f264609f.a();
        if (p0Var == null) {
            p0Var = new p0();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String name = Thread.currentThread().getName();
        p0Var.f264611a = i16;
        p0Var.f264612b = jCurrentTimeMillis;
        p0Var.f264613c = str;
        p0Var.f264615e = name;
        p0Var.f264614d = str2;
        synchronized (o0.class) {
            ((LinkedList) f264608a).add(p0Var);
        }
    }
}
