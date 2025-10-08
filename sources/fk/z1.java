package fk;

import com.eclipsesource.mmv8.JavaVoidCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class z1 implements JavaVoidCallback {

    /* renamed from: a */
    public final /* synthetic */ c2 f230187a;

    public z1(c2 c2Var) {
        this.f230187a = c2Var;
    }

    @Override // com.eclipsesource.mmv8.JavaVoidCallback
    public void invoke(V8Object v8Object, V8Array v8Array) {
        c2.d(this.f230187a, 5, v8Array);
    }
}
