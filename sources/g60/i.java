package g60;

import kotlin.jvm.internal.o;
import wq4.dk4;
import wq4.sj4;

/* loaded from: classes9.dex */
public final class i extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final sj4 f236172b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f236173c;

    /* renamed from: d, reason: collision with root package name */
    public final dk4 f236174d;

    /* renamed from: e, reason: collision with root package name */
    public final String f236175e;

    public /* synthetic */ i(sj4 sj4Var, boolean z16, dk4 dk4Var, String str, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? null : sj4Var, (i16 & 2) != 0 ? false : z16, (i16 & 4) != 0 ? null : dk4Var, (i16 & 8) != 0 ? "" : str);
    }

    public i(sj4 sj4Var, boolean z16, dk4 dk4Var, String source) {
        o.g(source, "source");
        this.f236172b = sj4Var;
        this.f236173c = z16;
        this.f236174d = dk4Var;
        this.f236175e = source;
    }
}
