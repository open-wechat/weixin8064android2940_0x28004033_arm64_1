package fk;

import com.eclipsesource.mmv8.JavaCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class s1 implements JavaCallback {

    /* renamed from: a */
    public final /* synthetic */ v1 f230106a;

    public s1(v1 v1Var) {
        this.f230106a = v1Var;
    }

    @Override // com.eclipsesource.mmv8.JavaCallback
    public Object invoke(V8Object v8Object, V8Array v8Array) {
        return Integer.valueOf(this.f230106a.f230149b.generateId());
    }
}
