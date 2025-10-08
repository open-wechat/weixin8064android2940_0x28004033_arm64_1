package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.wcdb.core.Database;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.kw2;
import wq4.s86;
import wq4.vk0;

/* loaded from: classes4.dex */
public abstract class f1 {
    public static long a(long j16) {
        SnsMethodCalculate.markStartTimeMs("UnsignedLongMinuOne", "com.tencent.mm.plugin.sns.model.FaultLogic");
        if (j16 == Long.MIN_VALUE) {
            SnsMethodCalculate.markEndTimeMs("UnsignedLongMinuOne", "com.tencent.mm.plugin.sns.model.FaultLogic");
            return Database.DictDefaultMatchValue;
        }
        long j17 = j16 - 1;
        SnsMethodCalculate.markEndTimeMs("UnsignedLongMinuOne", "com.tencent.mm.plugin.sns.model.FaultLogic");
        return j17;
    }

    public static long b(long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("compareUnsignedLong", "com.tencent.mm.plugin.sns.model.FaultLogic");
        if ((j16 <= 0 || j17 <= 0) && (j16 >= 0 || j17 >= 0)) {
            long j18 = j16 < 0 ? 1L : -1L;
            SnsMethodCalculate.markEndTimeMs("compareUnsignedLong", "com.tencent.mm.plugin.sns.model.FaultLogic");
            return j18;
        }
        long j19 = j16 - j17;
        SnsMethodCalculate.markEndTimeMs("compareUnsignedLong", "com.tencent.mm.plugin.sns.model.FaultLogic");
        return j19;
    }

    public static int c(long j16, long j17, String str) {
        SnsMethodCalculate.markStartTimeMs("getLastReqTimeByMinId", "com.tencent.mm.plugin.sns.model.FaultLogic");
        if (j16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FaultLogic", "minId == 0.", null);
            SnsMethodCalculate.markEndTimeMs("getLastReqTimeByMinId", "com.tencent.mm.plugin.sns.model.FaultLogic");
            return 0;
        }
        LinkedList linkedList = l4.hc().S0(str).f403509d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FaultLogic", "getLastReqTimeByMinId fault.count %s", Integer.valueOf(linkedList.size()));
        if (linkedList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("getLastReqTimeByMinId", "com.tencent.mm.plugin.sns.model.FaultLogic");
            return 0;
        }
        vk0 vk0Var = (vk0) linkedList.getFirst();
        if (b(vk0Var.f412592e, j16) > 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FaultLogic", "has a fault\uff0cminId:" + j17 + " fault.min:" + vk0Var.f412592e, null);
            SnsMethodCalculate.markEndTimeMs("getLastReqTimeByMinId", "com.tencent.mm.plugin.sns.model.FaultLogic");
            return 0;
        }
        if (j17 != 0 && b(vk0Var.f412591d, j17) < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FaultLogic", "has part of a fault, maxId:" + j17 + " fault.max:" + vk0Var.f412591d, null);
            SnsMethodCalculate.markEndTimeMs("getLastReqTimeByMinId", "com.tencent.mm.plugin.sns.model.FaultLogic");
            return 0;
        }
        LinkedList linkedList2 = vk0Var.f412593f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FaultLogic", "getLastReqTimeByMinId segmentList %s", Integer.valueOf(linkedList2.size()));
        if (linkedList2.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("getLastReqTimeByMinId", "com.tencent.mm.plugin.sns.model.FaultLogic");
            return 0;
        }
        Iterator it = linkedList2.iterator();
        int i16 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            s86 s86Var = (s86) it.next();
            if (j17 == 0 || b(j17, s86Var.f409702e) >= 0) {
                int i17 = s86Var.f409703f;
                if (i17 < i16) {
                    i16 = i17;
                }
                if (b(j16, s86Var.f409702e) >= 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FaultLogic", "getLastReqTimeByMinId result %s", Integer.valueOf(i16));
                    int i18 = i16 == Integer.MAX_VALUE ? 0 : i16;
                    SnsMethodCalculate.markEndTimeMs("getLastReqTimeByMinId", "com.tencent.mm.plugin.sns.model.FaultLogic");
                    return i18;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FaultLogic", "should not to hear minId:" + j16, null);
        SnsMethodCalculate.markEndTimeMs("getLastReqTimeByMinId", "com.tencent.mm.plugin.sns.model.FaultLogic");
        return 0;
    }

    public static void d(String str, long j16, long j17, int i16) {
        long j18;
        LinkedList linkedList;
        String str2;
        Iterator it;
        LinkedList linkedList2;
        long j19;
        String str3 = "updateFault";
        SnsMethodCalculate.markStartTimeMs("updateFault", "com.tencent.mm.plugin.sns.model.FaultLogic");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FaultLogic", "updateFault userName:%s ", str);
        long j26 = 0;
        if (j17 == 0) {
            SnsMethodCalculate.markEndTimeMs("updateFault", "com.tencent.mm.plugin.sns.model.FaultLogic");
            return;
        }
        kw2 kw2VarS0 = l4.hc().S0(str);
        LinkedList linkedList3 = kw2VarS0.f403509d;
        if (j16 != 0) {
            j18 = j16;
        } else {
            if (linkedList3.isEmpty()) {
                SnsMethodCalculate.markEndTimeMs("updateFault", "com.tencent.mm.plugin.sns.model.FaultLogic");
                return;
            }
            j18 = ((vk0) kw2VarS0.f403509d.getFirst()).f412591d;
        }
        vk0 vk0Var = new vk0();
        vk0Var.f412591d = j18;
        vk0Var.f412592e = j17;
        s86 s86Var = new s86();
        s86Var.f409701d = j18;
        s86Var.f409702e = j17;
        s86Var.f409703f = i16;
        vk0Var.f412593f.add(s86Var);
        while (true) {
            boolean zIsEmpty = linkedList3.isEmpty();
            linkedList = kw2VarS0.f403509d;
            if (zIsEmpty) {
                str2 = str3;
                break;
            }
            vk0 vk0Var2 = (vk0) linkedList.getFirst();
            str2 = str3;
            if (b(vk0Var.f412592e, vk0Var2.f412591d) > j26) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FaultLogic", "has a fault: newerMin:" + vk0Var.f412592e + " fault.Max" + vk0Var2.f412591d, null);
                break;
            }
            linkedList.removeFirst();
            SnsMethodCalculate.markStartTimeMs("unionFault", "com.tencent.mm.plugin.sns.model.FaultLogic");
            vk0 vk0Var3 = new vk0();
            if (b(vk0Var2.f412591d, vk0Var.f412591d) > j26) {
                vk0Var3.f412591d = vk0Var2.f412591d;
            } else {
                vk0Var3.f412591d = vk0Var.f412591d;
            }
            if (b(vk0Var2.f412592e, vk0Var.f412592e) < j26) {
                vk0Var3.f412592e = vk0Var2.f412592e;
            } else {
                vk0Var3.f412592e = vk0Var.f412592e;
            }
            LinkedList linkedList4 = vk0Var2.f412593f;
            Iterator it5 = vk0Var.f412593f.iterator();
            while (it5.hasNext()) {
                s86 s86Var2 = (s86) it5.next();
                SnsMethodCalculate.markStartTimeMs("unionSegment", "com.tencent.mm.plugin.sns.model.FaultLogic");
                if (linkedList4.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FaultLogic", "fault's segments should not empty!!", null);
                    linkedList4.addFirst(s86Var2);
                    SnsMethodCalculate.markEndTimeMs("unionSegment", "com.tencent.mm.plugin.sns.model.FaultLogic");
                    it = it5;
                    linkedList2 = linkedList3;
                } else {
                    long j27 = s86Var2.f409702e;
                    SnsMethodCalculate.markStartTimeMs("getSmallerIndex", "com.tencent.mm.plugin.sns.model.FaultLogic");
                    int size = linkedList4.size() - 1;
                    while (true) {
                        if (size < 0) {
                            it = it5;
                            linkedList2 = linkedList3;
                            SnsMethodCalculate.markEndTimeMs("getSmallerIndex", "com.tencent.mm.plugin.sns.model.FaultLogic");
                            size = -1;
                            break;
                        }
                        it = it5;
                        linkedList2 = linkedList3;
                        if (b(j27, ((s86) linkedList4.get(size)).f409701d) <= 0) {
                            SnsMethodCalculate.markEndTimeMs("getSmallerIndex", "com.tencent.mm.plugin.sns.model.FaultLogic");
                            break;
                        } else {
                            size--;
                            it5 = it;
                            linkedList3 = linkedList2;
                        }
                    }
                    long j28 = s86Var2.f409701d;
                    SnsMethodCalculate.markStartTimeMs("getBiggerIndex", "com.tencent.mm.plugin.sns.model.FaultLogic");
                    int size2 = 0;
                    while (true) {
                        if (size2 >= linkedList4.size()) {
                            size2 = linkedList4.size();
                            SnsMethodCalculate.markEndTimeMs("getBiggerIndex", "com.tencent.mm.plugin.sns.model.FaultLogic");
                            break;
                        } else {
                            if (b(j28, ((s86) linkedList4.get(size2)).f409702e) >= 0) {
                                SnsMethodCalculate.markEndTimeMs("getBiggerIndex", "com.tencent.mm.plugin.sns.model.FaultLogic");
                                break;
                            }
                            size2++;
                        }
                    }
                    if (size == -1) {
                        linkedList4.addFirst(s86Var2);
                        SnsMethodCalculate.markEndTimeMs("unionSegment", "com.tencent.mm.plugin.sns.model.FaultLogic");
                    } else if (size2 == linkedList4.size()) {
                        linkedList4.addLast(s86Var2);
                        SnsMethodCalculate.markEndTimeMs("unionSegment", "com.tencent.mm.plugin.sns.model.FaultLogic");
                    } else {
                        s86 s86Var3 = (s86) linkedList4.get(size2);
                        if (b(s86Var2.f409701d, s86Var3.f409701d) < 0) {
                            s86 s86Var4 = new s86();
                            s86Var4.f409701d = s86Var3.f409701d;
                            long j29 = s86Var2.f409701d;
                            SnsMethodCalculate.markStartTimeMs("UnsingedLongAddOne", "com.tencent.mm.plugin.sns.model.FaultLogic");
                            if (j29 == Database.DictDefaultMatchValue) {
                                SnsMethodCalculate.markEndTimeMs("UnsingedLongAddOne", "com.tencent.mm.plugin.sns.model.FaultLogic");
                                j19 = Long.MIN_VALUE;
                            } else {
                                j19 = j29 + 1;
                                SnsMethodCalculate.markEndTimeMs("UnsingedLongAddOne", "com.tencent.mm.plugin.sns.model.FaultLogic");
                            }
                            s86Var4.f409702e = j19;
                            s86Var4.f409703f = s86Var3.f409703f;
                            linkedList4.add(size2, s86Var4);
                            size++;
                            size2++;
                        }
                        s86 s86Var5 = (s86) linkedList4.get(size);
                        if (b(s86Var2.f409702e, s86Var5.f409702e) > 0) {
                            s86 s86Var6 = new s86();
                            s86Var6.f409702e = s86Var5.f409702e;
                            s86Var6.f409701d = a(s86Var2.f409702e);
                            s86Var6.f409703f = s86Var5.f409703f;
                            linkedList4.add(size + 1, s86Var6);
                        }
                        while (size >= size2) {
                            linkedList4.remove(size);
                            size--;
                        }
                        linkedList4.add(size2, s86Var2);
                        SnsMethodCalculate.markStartTimeMs("checkLimitCount", "com.tencent.mm.plugin.sns.model.FaultLogic");
                        if (linkedList4.size() <= 100) {
                            SnsMethodCalculate.markEndTimeMs("checkLimitCount", "com.tencent.mm.plugin.sns.model.FaultLogic");
                        } else {
                            long j36 = ((s86) linkedList4.getLast()).f409702e;
                            long j37 = ((s86) linkedList4.getLast()).f409701d;
                            int i17 = ((s86) linkedList4.getLast()).f409703f;
                            while (linkedList4.size() >= 100) {
                                s86 s86Var7 = (s86) linkedList4.removeLast();
                                j37 = s86Var7.f409701d;
                                int i18 = s86Var7.f409703f;
                                if (i18 < i17) {
                                    i17 = i18;
                                }
                            }
                            s86 s86Var8 = new s86();
                            s86Var8.f409701d = j37;
                            s86Var8.f409702e = j36;
                            s86Var8.f409703f = i17;
                            linkedList4.addLast(s86Var8);
                            SnsMethodCalculate.markEndTimeMs("checkLimitCount", "com.tencent.mm.plugin.sns.model.FaultLogic");
                        }
                        SnsMethodCalculate.markEndTimeMs("unionSegment", "com.tencent.mm.plugin.sns.model.FaultLogic");
                    }
                }
                it5 = it;
                linkedList3 = linkedList2;
            }
            vk0Var3.f412593f = linkedList4;
            SnsMethodCalculate.markEndTimeMs("unionFault", "com.tencent.mm.plugin.sns.model.FaultLogic");
            vk0Var = vk0Var3;
            str3 = str2;
            linkedList3 = linkedList3;
            j26 = 0;
        }
        linkedList.addFirst(vk0Var);
        while (linkedList.size() > 100) {
            linkedList.removeLast();
        }
        if (linkedList.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FaultLogic", "min " + pw3.x0.t0(((vk0) linkedList.get(0)).f412592e) + " max " + pw3.x0.t0(((vk0) linkedList.get(0)).f412591d), null);
        }
        com.tencent.mm.plugin.sns.storage.y1 y1VarR0 = l4.hc().R0(str);
        try {
            y1VarR0.field_userName = str;
            y1VarR0.field_faultS = kw2VarS0.toByteArray();
            l4.hc().c2(y1VarR0);
        } catch (Exception unused) {
        }
        if (linkedList.size() > 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FaultLogic", "fault size : " + linkedList.size(), null);
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                vk0 vk0Var4 = (vk0) it6.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FaultLogic", "min - max " + pw3.x0.t0(vk0Var4.f412592e) + " " + pw3.x0.t0(vk0Var4.f412591d), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.model.FaultLogic");
    }
}
