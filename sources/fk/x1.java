package fk;

import com.eclipsesource.mmv8.JavaVoidCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class x1 implements JavaVoidCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f230168a;

    public x1(c2 c2Var) {
        this.f230168a = c2Var;
    }

    @Override // com.eclipsesource.mmv8.JavaVoidCallback
    public void invoke(V8Object v8Object, V8Array v8Array) {
        c2.d(this.f230168a, 2, v8Array);
    }
}
