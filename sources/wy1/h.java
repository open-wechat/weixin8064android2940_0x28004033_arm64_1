package wy1;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.i8;
import nt0.b2;
import s53.a0;
import s53.d0;
import s53.e0;

/* loaded from: classes9.dex */
public class h implements a0 {
    @Override // s53.a0
    public void T0(e0 e0Var, d0 d0Var) {
        if (vs4.c.f385908d) {
            return;
        }
        if (e0Var == null || d0Var == null || d0Var.f351946c == null) {
            m2.e("MicroMsg.ExtOnMsgChanged", "onMsgChange, wrong args", null);
            return;
        }
        synchronized (uy1.k.ga()) {
            Cursor cursorRawQuery = uy1.k.sa().rawQuery("select * from OpenMsgListener where (status = ?) ", "1");
            if (cursorRawQuery == null) {
                m2.j("MicroMsg.ExtOnMsgChanged", "onMsgChange onNotifyChange getValidOpenMsgListener cu == null", null);
                return;
            }
            cursorRawQuery.getCount();
            if (cursorRawQuery.getCount() <= 0) {
                cursorRawQuery.close();
                m2.j("MicroMsg.ExtOnMsgChanged", "onMsgChange onNotifyChange cu.getCount() <= 0", null);
                return;
            }
            cursorRawQuery.close();
            for (int i16 = 0; i16 < d0Var.f351946c.size(); i16++) {
                i8 i8Var = (i8) d0Var.f351946c.get(i16);
                if (i8Var != null && i8Var.J0() == 0 && i8Var.S0() != 4 && i8Var.getType() != 9999 && i8Var.getType() != 10000 && !b2.S(i8Var.V0()) && !b2.O(i8Var.V0())) {
                    Integer num = (Integer) uy1.k.ga().f376864h.get(i8Var.V0());
                    if (num == null) {
                        uy1.k.ga().f376864h.put(i8Var.V0(), 1);
                    } else {
                        uy1.k.ga().f376864h.put(i8Var.V0(), Integer.valueOf(num.intValue() + 1));
                        num.intValue();
                    }
                }
            }
            if (uy1.k.ga().f376864h.size() > 0) {
                q3 q3Var = uy1.k.ga().f376866m;
                q3Var.removeMessages(0);
                q3Var.sendEmptyMessageDelayed(0, 1600L);
            } else {
                m2.j("MicroMsg.ExtOnMsgChanged", "notifyMsgUsers.size < 1", null);
            }
        }
    }
}
