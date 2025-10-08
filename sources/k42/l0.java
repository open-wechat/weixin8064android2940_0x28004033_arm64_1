package k42;

import android.database.Cursor;
import android.os.SystemClock;
import android.util.LongSparseArray;
import com.tencent.mm.plugin.finder.storage.m30;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ao2;
import wq4.ly0;
import wq4.ms0;
import wq4.nz5;

/* loaded from: classes2.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ms0 f286212d;

    /* renamed from: e */
    public final /* synthetic */ m0 f286213e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(ms0 ms0Var, m0 m0Var) {
        super(0);
        this.f286212d = ms0Var;
        this.f286213e = m0Var;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        ly0 ly0Var;
        LinkedList list;
        ao2 ao2Var = new ao2();
        com.tencent.mm.protobuf.g byteString = this.f286212d.getByteString(1);
        if (byteString != null) {
            ao2Var.parseFrom(byteString.g());
            LinkedList list2 = ao2Var.getList(0);
            kotlin.jvm.internal.o.f(list2, "getObject(...)");
            if (true ^ list2.isEmpty()) {
                this.f286213e.getClass();
                m2.j("Finder.SyncHandler", "sync spam obj %s", Integer.valueOf(ao2Var.getList(0).size()));
                dl2.s sVar = dl2.t.f214868a;
                LinkedList list3 = ao2Var.getList(0);
                kotlin.jvm.internal.o.f(list3, "getObject(...)");
                ArrayList arrayList = new ArrayList(ph5.d0.q(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((nz5) it.next()).getLong(0)));
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                m30 m30VarJd = ((w6) bv4.n0.c(w6.class)).jd();
                m30VarJd.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                cl2.d0 d0Var = cl2.e0.f24667a;
                ph5.n0.O0(arrayList);
                for (Integer num : cl2.e0.f24669c) {
                    int iIntValue = num.intValue();
                    cl2.d0 d0Var2 = cl2.e0.f24667a;
                    d0Var2.l(iIntValue);
                    LinkedList list4 = cl2.e0.f24671e.a(iIntValue).f24663c.getList(0);
                    if (list4 != null && (ly0Var = (ly0) ph5.n0.Y(list4, 0)) != null && (list = ly0Var.getList(0)) != null) {
                        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                        ah0.v.c0(list, new cl2.u(arrayList, c0Var));
                        if (c0Var.f292771d) {
                            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                            d0Var2.b(cl2.e0.f24671e.a(iIntValue));
                        }
                    }
                }
                LongSparseArray longSparseArray = new LongSparseArray();
                ht4.i0 i0Var = m30VarJd.f120019f;
                Cursor cursorA = i0Var.a("SELECT id, createTime from FinderFeedItem ORDER BY createTime DESC LIMIT 100", null, 2);
                try {
                    if (cursorA.moveToFirst()) {
                        while (!cursorA.isAfterLast()) {
                            long j16 = cursorA.getLong(0);
                            if (j16 != 0) {
                                longSparseArray.put(j16, Long.valueOf(j16));
                            }
                            cursorA.moveToNext();
                        }
                    }
                    ai5.b.a(cursorA, null);
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        long jLongValue = ((Number) it5.next()).longValue();
                        cl2.k.f24702a.l(jLongValue);
                        if (longSparseArray.indexOfKey(jLongValue) >= 0) {
                            i0Var.delete(d4.TABLE_NAME, "id=?", new String[]{"" + jLongValue});
                        }
                    }
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.j("Finder.FinderFeedStorage", "[deleteByGroupId] size=" + arrayList.size() + " COST=" + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms", null);
                    dl2.s sVar2 = dl2.t.f214868a;
                    m2.j("Finder.FinderFeedLogic", "delete feed size=$" + arrayList.size() + " cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                } finally {
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
