package dv0;

import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import com.tencent.mm.storage.d3;
import nt0.g9;
import nt0.u6;

/* loaded from: classes7.dex */
public class t1 {

    /* renamed from: f */
    public int f216435f;

    /* renamed from: g */
    public long f216436g;

    /* renamed from: h */
    public Object f216437h;

    /* renamed from: i */
    public int f216438i;

    /* renamed from: j */
    public int f216439j;

    /* renamed from: l */
    public r1 f216441l;

    /* renamed from: m */
    public boolean f216442m;

    /* renamed from: n */
    public String f216443n;

    /* renamed from: a */
    public String f216430a = "";

    /* renamed from: b */
    public String f216431b = "";

    /* renamed from: c */
    public String f216432c = "";

    /* renamed from: d */
    public String f216433d = "";

    /* renamed from: e */
    public int f216434e = 1;

    /* renamed from: k */
    public u6 f216440k = new u6();

    public static /* synthetic */ void d(t1 t1Var, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeByPPC");
        }
        if ((i16 & 1) != 0) {
            lVar = s1.f216415d;
        }
        t1Var.c(lVar);
    }

    public final o1 a() {
        n1 n1VarA;
        o1 o1Var = new o1();
        p1 p1Var = u1.f216446a;
        if (p1Var != null && (n1VarA = ((ti1.l) p1Var).a(this)) != null) {
            o1Var.f216394a = n1VarA.f216387a;
            o1Var.f216395b = n1VarA.f216388b;
        }
        return o1Var;
    }

    public final void b() {
        d(this, null, 1, null);
    }

    public final void c(di5.l msgIdCallback) {
        kotlin.jvm.internal.o.g(msgIdCallback, "msgIdCallback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendMsgCgiFactory", "executeByPPC() called with: content size = " + this.f216433d.length() + " isByp = " + d3.F3(this.f216431b), null);
        if (this.f216441l == r1.f216407d) {
            fv0.b0 b0Var = (fv0.b0) ((uv.j0) bv4.n0.c(uv.j0.class));
            b0Var.getClass();
            us4.i.d((SequenceLifecycleScope) ((oh5.n) b0Var.f233760m).getValue(), null, new fv0.y(this, g9.o(this.f216431b), msgIdCallback, null), 1, null);
        }
    }

    public final t1 e(String str) {
        if (str == null) {
            str = "";
        }
        this.f216433d = str;
        return this;
    }

    public final t1 f(u6 u6Var) {
        if (u6Var == null) {
            u6Var = new u6();
        }
        this.f216440k = u6Var;
        return this;
    }

    public final t1 g(String str) {
        if (str == null) {
            str = "";
        }
        this.f216430a = str;
        return this;
    }

    public final t1 h(String str) {
        if (str == null) {
            str = "";
        }
        this.f216431b = str;
        return this;
    }

    public t1 i(int i16) {
        this.f216434e = i16;
        return this;
    }
}
