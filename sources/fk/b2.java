package fk;

import com.eclipsesource.mmv8.JavaVoidCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class b2 implements JavaVoidCallback {

    /* renamed from: a */
    public final /* synthetic */ c2 f229949a;

    public b2(c2 c2Var) {
        this.f229949a = c2Var;
    }

    @Override // com.eclipsesource.mmv8.JavaVoidCallback
    public void invoke(V8Object v8Object, V8Array v8Array) {
        c2.d(this.f229949a, 3, v8Array);
    }
}
