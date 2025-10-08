package fk;

import com.eclipsesource.mmv8.V8Value;

/* loaded from: classes8.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f230165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f230166e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f230167f;

    public x0(q0 q0Var, String str, Object obj) {
        this.f230167f = q0Var;
        this.f230165d = str;
        this.f230166e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f230167f.e().add(this.f230165d, (V8Value) this.f230166e);
    }
}
