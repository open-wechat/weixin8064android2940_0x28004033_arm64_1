package d00;

import bv4.n0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import e00.i;
import f00.h;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.l;
import oh3.g2;
import oh5.n;
import rn0.q;
import sn0.g0;
import ug0.o;
import wq4.s95;
import wq4.zk0;
import wv.j;
import xv.y;

@cv4.b
/* loaded from: classes13.dex */
public final class e extends o implements i {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ca(h00.f r19) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d00.e.Ca(h00.f):void");
    }

    public void Fa(h00.f params) {
        h00.a aVar;
        String str;
        String strY;
        String str2;
        String str3;
        kotlin.jvm.internal.o.g(params, "params");
        h hVarA = h.f224760i.a();
        StringBuilder sb6 = new StringBuilder("downloadFileMsg: ");
        String str4 = params.f257209a;
        sb6.append(str4);
        sb6.append(", ");
        long j16 = params.f257210b;
        sb6.append(j16);
        m2.j("MicroMsg.FileMsgDownloadHelperFSC", sb6.toString(), null);
        LifecycleScope lifecycleScope = (LifecycleScope) ((n) hVarA.f224761f).getValue();
        h00.a aVar2 = params.f257213e;
        boolean z16 = false;
        if (aVar2 != null && (str3 = aVar2.f257188a) != null) {
            if (str3.length() > 0) {
                z16 = true;
            }
        }
        if (!z16) {
            l.d(lifecycleScope, null, null, new f00.e(hVarA, params, null), 3, null);
            return;
        }
        i8 i8VarL = g0.U0.l(str4, j16);
        if (i8VarL == null || (aVar = params.f257213e) == null || (str = aVar.f257188a) == null || (strY = g2.y(str, str4, i8VarL.getMsgId(), true)) == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = hVarA.f224763h;
        g00.l lVar = (g00.l) concurrentHashMap.get(strY);
        if (lVar == null) {
            lVar = new g00.l(params.f257214f, str);
        }
        if (concurrentHashMap.contains(lVar)) {
            g00.l lVar2 = (g00.l) concurrentHashMap.get(strY);
            if (lVar2 != null) {
                h00.b bVar = params.f257214f;
                kotlin.jvm.internal.o.g(bVar, "<set-?>");
                lVar2.f234511a = bVar;
            }
        } else {
            concurrentHashMap.put(strY, lVar);
        }
        lVar.a(params.f257211c);
        if (lVar.f234515e) {
            m2.j("MicroMsg.FileRecordMsgDownloadHelper", "downloadFile: isDownloading", null);
            return;
        }
        q qVarU = q.u(i8VarL.X1());
        s95 s95VarA = (qVarU == null || (str2 = qVarU.f347428g0) == null) ? null : g2.A(str2);
        if (s95VarA == null) {
            m2.e("MicroMsg.FileRecordMsgDownloadHelper", "downloadFile: msgData is null", null);
            return;
        }
        LinkedList items = s95VarA.f409735f;
        kotlin.jvm.internal.o.f(items, "items");
        zk0 zk0VarB = lVar.b(items, str);
        if (zk0VarB == null) {
            m2.e("MicroMsg.FileRecordMsgDownloadHelper", "downloadFile: real is null", null);
            return;
        }
        lVar.f234515e = true;
        lVar.f234516f = true;
        lVar.f234517g = strY;
        lVar.f234518h = zk0VarB.K;
        lVar.f234519i = i8VarL;
        ((j) ((y) n0.c(y.class))).aa(lVar.f234513c);
        g2.O(zk0VarB, i8VarL.V0(), i8VarL.getMsgId(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h00.g Ia(h00.f r19) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d00.e.Ia(h00.f):h00.g");
    }

    public void Ka(h00.f params) {
        g00.l lVar;
        g00.g gVar;
        kotlin.jvm.internal.o.g(params, "params");
        h hVarA = h.f224760i.a();
        String strJ3 = hVarA.J3(params.f257209a, params.f257210b);
        ConcurrentHashMap concurrentHashMap = hVarA.f224762g;
        if (concurrentHashMap.containsKey(strJ3) && (gVar = (g00.g) concurrentHashMap.get(strJ3)) != null) {
            gVar.f234503j.removeIf(new g00.e(params.f257211c));
        }
        ConcurrentHashMap concurrentHashMap2 = hVarA.f224763h;
        if (!concurrentHashMap2.containsKey(strJ3) || (lVar = (g00.l) concurrentHashMap2.get(strJ3)) == null) {
            return;
        }
        lVar.f234514d.removeIf(new g00.j(params.f257211c));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Ma(h00.f r10) {
        /*
            r9 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.o.g(r10, r0)
            f00.d r0 = f00.h.f224760i
            f00.h r0 = r0.a()
            h00.a r1 = r10.f257213e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L22
            java.lang.String r1 = r1.f257188a
            if (r1 == 0) goto L22
            int r1 = r1.length()
            if (r1 <= 0) goto L1d
            r1 = r2
            goto L1e
        L1d:
            r1 = r3
        L1e:
            if (r1 != r2) goto L22
            r1 = r2
            goto L23
        L22:
            r1 = r3
        L23:
            long r4 = r10.f257210b
            java.lang.String r6 = r10.f257209a
            if (r1 == 0) goto L6e
            sn0.f0 r1 = sn0.g0.U0
            com.tencent.mm.storage.i8 r1 = r1.l(r6, r4)
            if (r1 != 0) goto L33
            goto L9c
        L33:
            h00.a r4 = r10.f257213e
            if (r4 == 0) goto L96
            java.lang.String r4 = r4.f257188a
            if (r4 != 0) goto L3c
            goto L96
        L3c:
            long r7 = r1.getMsgId()
            java.lang.String r1 = oh3.g2.y(r4, r6, r7, r2)
            if (r1 != 0) goto L47
            goto L9c
        L47:
            java.util.concurrent.ConcurrentHashMap r0 = r0.f224763h
            java.lang.Object r5 = r0.get(r1)
            if (r5 != 0) goto L5e
            g00.l r5 = new g00.l
            h00.b r6 = r10.f257214f
            r5.<init>(r6, r4)
            java.lang.Object r0 = r0.putIfAbsent(r1, r5)
            if (r0 != 0) goto L5d
            goto L5e
        L5d:
            r5 = r0
        L5e:
            g00.l r5 = (g00.l) r5
            i00.a r10 = r10.f257211c
            boolean r0 = r5.f234516f
            if (r0 == 0) goto L6a
            boolean r0 = r5.f234515e
            if (r0 == 0) goto L96
        L6a:
            r5.a(r10)
            goto L9b
        L6e:
            java.lang.String r1 = r0.J3(r6, r4)
            java.util.concurrent.ConcurrentHashMap r0 = r0.f224762g
            java.lang.Object r4 = r0.get(r1)
            if (r4 != 0) goto L89
            g00.g r4 = new g00.g
            h00.b r5 = r10.f257214f
            r4.<init>(r5)
            java.lang.Object r0 = r0.putIfAbsent(r1, r4)
            if (r0 != 0) goto L88
            goto L89
        L88:
            r4 = r0
        L89:
            g00.g r4 = (g00.g) r4
            i00.a r10 = r10.f257211c
            boolean r0 = r4.f234502i
            if (r0 == 0) goto L98
            boolean r0 = r4.f234501h
            if (r0 == 0) goto L96
            goto L98
        L96:
            r2 = r3
            goto L9b
        L98:
            r4.a(r10)
        L9b:
            r3 = r2
        L9c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d00.e.Ma(h00.f):boolean");
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(f00.c.class);
        set.add(h.class);
    }
}
