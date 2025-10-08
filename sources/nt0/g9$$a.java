package nt0;

import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final /* synthetic */ class g9$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o7 f314233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f314234e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f314235f;

    public /* synthetic */ g9$$a(o7 o7Var, long j16, CancellationSignal cancellationSignal) {
        this.f314233d = o7Var;
        this.f314234e = j16;
        this.f314235f = cancellationSignal;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        o7 o7Var = this.f314233d;
        long j16 = this.f314234e;
        CancellationSignal cancellationSignal = this.f314235f;
        ql3.f.INSTANCE.idkeyStat(1333L, 0L, 1L, true);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().l();
        com.tencent.mm.storage.k8 k8VarKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka();
        k8VarKa.getClass();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorRawQueryWithFactory = k8VarKa.f183579r.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT DISTINCT talker FROM message", null, StateEvent.Name.MESSAGE);
            while (cursorRawQueryWithFactory.moveToNext()) {
                try {
                    arrayList.add(cursorRawQueryWithFactory.getString(0));
                } finally {
                }
            }
            cursorRawQueryWithFactory.close();
        } catch (RuntimeException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgInfoStorage", e16, "Cannot get all talkers", new Object[0]);
        }
        ((ho1.f0) ((p7) bv4.n0.c(p7.class))).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ho1.x xVar = new ho1.x(arrayList.size(), o7Var, true);
        vl1.x xVar2 = vl1.x.f384279a;
        vl1.x.f384288j = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Scan WxFileIndex for message delete", null);
        try {
            xVar2.w(true, cancellationSignal);
            xVar2.r(null, cancellationSignal);
        } catch (OperationCanceledException unused) {
        }
        ds1.b.b(true);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(((rd5.t0) rd5.t0.f344539d).a(io1.n0.b(arrayList, null, Long.MIN_VALUE, j16, false, xVar, cancellationSignal)));
        arrayList2.add(((rd5.t0) rd5.t0.f344539d).a(new ho1.b0(arrayList, xVar, Long.MIN_VALUE, j16, cancellationSignal)));
        arrayList2.add(((rd5.t0) rd5.t0.f344539d).a(new ho1.c0(arrayList, cancellationSignal, xVar)));
        arrayList2.add(((rd5.t0) rd5.t0.f344539d).a(new ho1.d0(arrayList, xVar)));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((de5.c) it.next()).get();
        }
        vl1.x xVar3 = vl1.x.f384279a;
        vl1.x.f384288j = true;
        vl1.x.q(15, System.currentTimeMillis() - jCurrentTimeMillis, Long.valueOf(xVar.f263759i), Long.valueOf(xVar.f263760m));
        boolean zIsCanceled = cancellationSignal != null ? cancellationSignal.isCanceled() : false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Done sync delete messages, time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", cancelled: " + zIsCanceled, null);
        if (o7Var != null) {
            o7Var.c(zIsCanceled);
        }
        ((com.tencent.mm.storage.b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma()).t0("", 0L);
    }
}
