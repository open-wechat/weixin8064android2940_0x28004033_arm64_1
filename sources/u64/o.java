package u64;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentLinkedDeque;
import o65.i0;

/* loaded from: classes13.dex */
public final class o extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f370342d;

    public o(r rVar) {
        this.f370342d = rVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        long jElapsedRealtime;
        v64.a aVar;
        s sVar;
        r64.a aVar2;
        v64.a aVar3;
        s sVar2;
        x64.a aVar4;
        t tVar;
        ArrayList arrayList;
        int iIndexOf;
        if (this.f370342d.f370356k.isEmpty() && this.f370342d.f370357l.isEmpty()) {
            m2.j(this.f370342d.f370352g, "finished play all player", null);
            this.f370342d.m();
        }
        if (this.f370342d.f370369x >= 0) {
            r rVar = this.f370342d;
            rVar.f370362q = rVar.f370369x;
            m2.j(this.f370342d.f370352g, "onProgressUpdate set renderPts to seekTime:" + this.f370342d.f370369x, null);
            this.f370342d.f370369x = -1L;
        } else {
            r rVar2 = this.f370342d;
            long j16 = rVar2.f370362q;
            if (this.f370342d.f370366u > 0) {
                boolean z16 = x8.f182599a;
                jElapsedRealtime = SystemClock.elapsedRealtime() - this.f370342d.f370366u;
            } else {
                jElapsedRealtime = r.E;
            }
            rVar2.f370362q = j16 + jElapsedRealtime;
        }
        r rVar3 = this.f370342d;
        i0 i0Var = rVar3.f370353h;
        long j17 = rVar3.f370362q;
        i0Var.getClass();
        i0Var.e(new o65.t(i0Var, j17));
        r rVar4 = this.f370342d;
        long j18 = rVar4.f370362q;
        ConcurrentLinkedDeque concurrentLinkedDeque = rVar4.f370356k;
        if ((!concurrentLinkedDeque.isEmpty()) && (sVar2 = (aVar3 = (v64.a) concurrentLinkedDeque.getFirst()).f379451h) != null && j18 >= (sVar2.f370374c + sVar2.f370378g.f296218c) - r.E) {
            rVar4.f370353h.j(aVar3.f379452i);
            aVar3.o();
            aVar3.g();
            v64.x xVar = aVar3 instanceof v64.x ? (v64.x) aVar3 : null;
            if (xVar != null && (aVar4 = xVar.f379508l.M) != null && (tVar = rVar4.f370359n) != null && (arrayList = tVar.f370380a) != null && (iIndexOf = arrayList.indexOf(sVar2)) >= 0) {
                rVar4.B.a(iIndexOf, aVar4);
            }
            di5.l lVar = aVar3.f379448e;
            if (lVar != null) {
                lVar.invoke(aVar3);
            }
            concurrentLinkedDeque.remove(aVar3);
            m2.j(rVar4.f370352g, "checkRemovePlayerTexture pts:" + j18 + ", remove player texture:" + aVar3.f379452i + ", type:" + aVar3.d() + ", playingPlayers.size:" + concurrentLinkedDeque.size(), null);
        }
        r rVar5 = this.f370342d;
        long j19 = rVar5.f370362q;
        ConcurrentLinkedDeque concurrentLinkedDeque2 = rVar5.f370357l;
        if ((!concurrentLinkedDeque2.isEmpty()) && (sVar = (aVar = (v64.a) concurrentLinkedDeque2.getFirst()).f379451h) != null && j19 >= sVar.f370373b && !aVar.c()) {
            concurrentLinkedDeque2.removeFirst();
            aVar.n();
            ConcurrentLinkedDeque concurrentLinkedDeque3 = rVar5.f370356k;
            concurrentLinkedDeque3.add(aVar);
            StringBuilder sb6 = new StringBuilder("checkToPlayNext, now can play next media, pts:");
            sb6.append(j19);
            sb6.append(", key:");
            s sVar3 = aVar.f379451h;
            sb6.append((sVar3 == null || (aVar2 = sVar3.f370379h) == null) ? null : aVar2.f342883s);
            sb6.append(", type:");
            sb6.append(aVar.d());
            sb6.append(", track.startTime:");
            sb6.append(sVar.f370373b);
            sb6.append(", playingPlayers.size:");
            sb6.append(concurrentLinkedDeque3.size());
            m2.j(rVar5.f370352g, sb6.toString(), null);
        }
        long j26 = this.f370342d.f370362q;
        long j27 = this.f370342d.f370368w;
        if ((1 <= j27 && j27 <= j26) && this.f370342d.f370367v >= 0) {
            ah0.v.V(new p(this.f370342d));
        }
        r rVar6 = this.f370342d;
        rVar6.getClass();
        ah0.v.V(new f(rVar6));
        r rVar7 = this.f370342d;
        boolean z17 = x8.f182599a;
        rVar7.f370366u = SystemClock.elapsedRealtime();
    }
}
