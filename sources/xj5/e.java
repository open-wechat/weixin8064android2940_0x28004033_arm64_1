package xj5;

import kk5.l2;
import kk5.o0;
import kk5.q2;
import kk5.w;
import kotlin.jvm.internal.o;
import ti5.e2;
import ti5.j;

/* loaded from: classes14.dex */
public final class e extends w {

    /* renamed from: c */
    public final /* synthetic */ boolean f424351c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(q2 q2Var, boolean z16) {
        super(q2Var);
        this.f424351c = z16;
    }

    @Override // kk5.q2
    public boolean b() {
        return this.f424351c;
    }

    @Override // kk5.q2
    public l2 d(o0 key) {
        o.g(key, "key");
        l2 l2VarD = this.f291224b.d(key);
        if (l2VarD == null) {
            return null;
        }
        j jVarI = key.w0().i();
        return f.a(l2VarD, jVarI instanceof e2 ? (e2) jVarI : null);
    }
}
