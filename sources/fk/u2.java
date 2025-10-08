package fk;

import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Function;

/* loaded from: classes8.dex */
public abstract class u2 {

    /* renamed from: d, reason: collision with root package name */
    public final q0 f230121d;

    /* renamed from: e, reason: collision with root package name */
    public final V8Function f230122e;

    /* renamed from: f, reason: collision with root package name */
    public final int f230123f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w2 f230124g;

    public u2(w2 w2Var, q0 q0Var, int i16, V8Function v8Function) {
        this.f230124g = w2Var;
        this.f230121d = q0Var;
        this.f230122e = v8Function;
        this.f230123f = i16;
    }

    void a() {
        b();
    }

    abstract void b();

    public void c(V8Array v8Array) {
        V8Function v8Function = this.f230122e;
        if (v8Function.isReleased()) {
            return;
        }
        q0 q0Var = this.f230121d;
        if (q0Var.e().isReleased()) {
            return;
        }
        v8Function.call(q0Var.e().getGlobalObject(), v8Array);
    }

    boolean d() {
        return (this.f230122e.isReleased() || this.f230121d.e().isReleased()) ? false : true;
    }
}
