package com.tencent.mm.storage;

import android.database.Cursor;
import com.tencent.wcdb.core.Database;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ec;

/* loaded from: classes4.dex */
public class q extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f183690e = {ht4.l0.getCreateSQLs(p.f183672r, "BackupTempMoveTime")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f183691d;

    public q(xu4.a0 a0Var) {
        super(a0Var, p.f183672r, "BackupTempMoveTime", null);
        this.f183691d = a0Var;
    }

    @Override // ht4.l0
    public boolean update(long j16, ht4.f0 f0Var) {
        return super.update(j16, (p) f0Var);
    }

    public void x0(LinkedList linkedList, LinkedList linkedList2, LinkedList linkedList3, LinkedList linkedList4) {
        Iterator it;
        Iterator it5;
        boolean z16;
        LinkedList linkedList5;
        if (getCount() <= 0) {
            linkedList3.addAll(linkedList);
            linkedList4.addAll(linkedList2);
            return;
        }
        Iterator it6 = linkedList2.iterator();
        Iterator it7 = linkedList.iterator();
        while (it7.hasNext()) {
            String str = (String) it7.next();
            if (it6.hasNext()) {
                long jLongValue = ((Long) it6.next()).longValue();
                if (!it6.hasNext()) {
                    break;
                }
                long jLongValue2 = ((Long) it6.next()).longValue();
                if (jLongValue2 == 0) {
                    jLongValue2 = Database.DictDefaultMatchValue;
                }
                LinkedList linkedList6 = new LinkedList();
                int i16 = 0;
                Cursor cursorA = ((xu4.a0) this.f183691d).a("SELECT * FROM BackupTempMoveTime WHERE sessionName = \"" + str + "\" ", null, 0);
                if (cursorA == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BackupTempMoveTimeStorage", "getTempMoveTimeBySession failed, sessionName:%s ", str);
                    it = it7;
                    it5 = it6;
                    linkedList6 = null;
                } else {
                    while (cursorA.moveToNext()) {
                        p pVar = new p();
                        pVar.convertFrom(cursorA);
                        ec ecVar = new ec();
                        ecVar.f398098d = pVar.field_startTime;
                        ecVar.f398099e = pVar.field_endTime;
                        linkedList6.add(ecVar);
                        it7 = it7;
                        it6 = it6;
                    }
                    it = it7;
                    it5 = it6;
                    cursorA.close();
                }
                if (linkedList6 == null || linkedList6.size() <= 0 || jLongValue2 < ((ec) linkedList6.getFirst()).f398098d || jLongValue > ((ec) linkedList6.getLast()).f398099e) {
                    linkedList3.add(str);
                    linkedList4.add(Long.valueOf(jLongValue));
                    linkedList4.add(Long.valueOf(jLongValue2));
                } else {
                    boolean z17 = false;
                    while (true) {
                        z16 = true;
                        if (i16 >= linkedList6.size() || jLongValue > jLongValue2) {
                            break;
                        }
                        ec ecVar2 = (ec) linkedList6.get(i16);
                        long j16 = ecVar2.f398099e;
                        if (jLongValue > j16) {
                            linkedList5 = linkedList6;
                        } else {
                            linkedList5 = linkedList6;
                            if (jLongValue < ecVar2.f398098d) {
                                linkedList3.add(str);
                                linkedList4.add(Long.valueOf(jLongValue));
                                long j17 = ecVar2.f398098d;
                                if (jLongValue2 < j17) {
                                    linkedList4.add(Long.valueOf(jLongValue2));
                                    jLongValue = ecVar2.f398098d;
                                    z17 = true;
                                    break;
                                } else {
                                    linkedList4.add(Long.valueOf(j17));
                                    jLongValue = ecVar2.f398099e;
                                    z17 = true;
                                }
                            } else {
                                jLongValue = j16;
                            }
                        }
                        i16++;
                        linkedList6 = linkedList5;
                    }
                    if (jLongValue <= jLongValue2) {
                        linkedList3.add(str);
                        linkedList4.add(Long.valueOf(jLongValue));
                        linkedList4.add(Long.valueOf(jLongValue2));
                    } else {
                        z16 = z17;
                    }
                    if (!z16) {
                        linkedList3.add(str);
                        linkedList4.add(Long.valueOf(jLongValue));
                        linkedList4.add(Long.valueOf(jLongValue2));
                    }
                }
            } else {
                it = it7;
                it5 = it6;
            }
            it7 = it;
            it6 = it5;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupTempMoveTimeStorage", "getSessionRequestTimeInteval, resultSession size:%s, resultTimeInterval:%s", Integer.valueOf(linkedList3.size()), Integer.valueOf(linkedList4.size()));
    }
}
