package dh;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ a0 f211342d;

    /* renamed from: e */
    public final /* synthetic */ AtomicInteger f211343e;

    /* renamed from: f */
    public final /* synthetic */ j0 f211344f;

    /* renamed from: g */
    public final /* synthetic */ float f211345g;

    /* renamed from: h */
    public final /* synthetic */ boolean f211346h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(a0 a0Var, AtomicInteger atomicInteger, j0 j0Var, float f16, boolean z16) {
        super(4);
        this.f211342d = a0Var;
        this.f211343e = atomicInteger;
        this.f211344f = j0Var;
        this.f211345g = f16;
        this.f211346h = z16;
    }

    @Override // di5.r
    public /* bridge */ /* synthetic */ Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        return Boolean.valueOf(a((z) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue()));
    }

    public final boolean a(z node, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(node, "node");
        String strQ = wk5.i0.q("  ", i16);
        int i19 = node.f211475a;
        int i26 = (i18 * i19) / i17;
        if (i26 < 1) {
            i26 = 1;
        }
        j0 j0Var = this.f211344f;
        float f16 = (i19 * 100.0f) / j0Var.f211385d;
        String strA = g0.f211356d.a(i26, f16);
        boolean z16 = f16 > this.f211345g * ((float) 100);
        boolean z17 = !this.f211346h || z16;
        a0 a0Var = this.f211342d;
        AtomicInteger atomicInteger = this.f211343e;
        if (!z17) {
            int size = ((ArrayList) j0Var.f(ph5.b0.c(node))).size();
            atomicInteger.getAndAdd(size);
            a0Var.a(strQ + "..(skip " + size + " nodes)");
            return false;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strQ);
        sb6.append(strA);
        sb6.append(' ');
        sb6.append(node.f211477c);
        sb6.append('(');
        sb6.append(node.f211475a);
        sb6.append('|');
        String str = String.format("%.2f%%", Arrays.copyOf(new Object[]{Float.valueOf(f16)}, 1));
        kotlin.jvm.internal.o.f(str, "java.lang.String.format(this, *args)");
        sb6.append(str);
        sb6.append(')');
        sb6.append(z16 ? "!!" : "");
        a0Var.a(sb6.toString());
        List listD0 = ph5.n0.D0(((LinkedHashMap) node.f211476b).values(), new e0());
        int i27 = 0;
        for (Object obj : listD0) {
            int i28 = i27 + 1;
            if (i27 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (!a((z) obj, i16 + 1, node.f211475a, i26)) {
                atomicInteger.getAndAdd(((ArrayList) j0Var.f(listD0.subList(i28, listD0.size()))).size());
                return false;
            }
            i27 = i28;
        }
        return true;
    }
}
