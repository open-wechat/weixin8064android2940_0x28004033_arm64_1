package im4;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import cz.f0;
import cz.s;
import cz.t;
import es2.q;
import fs2.w;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import ox.k2;
import rd5.t0;

/* loaded from: classes9.dex */
public final class f extends js2.g {

    /* renamed from: q */
    public w f271081q;

    /* renamed from: r */
    public op.d f271082r;

    /* renamed from: s */
    public CharSequence f271083s;

    /* renamed from: t */
    public final e f271084t;

    /* renamed from: u */
    public final d f271085u;

    public f(int i16) {
        super(21, i16);
        this.f271084t = new e(this);
        this.f271085u = new d(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // js2.g
    public void a(Context context, js2.e viewHolder, Object... extraData) {
        op.d dVar;
        String str;
        String str2;
        t tVar;
        o.g(context, "context");
        o.g(viewHolder, "viewHolder");
        o.g(extraData, "extraData");
        Arrays.copyOf(extraData, extraData.length);
        w wVar = this.f271081q;
        if (wVar != null) {
            long j16 = wVar.f233144d;
            f0 f0Var = (f0) ((k2) n0.c(k2.class));
            f0Var.requireAccountInitialized();
            cz.e eVar = f0Var.f206928d;
            boolean z16 = false;
            if (eVar == null || (tVar = eVar.f206924c) == null) {
                dVar = null;
            } else {
                try {
                    dVar = (op.d) tVar.f206977a.getFirstObject(tVar.b(), op.b.f321243c.eq(j16));
                } catch (Exception e16) {
                    m2.n("EcsWeShopItemStorage", e16, "getByLocalId error: " + e16.getMessage(), new Object[0]);
                }
            }
            if (dVar == null || (str = dVar.f321257b) == null || (str2 = dVar.f321258c) == null) {
                return;
            }
            this.f271082r = dVar;
            w wVar2 = this.f271081q;
            Integer numValueOf = wVar2 != null ? Integer.valueOf(wVar2.f233143c) : null;
            boolean z17 = true;
            if (numValueOf != null && numValueOf.intValue() == 3) {
                z16 = true;
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                z16 = true;
                z17 = false;
            } else {
                z17 = false;
            }
            this.f271083s = q.d(fs2.i.c(str2, this.f283907e, z16, z17)).f233078a;
            this.f283916n = str;
            f0 f0Var2 = (f0) ((k2) n0.c(k2.class));
            f0Var2.getClass();
            f0Var2.requireAccountInitialized();
            s sVar = f0Var2.f206930f;
            if (sVar != null) {
                ((t0) t0.f344539d).h(new cz.q(sVar, str), "EcsWeShopInfoUpdater");
            }
        }
    }

    @Override // js2.g
    public String b() {
        op.d dVar = this.f271082r;
        String str = dVar != null ? dVar.f321257b : null;
        return str == null ? "" : str;
    }

    @Override // js2.g
    public String d() {
        op.d dVar = this.f271082r;
        String str = dVar != null ? dVar.f321258c : null;
        return str == null ? "" : str;
    }

    @Override // js2.g
    public int h() {
        w wVar = this.f271081q;
        if (wVar != null) {
            return wVar.f233158r;
        }
        return 0;
    }

    @Override // js2.g
    public js2.f i() {
        return this.f271084t;
    }
}
