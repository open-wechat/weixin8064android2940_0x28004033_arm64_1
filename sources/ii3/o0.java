package ii3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Callable;

/* loaded from: classes12.dex */
public final class o0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f270390d;

    public o0(p0 p0Var) {
        this.f270390d = p0Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws IllegalArgumentException {
        p0 p0Var = this.f270390d;
        String str = p0Var.f270394y;
        int i16 = p0Var.f270330n;
        int i17 = p0Var.f270331o;
        m2.j("MicroMsg.ThumbFetcherFactory", "get thumb fetcher, ish265: %s", Boolean.valueOf(com.tencent.mm.modelvideoh265toh264.j.h(str)));
        com.tencent.mm.plugin.mmsight.segment.p pVar = new com.tencent.mm.plugin.mmsight.segment.p();
        pVar.init(str, p0Var.B, i16, i17);
        return pVar;
    }
}
