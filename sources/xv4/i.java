package xv4;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.q;
import rg0.j1;

/* loaded from: classes.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public static final i f427927d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return a3.q() ? new LifecycleScope("UdrBasisService", j1.b().f345549g, 0, 4, null) : new LifecycleScope("UdrBasisService", null, 0, 6, null);
    }
}
