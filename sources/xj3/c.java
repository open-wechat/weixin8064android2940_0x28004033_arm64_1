package xj3;

import ah0.v;
import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.o;
import rj2.p;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    public final String f424278a;

    /* renamed from: b */
    public final String f424279b;

    /* renamed from: c */
    public final String f424280c;

    /* renamed from: d */
    public final Set f424281d;

    public c(String moduleName, String pageName) {
        o.g(moduleName, "moduleName");
        o.g(pageName, "pageName");
        this.f424278a = moduleName;
        this.f424279b = pageName;
        this.f424280c = "MusicLoadingTimeHelper";
        this.f424281d = new LinkedHashSet();
    }

    public final void a(long j16) {
        Set set = this.f424281d;
        if (set.contains(Long.valueOf(j16))) {
            m2.j(this.f424280c, "[markEndLoading] recorded", null);
            return;
        }
        set.add(Long.valueOf(j16));
        m mVarC = n0.c(w00.e.class);
        o.f(mVarC, "getService(...)");
        ((p) ((w00.e) mVarC)).cb(this.f424278a, this.f424279b, v.t(j16), -1);
    }

    public final void b(long j16) {
        m mVarC = n0.c(w00.e.class);
        o.f(mVarC, "getService(...)");
        w00.e.t2((w00.e) mVarC, this.f424278a, this.f424279b, v.t(j16), 0, 8, null);
    }
}
