package sg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x0 f355967d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var) {
        super(1);
        this.f355967d = x0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException {
        String reason = (String) obj;
        kotlin.jvm.internal.o.g(reason, "reason");
        boolean zF = i0.f355834a.f();
        x0 x0Var = this.f355967d;
        if (!zF || !x0Var.f355974c) {
            m2.j(x0Var.f355972a, "Skip notify network change, because migration is not initialized", null);
            return oh5.f0.f319900a;
        }
        v0 v0Var = new v0(x0Var, reason, null);
        b0 b0Var = c0.f355809b;
        if (b0Var != null) {
            return kotlinx.coroutines.l.d(b0Var, b0Var.f355802d, null, v0Var, 2, null);
        }
        int i16 = uk.b.f373543a;
        m2.e("MM.Mig.MigrationCoroutineScope", "[launch] Scope must be initialized", null);
        throw new IllegalAccessException();
    }
}
