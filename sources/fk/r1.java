package fk;

import android.text.TextUtils;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public abstract class r1 {

    /* renamed from: a */
    public final String f230098a;

    public r1() {
        this("");
    }

    public abstract void a();

    public r1 b(q0 q0Var) {
        String str = this.f230098a;
        if (TextUtils.isEmpty(str)) {
            c(q0Var, q0Var.e().getGlobalObject());
        } else {
            V8Object v8ObjectNewV8Object = q0Var.e().newV8Object();
            q0Var.e().add(str, v8ObjectNewV8Object);
            c(q0Var, v8ObjectNewV8Object);
            v8ObjectNewV8Object.release();
        }
        return this;
    }

    public abstract void c(q0 q0Var, V8Object v8Object);

    public r1(String str) {
        this.f230098a = str;
    }
}
