package c44;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import l44.a0;

/* loaded from: classes7.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(int i16) {
        if (!((a0) n0.c(a0.class)).isTeenMode()) {
            return false;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                if ((i16 != 21 && i16 != 22 && i16 != 25) || ((a0) n0.c(a0.class)).X7() != 2) {
                    return false;
                }
            } else if (((a0) n0.c(a0.class)).D3() != 2) {
                return false;
            }
        } else if (((a0) n0.c(a0.class)).Ob() != 2) {
            return false;
        }
        return true;
    }

    public final boolean b(int i16) {
        boolean z16;
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_taskbar_disable_snapshot_show, "-1", true);
        m2.j("MicroMsg.TaskBarSectionViewModel", "block expt: " + strFa, null);
        try {
            o.d(strFa);
            Iterator it = wk5.n0.b0(strFa, new String[]{","}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                if (i16 == Integer.parseInt((String) it.next())) {
                    z16 = true;
                    break;
                }
            }
        } catch (Throwable th6) {
            m2.j("MicroMsg.TaskBarSectionViewModel", StateEvent.ProcessResult.FAILED, th6);
        }
        z16 = false;
        if (!z16) {
            if (i16 == 2 || i16 == 3 || i16 == 4) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_taskbar_disable_other_type_show, "-1", true);
        try {
            o.d(strFa);
            Iterator it = wk5.n0.b0(strFa, new String[]{","}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
        } catch (Throwable th6) {
            m2.j("MicroMsg.TaskBarSectionViewModel", StateEvent.ProcessResult.FAILED, th6);
        }
        m2.j("MicroMsg.TaskBarSectionViewModel", "block expt: " + strFa, null);
        return arrayList;
    }
}
