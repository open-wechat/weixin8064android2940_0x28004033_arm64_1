package w25;

import fs2.q;
import fs2.w;
import kotlin.jvm.internal.i;

/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: i, reason: collision with root package name */
    public boolean f388674i;

    /* renamed from: j, reason: collision with root package name */
    public int f388675j;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(long j16, long j17, w wVar, q qVar, int i16, int i17, boolean z16, boolean z17, int i18, int i19, i iVar) {
        long j18 = (i19 & 1) != 0 ? 0L : j16;
        long j19 = (i19 & 2) == 0 ? j17 : 0L;
        w wVar2 = (i19 & 4) != 0 ? null : wVar;
        q qVar2 = (i19 & 8) == 0 ? qVar : null;
        int i26 = (i19 & 16) != 0 ? 0 : i16;
        int i27 = (i19 & 32) != 0 ? 0 : i17;
        boolean z18 = (i19 & 64) != 0 ? false : z16;
        boolean z19 = (i19 & 128) != 0 ? false : z17;
        int i28 = (i19 & 256) == 0 ? i18 : 0;
        super(j18, j19, wVar2, qVar2, i26, i27, z18);
        this.f388674i = z19;
        this.f388675j = i28;
    }
}
