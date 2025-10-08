package g63;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import ox.d2;

/* loaded from: classes8.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f236224d;

    /* renamed from: e */
    public final /* synthetic */ q f236225e;

    /* renamed from: f */
    public final /* synthetic */ String f236226f;

    public o(boolean z16, q qVar, String str) {
        this.f236224d = z16;
        this.f236225e = qVar;
        this.f236226f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM311constructorimpl;
        if (((sx.j) ((d2) n0.c(d2.class))).aa()) {
            m2.j("PluginMMEcFeatureService", "skip this doInit isUseNewEcsInitCgi", null);
            return;
        }
        boolean z16 = this.f236224d;
        q qVar = this.f236225e;
        String str = this.f236226f;
        if (z16 && System.currentTimeMillis() - qVar.f236234h <= q.f236228n) {
            m2.j("PluginMMEcFeatureService", "skip this doInit(" + str + ')', null);
            return;
        }
        m2.j("PluginMMEcFeatureService", "[doInit] source=" + str, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl((f0) kotlinx.coroutines.l.f(null, new n(qVar, str, null), 1, null));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("PluginMMEcFeatureService", thM314exceptionOrNullimpl, "", new Object[0]);
        }
    }
}
