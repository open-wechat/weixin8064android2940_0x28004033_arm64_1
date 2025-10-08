package nh2;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import dz0.w6;
import kotlin.jvm.internal.o;
import to2.q2;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final q2 f311503a;

    public a() {
        c1 c1VarA = u.f207372a.e(w6.class).a(q2.class);
        o.f(c1VarA, "get(...)");
        this.f311503a = (q2) c1VarA;
    }

    public final void a(int i16, long j16, long j17, long j18) {
        m2.j("PreloadCacheManager", "storePreloadTimeStampCache lastFindPrefetchTimeStampMs:" + j16 + " lastRedDotPrefetchTimeStampMs:" + j17 + " lastTabPagesPrefetchTimeStampMs:" + j18, null);
        to2.m2 m2VarC3 = this.f311503a.C3(i16);
        if (j16 != 0) {
            m2VarC3.f366300b = j16;
        }
        if (j17 != 0) {
            m2VarC3.f366301c = j17;
        }
        if (j18 != 0) {
            m2VarC3.f366302d = j18;
        }
    }
}
