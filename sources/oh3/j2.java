package oh3;

import android.os.SystemClock;
import android.util.SparseArray;
import com.tencent.mm.storage.i8;
import gl.l9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mh3.b0 f319719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f319720e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t2 f319721f;

    public j2(t2 t2Var, mh3.b0 b0Var, boolean z16) {
        this.f319721f = t2Var;
        this.f319719d = b0Var;
        this.f319720e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        LinkedList linkedList;
        LinkedList linkedList2;
        t2 t2Var = this.f319721f;
        mh3.b0 b0Var = this.f319719d;
        if (b0Var != null) {
            if (((s2) t2Var.f319838g.get(b0Var.field_localId)) == null) {
                t2Var.f319838g.put(b0Var.field_localId, new s2(null));
            }
            LinkedList linkedList3 = t2Var.f319839h;
            if (!linkedList3.contains(b0Var)) {
                linkedList3.add(b0Var);
            }
        }
        if (t2Var.f319835d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "summerrecord is working, return lastWorkType:%s", Integer.valueOf(t2Var.f319836e));
            return;
        }
        LinkedList linkedList4 = t2Var.f319839h;
        boolean zIsEmpty = linkedList4.isEmpty();
        SparseArray sparseArray = t2Var.f319838g;
        if (zIsEmpty) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgSendService", "summerrecord jobs list size is 0", null);
            c2 c2Var = (c2) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma();
            c2Var.getClass();
            lt4.d0 d0VarI = l9.f250812r.i();
            d0VarI.f300465d = l9.f250814t.q(1);
            Iterator it = ((ArrayList) d0VarI.a().k(c2Var.f319639d, mh3.b0.class)).iterator();
            while (it.hasNext()) {
                mh3.b0 b0Var2 = (mh3.b0) it.next();
                i8 i8VarCh = sn0.g0.ch(b0Var2.field_toUser, b0Var2.field_msgId);
                if (i8VarCh == null || i8VarCh.getType() != 49) {
                    linkedList = linkedList4;
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgSendService", "summerrecord record msg not exist, delete record info, localid[%d], msgid[%d]", Integer.valueOf(b0Var2.field_localId), Long.valueOf(b0Var2.field_msgId));
                    ((c2) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma()).x0(b0Var2.field_localId);
                } else {
                    s2 s2Var = (s2) sparseArray.get(b0Var2.field_localId);
                    if (s2Var != null) {
                        if (s2Var.f319826b < 0) {
                            linkedList2 = linkedList4;
                            if (SystemClock.elapsedRealtime() - s2Var.f319825a < 86400000) {
                                linkedList = linkedList2;
                            }
                        } else {
                            linkedList2 = linkedList4;
                        }
                        if (s2Var.f319826b < 0) {
                            s2Var.f319826b = 3;
                        }
                    } else {
                        linkedList2 = linkedList4;
                        sparseArray.put(b0Var2.field_localId, new s2(null));
                    }
                    linkedList = linkedList2;
                    if (!linkedList.contains(b0Var2)) {
                        linkedList.add(b0Var2);
                    }
                }
                linkedList4 = linkedList;
            }
        }
        LinkedList linkedList5 = linkedList4;
        if (linkedList5.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgSendService", "try to do job, but job list size is empty, return", null);
            linkedList5.clear();
            sparseArray.clear();
            t2Var.f319835d = false;
            return;
        }
        mh3.b0 b0Var3 = (mh3.b0) linkedList5.removeFirst();
        s2 s2Var2 = (s2) sparseArray.get(b0Var3.field_localId);
        if (s2Var2 == null) {
            s2Var2 = new s2(null);
            sparseArray.put(b0Var3.field_localId, s2Var2);
        }
        int i16 = s2Var2.f319826b - 1;
        s2Var2.f319826b = i16;
        if (i16 >= 0) {
            s2Var2.f319825a = SystemClock.elapsedRealtime();
            z16 = true;
        } else if (86400000 > SystemClock.elapsedRealtime() - s2Var2.f319825a) {
            z16 = false;
        } else {
            s2Var2.f319826b = 2;
            s2Var2.f319825a = SystemClock.elapsedRealtime();
            z16 = true;
        }
        if (!z16) {
            t2Var.f(null, false);
            return;
        }
        t2Var.f319835d = true;
        int i17 = b0Var3.field_type;
        t2Var.f319836e = i17;
        if (i17 == 0) {
            ot4.d.b(new r2(t2Var, b0Var3, this.f319720e), "RecordMsgSendService_normalDataCopy");
            return;
        }
        if (i17 == 1) {
            ot4.d.b(new o2(t2Var, b0Var3), "RecordMsgSendService_favDataCopy");
            return;
        }
        if (i17 == 2) {
            ot4.d.b(new k2(t2Var, b0Var3), "RecordMsgSendService_chatDataCopy");
        } else if (i17 != 3) {
            t2Var.f319835d = false;
        } else {
            ot4.d.b(new m2(t2Var, b0Var3), "RecordMsgSendService_chatDataDownLoad");
        }
    }

    public String toString() {
        return super.toString() + "|run";
    }
}
