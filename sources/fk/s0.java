package fk;

import com.eclipsesource.mmv8.JavaVoidCallback;

/* loaded from: classes8.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JavaVoidCallback f230103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f230104e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f230105f;

    public s0(q0 q0Var, JavaVoidCallback javaVoidCallback, String str) {
        this.f230105f = q0Var;
        this.f230103d = javaVoidCallback;
        this.f230104e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f230105f.e().registerJavaMethod(this.f230103d, this.f230104e);
    }
}
