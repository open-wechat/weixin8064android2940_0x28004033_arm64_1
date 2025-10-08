package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f280011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f280012e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(kotlin.jvm.internal.f0 f0Var, v0 v0Var) {
        super(0);
        this.f280011d = f0Var;
        this.f280012e = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f280011d.f292775d;
        if (i16 != 0) {
            return Integer.valueOf(i16);
        }
        v0 v0Var = this.f280012e;
        Object obj = v0Var.f279959r;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.util.HashMap<*, *>{ kotlin.collections.TypeAliasesKt.HashMap<*, *> }");
        HashMap map = (HashMap) obj;
        if (!map.isEmpty()) {
            v0Var.f279959r = map;
            v0Var.f279958q = new q0(v0Var);
            return 0;
        }
        m2.s("MicroMsg.RoamBackupTask", "convs.size=" + map.size(), null);
        ue.e.e(p0.f280006d);
        return 1;
    }
}
