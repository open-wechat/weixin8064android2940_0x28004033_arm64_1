package vn;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public abstract class q0 {

    /* renamed from: a */
    public volatile boolean f384899a = false;

    /* renamed from: b */
    public volatile String f384900b = null;

    /* renamed from: c */
    public final byte[] f384901c = new byte[0];

    public q0(g0 g0Var) {
    }

    public String a(String str) {
        if (this.f384899a) {
            return this.f384900b;
        }
        synchronized (this.f384901c) {
            if (this.f384899a) {
                return this.f384900b;
            }
            this.f384900b = b();
            if (this.f384900b == null) {
                return str;
            }
            this.f384899a = true;
            return this.f384900b;
        }
    }

    public abstract String b();

    public abstract void c(String str);

    public void d(String str) {
        synchronized (this.f384901c) {
            if (this.f384899a && TextUtils.equals(this.f384900b, str)) {
                return;
            }
            this.f384900b = str;
            this.f384899a = true;
            c(str);
        }
    }
}
