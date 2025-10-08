package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes13.dex */
public abstract class o2 {
    public static long a() {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_MULTITALK_DISABLE_TIME_INT_SYNC;
        int iIntValue = ((Integer) r2VarD.m(y2Var, -1)).intValue();
        com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_MULTITALK_DISABLE_TIMESTAMP_LONG_SYNC;
        long jLongValue = ((Long) r2VarD2.m(y2Var2, -1L)).longValue();
        com.tencent.mm.storage.r2 r2VarD3 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var3 = com.tencent.mm.storage.y2.USERINFO_MULTITALK_CLEAR_DISABLE_TIMESTAMP_BOOLEAN_SYNC;
        boolean zO = r2VarD3.o(y2Var3, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkUtil", "checkMultiTalkAvailable, clear:%s, disableTime: %s, disableTimestamp: %s", Boolean.valueOf(zO), Integer.valueOf(iIntValue), Long.valueOf(jLongValue));
        if (zO || iIntValue <= 0 || jLongValue <= 0) {
            rg0.j1.u().d().x(y2Var, -1);
            rg0.j1.u().d().x(y2Var2, -1L);
            rg0.j1.u().d().x(y2Var3, Boolean.FALSE);
            return 0L;
        }
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        long j16 = iIntValue * 1000;
        if (jCurrentTimeMillis <= j16) {
            return j16 - jCurrentTimeMillis;
        }
        rg0.j1.u().d().x(y2Var, -1);
        rg0.j1.u().d().x(y2Var2, -1L);
        return 0L;
    }

    public static String b(MultiTalkGroup multiTalkGroup) {
        if (multiTalkGroup == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer("->[usernamelist]");
        List<MultiTalkGroupMember> list = multiTalkGroup.f67487i;
        if (list != null) {
            for (MultiTalkGroupMember multiTalkGroupMember : list) {
                stringBuffer.append(multiTalkGroupMember.f67488d + "|");
                stringBuffer.append(multiTalkGroupMember.f67490f + ", ");
            }
        }
        stringBuffer.append(" ->createname:" + multiTalkGroup.f67486h);
        stringBuffer.append(" ->talkgroupId:" + multiTalkGroup.f67482d);
        stringBuffer.append(" ->wxGroupId:" + multiTalkGroup.f67484f);
        return stringBuffer.toString();
    }

    public static n2 c() {
        return w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a) ? n2.WIFI : w4.q(com.tencent.mm.sdk.platformtools.a3.f181960a) ? n2._4G : (w4.p(com.tencent.mm.sdk.platformtools.a3.f181960a) || w4.o(com.tencent.mm.sdk.platformtools.a3.f181960a)) ? n2._3GOr_2G : n2.None;
    }

    public static String d(MultiTalkGroup multiTalkGroup) {
        String str = null;
        for (int i16 = 0; i16 < multiTalkGroup.f67487i.size(); i16++) {
            if (((MultiTalkGroupMember) multiTalkGroup.f67487i.get(i16)).f67488d.equals(nt0.w1.s())) {
                str = ((MultiTalkGroupMember) multiTalkGroup.f67487i.get(i16)).f67489e;
            }
        }
        return str;
    }

    public static String e(MultiTalkGroup multiTalkGroup) {
        if (multiTalkGroup == null) {
            return "";
        }
        String str = multiTalkGroup.f67482d;
        if (x8.K0(str)) {
            str = multiTalkGroup.f67483e;
        }
        return str == null ? "" : str;
    }

    public static boolean f(MultiTalkGroup multiTalkGroup) {
        if (multiTalkGroup == null) {
            return false;
        }
        boolean z16 = false;
        boolean z17 = false;
        for (MultiTalkGroupMember multiTalkGroupMember : multiTalkGroup.f67487i) {
            if (multiTalkGroupMember.f67488d.equals(nt0.w1.s())) {
                if (multiTalkGroupMember.f67490f != 10) {
                    continue;
                } else {
                    if (z17) {
                        return true;
                    }
                    z16 = true;
                }
            } else if (multiTalkGroupMember.f67490f != 10) {
                continue;
            } else {
                if (z16) {
                    return true;
                }
                z17 = true;
            }
        }
        return false;
    }

    public static boolean g(int i16) {
        return i16 == 2 || i16 == 3;
    }
}
