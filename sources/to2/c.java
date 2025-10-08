package to2;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f366175d;

    public c(f fVar) {
        this.f366175d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM311constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bArrO = w6.O(new r6(((ap.i) bv4.n0.c(ap.i.class)).ga(9)).o() + "/18054.ext", 0, -1);
            oh5.f0 f0Var = null;
            if (bArrO != null) {
                Object objA = ym5.j.a(bArrO);
                List<a> list = objA instanceof List ? (List) objA : null;
                f fVar = this.f366175d;
                if (list != null) {
                    for (a aVar : list) {
                        fVar.f366211h.put(fVar.A3(aVar.f366164d, aVar.f366167g), aVar);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.18054CacheVM", "[restoreCache] cacheSize=" + fVar.f366211h.size(), null);
                f0Var = oh5.f0.f319900a;
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.18054CacheVM", thM314exceptionOrNullimpl, "", new Object[0]);
        }
    }
}
