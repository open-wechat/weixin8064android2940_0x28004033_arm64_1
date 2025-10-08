package y23;

import com.tencent.mm.sdk.platformtools.a3;
import tw4.u7;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f428809d;

    public c(e eVar) {
        this.f428809d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u7.makeText(a3.f181960a, "start cpu profiling for biz " + this.f428809d.e().f302069a, 0).show();
    }
}
