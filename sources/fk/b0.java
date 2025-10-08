package fk;

import com.eclipsesource.mmv8.V8;

/* loaded from: classes8.dex */
public class b0 implements V8.JavaTaskScheduler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f229947a;

    public b0(e0 e0Var) {
        this.f229947a = e0Var;
    }

    @Override // com.eclipsesource.mmv8.V8.JavaTaskScheduler
    public void Schedule(Runnable runnable) {
        this.f229947a.C.j(runnable, false);
    }
}
