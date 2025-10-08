package fk;

import com.eclipsesource.mmv8.JavaCallback;

/* loaded from: classes8.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JavaCallback f230095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f230096e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f230097f;

    public r0(q0 q0Var, JavaCallback javaCallback, String str) {
        this.f230097f = q0Var;
        this.f230095d = javaCallback;
        this.f230096e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f230097f.e().registerJavaMethod(this.f230095d, this.f230096e);
    }
}
