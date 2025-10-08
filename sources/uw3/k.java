package uw3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.w1;
import wq4.dm3;
import wq4.hw5;
import wq4.hx5;
import wq4.r84;
import yy0.j1;

/* loaded from: classes4.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f376494a = new ThreadLocal();

    public static boolean a(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
        boolean zB = b(snsInfo, s5.e(snsInfo));
        SnsMethodCalculate.markEndTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
        return zB;
    }

    public static boolean b(SnsInfo snsInfo, SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            return true;
        }
        r84 postInfo = snsInfo.getPostInfo();
        if (snsInfo.getTypeFlag() != 21) {
            SnsMethodCalculate.markEndTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            return true;
        }
        if (postInfo.D == 1) {
            SnsMethodCalculate.markEndTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            return true;
        }
        if (w1.s().equals(snsInfo.getUserName())) {
            SnsMethodCalculate.markEndTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            return true;
        }
        hx5 hx5Var = snsObject.SnsRedEnvelops;
        if (hx5Var != null) {
            LinkedList linkedList = hx5Var.f401133e;
            if (linkedList == null || linkedList.size() == 0) {
                SnsMethodCalculate.markEndTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
                return false;
            }
            String strS = w1.s();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                if (strS.equals(((hw5) it.next()).f401112d)) {
                    SnsMethodCalculate.markEndTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
                    return true;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
        return false;
    }

    public static boolean c(String str) {
        SnsMethodCalculate.markStartTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
        SnsInfo snsInfoJ1 = l4.ic().J1(str);
        boolean zB = b(snsInfoJ1, s5.e(snsInfoJ1));
        SnsMethodCalculate.markEndTimeMs("canISeePhoto", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
        return zB;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int d(com.tencent.mm.plugin.sns.storage.SnsInfo r4) {
        /*
            java.lang.String r0 = "getTotalCount"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            if (r4 != 0) goto L11
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            goto L33
        L11:
            com.tencent.mm.protocal.protobuf.SnsObject r4 = com.tencent.mm.plugin.sns.model.s5.e(r4)
            if (r4 != 0) goto L1b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            goto L33
        L1b:
            wq4.hx5 r4 = r4.SnsRedEnvelops
            if (r4 == 0) goto L30
            java.util.LinkedList r4 = r4.f401133e
            int r3 = r4.size()
            if (r3 != 0) goto L28
            goto L30
        L28:
            int r2 = r4.size()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            goto L33
        L30:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
        L33:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uw3.k.d(com.tencent.mm.plugin.sns.storage.SnsInfo):int");
    }

    public static long e(SnsInfo snsInfo, SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
        long j16 = 0;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            return 0L;
        }
        if (snsObject == null) {
            snsObject = s5.e(snsInfo);
        }
        if (snsObject == null) {
            SnsMethodCalculate.markEndTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            return 0L;
        }
        hx5 hx5Var = snsObject.SnsRedEnvelops;
        if (hx5Var == null) {
            SnsMethodCalculate.markEndTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            return 0L;
        }
        LinkedList<hw5> linkedList = hx5Var.f401133e;
        if (linkedList == null) {
            SnsMethodCalculate.markEndTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            return 0L;
        }
        String str = snsInfo.contentByteMd5;
        if (x8.K0(str)) {
            str = rj.k.g(snsInfo.field_content) + rj.k.g(snsInfo.field_attrBuf);
        }
        ThreadLocal threadLocal = f376494a;
        HashMap map = (HashMap) threadLocal.get();
        if (map != null && map.containsKey(str)) {
            long jLongValue = ((Long) map.get(str)).longValue();
            SnsMethodCalculate.markEndTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            return jLongValue;
        }
        for (hw5 hw5Var : linkedList) {
            dm3 dm3Var = new dm3();
            try {
                dm3Var.parseFrom(j1.d(hw5Var.f401114f));
            } catch (Exception e16) {
                m2.e("MicrMsg.SnsLuckyUtil", e16.getMessage() + "hbBuffer is error", null);
            }
            j16 += dm3Var.f397436d;
        }
        if (map == null) {
            map = new HashMap();
        }
        map.put(str, Long.valueOf(j16));
        threadLocal.set(map);
        SnsMethodCalculate.markEndTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
        return j16;
    }
}
