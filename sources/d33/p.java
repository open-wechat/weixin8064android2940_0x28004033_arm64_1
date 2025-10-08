package d33;

import bv4.n0;
import i40.g0;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f207796d;

    /* renamed from: e */
    public final /* synthetic */ String f207797e;

    /* renamed from: f */
    public final /* synthetic */ String f207798f;

    /* renamed from: g */
    public final /* synthetic */ String f207799g;

    public p(r rVar, String str, String str2, String str3) {
        this.f207796d = rVar;
        this.f207797e = str;
        this.f207798f = str2;
        this.f207799g = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = (g0) n0.c(g0.class);
        l23.e eVar = this.f207796d.f295323a;
        ((com.tencent.mm.feature.lite.i) g0Var).ld(eVar != null ? eVar.B() : null, this.f207797e, this.f207798f, this.f207799g);
    }
}
