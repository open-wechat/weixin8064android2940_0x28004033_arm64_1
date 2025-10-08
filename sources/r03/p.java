package r03;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import i40.g0;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes8.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f341311d;

    /* renamed from: e */
    public final /* synthetic */ c0 f341312e;

    /* renamed from: f */
    public final /* synthetic */ c0 f341313f;

    /* renamed from: g */
    public final /* synthetic */ r f341314g;

    public p(h0 h0Var, c0 c0Var, c0 c0Var2, r rVar) {
        this.f341311d = h0Var;
        this.f341312e = c0Var;
        this.f341313f = c0Var2;
        this.f341314g = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = (g0) n0.c(g0.class);
        ((com.tencent.mm.feature.lite.i) g0Var).ae(a3.f181960a, (Bundle) this.f341311d.f292782d, this.f341312e.f292771d, this.f341313f.f292771d, new o(this.f341314g));
    }
}
