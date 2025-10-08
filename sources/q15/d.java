package q15;

import b43.q;
import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import java.util.concurrent.ConcurrentHashMap;
import p23.r0;

/* loaded from: classes8.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f332320d;

    public d(h hVar) {
        this.f332320d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.MEChattingMgr", "destroyBizTask because of timeout", null);
        h hVar = this.f332320d;
        e0 e0Var = hVar.f221844f;
        if (e0Var != null) {
            ((r0) e0Var).n();
        }
        q qVar = hVar.f221845g;
        if (qVar != null) {
            qVar.b();
        }
        hVar.f221844f = null;
        hVar.f221845g = null;
        hVar.O();
        hVar.f332325m.removeAllViews();
        hVar.f332326n.removeAllViews();
        StringBuilder sb6 = new StringBuilder("remove all views, with count ");
        ConcurrentHashMap concurrentHashMap = hVar.f295352d.f295350a;
        sb6.append(concurrentHashMap.size());
        m2.j("MBDynamicBizContext", sb6.toString(), null);
        concurrentHashMap.clear();
    }
}
