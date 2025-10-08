package i50;

import com.tencent.mm.plugin.report.kvdata.IMBehavior;
import com.tencent.mm.plugin.report.kvdata.IMBehaviorChattingOP;
import com.tencent.mm.storage.i8;

@cv4.b
/* loaded from: classes7.dex */
public class a extends bv4.w implements j50.v {
    public void aa(i8 i8Var) {
        com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
        if (hVar.b()) {
            hVar.c(i8Var, com.tencent.mm.modelstat.g.click, 0);
        }
    }

    public void da(i8 i8Var) {
        com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
        if (hVar.b()) {
            hVar.c(i8Var, com.tencent.mm.modelstat.g.fav, 0);
        }
    }

    public void fa(String str, boolean z16) {
        com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
        if (hVar.b() && hVar.a(str)) {
            IMBehavior iMBehavior = new IMBehavior();
            iMBehavior.opType = 1;
            IMBehaviorChattingOP iMBehaviorChattingOP = new IMBehaviorChattingOP();
            iMBehavior.chattingOp = iMBehaviorChattingOP;
            iMBehaviorChattingOP.changeSaveAddress = z16 ? 1 : 2;
            synchronized (hVar.f67381b) {
                hVar.f67380a.oplist_.add(iMBehavior);
            }
        }
    }

    public void ga(boolean z16, String str, boolean z17) throws IllegalAccessException, IllegalArgumentException {
        com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
        if (hVar.b()) {
            IMBehavior iMBehavior = new IMBehavior();
            iMBehavior.opType = 1;
            IMBehaviorChattingOP iMBehaviorChattingOP = new IMBehaviorChattingOP();
            iMBehavior.chattingOp = iMBehaviorChattingOP;
            iMBehaviorChattingOP.changeTop = z17 ? 1 : 2;
            if (z16) {
                hVar.d();
            }
            if (hVar.a(str)) {
                synchronized (hVar.f67381b) {
                    hVar.f67380a.oplist_.add(iMBehavior);
                }
                if (z16) {
                    hVar.d();
                }
            }
        }
    }

    public void ma(boolean z16, String str, boolean z17) throws IllegalAccessException, IllegalArgumentException {
        com.tencent.mm.modelstat.h.f67379f.g(z16, str, z17);
    }

    public void sa(i8 i8Var, boolean z16) {
        com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
        if (hVar.b() && i8Var.a3()) {
            hVar.c(i8Var, z16 ? com.tencent.mm.modelstat.g.translate : com.tencent.mm.modelstat.g.translateHidden, 0);
        }
    }
}
