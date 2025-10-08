package h42;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f258954d;

    public o(p pVar) {
        this.f258954d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f258954d;
        BaseFinderFeed baseFinderFeed = pVar.f258957d;
        if (baseFinderFeed != null) {
            r rVar = new r(3);
            rVar.f258962e = baseFinderFeed;
            rVar.f258964g = pVar.f258955b;
            rVar.f258963f = baseFinderFeed.getItemId();
            pVar.f258955b = baseFinderFeed.getItemId();
            pVar.a(rVar);
        }
    }
}
