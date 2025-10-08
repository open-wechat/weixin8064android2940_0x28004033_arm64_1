package fk;

import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class v1 extends r1 {

    /* renamed from: b, reason: collision with root package name */
    public final u f230149b;

    public v1(u uVar) {
        this.f230149b = uVar;
    }

    @Override // fk.r1
    public void a() {
    }

    @Override // fk.r1
    public void c(q0 q0Var, V8Object v8Object) {
        v8Object.registerJavaMethod(new s1(this), "getNativeBufferId");
        v8Object.registerJavaMethod(new t1(this, q0Var), "getNativeBuffer");
        v8Object.registerJavaMethod(new u1(this), "setNativeBuffer");
    }
}
