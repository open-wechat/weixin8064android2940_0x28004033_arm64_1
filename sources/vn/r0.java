package vn;

import android.os.Process;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public abstract class r0 {

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicInteger f384905c = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    public final q0 f384906a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f384907b;

    public r0(q0 q0Var) {
        int andIncrement = f384905c.getAndIncrement();
        this.f384906a = q0Var;
        this.f384907b = new v0("cached_string_" + Process.myUid() + "_" + andIncrement);
    }

    public final String a() {
        v0 v0Var = this.f384907b;
        try {
            v0Var.a();
            String strA = this.f384906a.a(null);
            if (TextUtils.isEmpty(strA)) {
                d();
                return e();
            }
            c();
            return strA;
        } finally {
            v0Var.c();
        }
    }

    public abstract String b();

    public void c() {
    }

    public void d() {
    }

    public final String e() {
        v0 v0Var = this.f384907b;
        try {
            v0Var.a();
            String strB = b();
            if (!TextUtils.isEmpty(strB)) {
                this.f384906a.d(strB);
            }
            return strB;
        } finally {
            v0Var.c();
        }
    }

    public final void f() {
        v0 v0Var = this.f384907b;
        try {
            v0Var.a();
            q0 q0Var = this.f384906a;
            synchronized (q0Var.f384901c) {
                q0Var.f384899a = false;
                q0Var.f384900b = null;
                q0Var.c(null);
            }
        } finally {
            v0Var.c();
        }
    }
}
