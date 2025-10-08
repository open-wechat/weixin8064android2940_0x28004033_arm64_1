package vq1;

import android.os.Message;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Result;
import ph5.n0;
import wq4.he5;

/* loaded from: classes12.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f385469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f385470e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f385471f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f385472g;

    public q(n1 n1Var, s sVar, int i16, int i17) {
        this.f385469d = n1Var;
        this.f385470e = sVar;
        this.f385471f = i16;
        this.f385472g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        n1 n1Var = this.f385469d;
        if ((n1Var instanceof com.tencent.mm.plugin.datareport.cgi.p) && ((com.tencent.mm.plugin.datareport.cgi.p) n1Var).f91294f.f91299a == this.f385470e.f385474a) {
            ConcurrentLinkedQueue localReportIdList = ((com.tencent.mm.plugin.datareport.cgi.p) n1Var).f91294f.f91303e;
            kotlin.jvm.internal.o.f(localReportIdList, "localReportIdList");
            Long l16 = (Long) n0.W(localReportIdList);
            if (l16 != null) {
                s sVar = this.f385470e;
                long jLongValue = l16.longValue();
                synchronized (sVar.f385486m) {
                    l lVar = (l) ((LinkedHashMap) sVar.f385486m).get(Long.valueOf(jLongValue));
                    if (lVar != null) {
                        m2.j("MicroMsg.CgiStorageHelper", "netScene end !", null);
                        Result.Companion companion = Result.INSTANCE;
                        ((kotlinx.coroutines.r) ((xq1.o) lVar).f426928a).resumeWith(Result.m311constructorimpl(Boolean.TRUE));
                    }
                }
            }
            if (this.f385471f == 0 && this.f385472g == 0) {
                s sVar2 = this.f385470e;
                n1 scene = this.f385469d;
                kotlin.jvm.internal.o.f(scene, "$scene");
                sVar2.getClass();
                if ((scene instanceof com.tencent.mm.plugin.datareport.cgi.p ? (com.tencent.mm.plugin.datareport.cgi.p) scene : null) != null) {
                    q3 q3VarI = sVar2.i();
                    Message messageObtainMessage = sVar2.i().obtainMessage();
                    messageObtainMessage.what = 1002;
                    com.tencent.mm.plugin.datareport.cgi.q qVar = ((com.tencent.mm.plugin.datareport.cgi.p) scene).f91294f;
                    Boolean bool = Boolean.TRUE;
                    messageObtainMessage.obj = h65.j.e(qVar, bool, bool, bool);
                    q3VarI.sendMessage(messageObtainMessage);
                    return;
                }
                return;
            }
            xq1.g gVar = xq1.g.f426907a;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f385470e.f385474a);
            sb6.append('_');
            sb6.append(this.f385472g);
            sb6.append('_');
            sb6.append(this.f385471f);
            gVar.l(11, sb6.toString());
            s sVar3 = this.f385470e;
            n1 scene2 = this.f385469d;
            kotlin.jvm.internal.o.f(scene2, "$scene");
            sVar3.getClass();
            com.tencent.mm.plugin.datareport.cgi.q qVar2 = ((com.tencent.mm.plugin.datareport.cgi.p) scene2).f91294f;
            if (qVar2 != null && (concurrentLinkedQueue = qVar2.f91302d) != null) {
                Iterator it = concurrentLinkedQueue.iterator();
                while (it.hasNext()) {
                    ((he5) it.next()).f400755i++;
                }
            }
            s sVar4 = this.f385470e;
            n1 scene3 = this.f385469d;
            kotlin.jvm.internal.o.f(scene3, "$scene");
            sVar4.n(scene3, a.f385429a.a(this.f385470e.f385474a) == 0, this.f385472g);
        }
    }
}
