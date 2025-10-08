package fk;

import com.eclipsesource.mmv8.MultiContextV8;

/* loaded from: classes8.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f230044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f230045e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1 f230046f;

    public m1(q1 q1Var, String str, boolean z16) {
        this.f230046f = q1Var;
        this.f230044d = str;
        this.f230045e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MultiContextV8 multiContextV8 = this.f230046f.f230090a;
        if (multiContextV8 == null) {
            throw new IllegalStateException("V8DebuggerHelper v8 null");
        }
        multiContextV8.waitForDebugger(this.f230044d, this.f230045e);
        q1 q1Var = this.f230046f;
        if (q1Var.f230092c != null) {
            return;
        }
        q1Var.f230092c = ((rd5.t0) rd5.t0.f344539d).d(new p1(q1Var), 2000L, 2000L);
    }
}
