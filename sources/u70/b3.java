package u70;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkCount;
import com.tencent.mm.repairer.config.remark.system_tip.RepairerConfigRecommendRemarkSysTipClear;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.g9;
import r53.i3;

/* loaded from: classes.dex */
public final class b3 {

    /* renamed from: a, reason: collision with root package name */
    public static final b3 f370437a = new b3();

    public final i8 a(String str) {
        Cursor cursorA;
        m2 m2Var = m2.f370542a;
        long jB = m2Var.b(str);
        long jA = m2Var.a() + jB;
        int iC = qy1.d.g().c(new RepairerConfigRecommendRemarkCount()) * 2;
        k8 k8VarKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka();
        k8VarKa.getClass();
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getLimitNonSys fail, argument is invalid", null);
            cursorA = null;
        } else {
            cursorA = k8VarKa.f183579r.a("select * from " + k8VarKa.ya(str) + " where" + k8VarKa.Ba(str) + "AND type IN (10000,10002,570425393,64,855638065,889192497,922746929,268445456,1077936177,603979825) AND createTime <= " + jA + " AND createTime > " + jB + " order by createTime ASC limit " + iC, null, 2);
        }
        while (cursorA.moveToNext()) {
            try {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorA);
                if (i8Var.U2()) {
                    ai5.b.a(cursorA, null);
                    return i8Var;
                }
            } finally {
            }
        }
        ai5.b.a(cursorA, null);
        return null;
    }

    public final void b(String talker, boolean z16) {
        i8 i8VarA;
        kotlin.jvm.internal.o.g(talker, "talker");
        if ((z16 || v55.c1.f378898a.g(new RepairerConfigRecommendRemarkSysTipClear()) == 1) && (i8VarA = a(talker)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkSysTipHelper", "remove sys tip, talker: " + talker + ", msgId: " + i8VarA.getMsgId() + ", createdTime: " + i8VarA.getCreateTime(), null);
            g9.f(i8VarA.getMsgId(), talker);
        }
    }
}
