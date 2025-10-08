package cq2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;

/* loaded from: classes8.dex */
public abstract class m0 {
    public static boolean a() {
        rg0.j1.i();
        Object objM = rg0.j1.u().d().m(y2.USERINFO_FINGER_PRINT_IS_OPEN_BOOLEAN_SYNC, Boolean.FALSE);
        if (objM != null) {
            return ((Boolean) objM).booleanValue();
        }
        return false;
    }

    public static void b(boolean z16) {
        m2.j("MicroMsg.FingerPrintSwitch", "set is open fp: %s", Boolean.valueOf(z16));
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_FINGER_PRINT_IS_OPEN_BOOLEAN_SYNC, Boolean.valueOf(z16));
    }

    public static void c(boolean z16) {
        m2.j("MicroMsg.FingerPrintSwitch", "set is open faceid: %s", Boolean.valueOf(z16));
        rg0.j1.u().d().x(y2.USERINFO_FACE_ID_IS_OPEN_BOOLEAN_SYNC, Boolean.valueOf(z16));
    }
}
