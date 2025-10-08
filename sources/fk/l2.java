package fk;

import com.eclipsesource.mmv8.V8Function;

/* loaded from: classes8.dex */
public class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V8Function f230031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f230032e;

    public l2(m2 m2Var, V8Function v8Function, q0 q0Var) {
        this.f230031d = v8Function;
        this.f230032e = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        V8Function v8Function = this.f230031d;
        if (v8Function.isReleased()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.V8DirectApiSharedBufferLock", "hy: called a released task", null);
        } else {
            v8Function.call(this.f230032e.e().getGlobalObject(), null);
            v8Function.release();
        }
    }
}
