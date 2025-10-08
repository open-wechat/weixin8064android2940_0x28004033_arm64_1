package fk;

import android.util.SparseArray;
import com.eclipsesource.mmv8.JavaVoidCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class q2 implements JavaVoidCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w2 f230094a;

    public q2(w2 w2Var) {
        this.f230094a = w2Var;
    }

    @Override // com.eclipsesource.mmv8.JavaVoidCallback
    public void invoke(V8Object v8Object, V8Array v8Array) {
        if (v8Array.length() < 1 || v8Array.getType(0) != 1) {
            return;
        }
        int integer = v8Array.getInteger(0);
        SparseArray sparseArray = this.f230094a.f230161c;
        u2 u2Var = (u2) sparseArray.get(integer);
        if (u2Var != null) {
            u2Var.a();
            sparseArray.remove(integer);
        }
    }
}
