package f64;

import bv4.n0;
import bv4.w;
import java.util.Stack;
import o10.u;
import s44.z0;

@cv4.b
/* loaded from: classes9.dex */
public final class r extends w implements z0 {

    /* renamed from: d, reason: collision with root package name */
    public final Stack f226134d = new Stack();

    /* renamed from: e, reason: collision with root package name */
    public final Stack f226135e = new Stack();

    /* renamed from: f, reason: collision with root package name */
    public final Stack f226136f = new Stack();

    public String aa() {
        Stack stack = this.f226136f;
        if (stack.empty()) {
            return "";
        }
        Object objPeek = stack.peek();
        kotlin.jvm.internal.o.f(objPeek, "peek(...)");
        return (String) objPeek;
    }

    public String da() {
        Stack stack = this.f226135e;
        if (stack.empty()) {
            return "";
        }
        Object objPeek = stack.peek();
        kotlin.jvm.internal.o.f(objPeek, "peek(...)");
        return (String) objPeek;
    }

    public void fa() {
        Stack stack = this.f226134d;
        if (stack.empty()) {
            return;
        }
        stack.pop();
    }

    public String ga() {
        ((u) ((q10.q) n0.c(q10.q.class))).getClass();
        this.f226136f.push(es2.n.k(4));
        return aa();
    }

    public String ma() {
        ((u) ((q10.q) n0.c(q10.q.class))).getClass();
        this.f226135e.push(es2.n.k(3));
        return da();
    }

    public String sa() {
        ((u) ((q10.q) n0.c(q10.q.class))).getClass();
        String strK = es2.n.k(1);
        Stack stack = this.f226134d;
        stack.push(strK);
        if (stack.empty()) {
            sa();
        }
        Object objPeek = stack.peek();
        kotlin.jvm.internal.o.f(objPeek, "peek(...)");
        return (String) objPeek;
    }
}
