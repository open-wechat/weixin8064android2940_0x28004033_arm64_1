package hz4;

import android.database.Cursor;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import nt0.kc;
import ph5.c0;
import ph5.p0;
import r53.i3;
import rd5.t0;
import sn0.f0;
import sn0.g0;
import ww.i1;
import ww.j1;
import xu4.a0;

/* loaded from: classes7.dex */
public final class j extends e {
    @Override // hz4.e, hy4.j
    public void c(MMChattingListView mMChattingListView, hy4.p pVar) {
        super.c(mMChattingListView, pVar);
        mMChattingListView.setIsTopShowAll(true);
        mMChattingListView.setIsBottomShowAll(true);
    }

    @Override // hz4.e
    public fz4.n d(hy4.m mVar, Bundle bundle, hy4.p pVar) {
        Objects.toString(mVar);
        ky4.b bVar = (ky4.b) ((oh5.n) this.f265891b.f315260h.f315285b).getValue();
        f0 f0Var = g0.U0;
        String string = bVar.getString(bVar.f25376d + 1);
        List listM = bVar.m();
        if (listM == null) {
            listM = p0.f327427d;
        }
        f0Var.getClass();
        g0 g0Var = (g0) n0.c(g0.class);
        Boolean bool = Boolean.TRUE;
        j1 j1Var = (j1) g0Var;
        j1Var.getClass();
        ArrayList arrayList = new ArrayList();
        Long l16 = (Long) ph5.n0.X(listM);
        if (l16 != null) {
            long jLongValue = l16.longValue();
            a0 a0Var = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().f183579r;
            String strSa = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().sa(jLongValue);
            StringBuilder sb6 = new StringBuilder();
            Iterator it = listM.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                Iterator it5 = it;
                long jLongValue2 = ((Number) next).longValue();
                if (i16 > 0) {
                    sb6.append(",");
                }
                sb6.append(jLongValue2);
                it = it5;
                i16 = i17;
            }
            Cursor cursorA = a0Var.a("select * from " + strSa + " where msgId IN (" + ((Object) sb6) + ") order by createTime ASC", null, 2);
            while (cursorA.moveToNext()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorA);
                arrayList.add(i8Var);
            }
            cursorA.close();
        }
        i8 i8Var2 = (i8) ph5.n0.X(arrayList);
        if (i8Var2 != null) {
            long msgId = i8Var2.getMsgId();
            if (kotlin.jvm.internal.o.b(bool, Boolean.FALSE)) {
                f0 f0Var2 = g0.U0;
                if (f0Var2.d() && i8Var2.getMsgId() > 0 && !kotlin.jvm.internal.o.b(i8Var2.V0(), string) && !kotlin.jvm.internal.o.b(string, "talker-ignore")) {
                    String strP = f0Var2.p(new Throwable());
                    m2.j("MicroMsg.MsgFeatureService", "found different msgId:" + msgId + ", createTime:" + i8Var2.getCreateTime() + " talker[" + i8Var2.V0() + " -> " + string + "], stack: " + strP, null);
                    ((t0) t0.f344539d).h(new i1(strP, j1Var, i8Var2, string), "msg_talker_error_report");
                }
            }
        }
        long jC = kc.c();
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            i8 i8Var3 = (i8) it6.next();
            if (i8Var3.J0() == 0) {
                i8Var3.g1(i8Var3.X1());
            }
            i8Var3.p1(1);
            i8Var3.h1(jC);
            jC++;
        }
        return new k(bVar, arrayList);
    }
}
