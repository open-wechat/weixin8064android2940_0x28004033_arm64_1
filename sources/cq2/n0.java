package cq2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.y2;

/* loaded from: classes10.dex */
public abstract class n0 {

    /* renamed from: a */
    public static boolean f205341a;

    public static final String a(Context context) {
        return context.getApplicationContext().getFilesDir().getAbsolutePath() + "/b7c9a7fd-851e-7761-07df-8ab7c0b02787.sec";
    }

    public static String b() {
        return z2.a(z2.a(com.tencent.mm.wallet_core.ui.r1.F()) + z2.b(vn.w0.k().getBytes()));
    }

    public static boolean c() {
        return ((dq2.o) rg0.j1.s(dq2.o.class)).H7();
    }

    public static boolean d() {
        rg0.j1.i();
        Object objM = rg0.j1.u().d().m(y2.USERINFO_FINGER_PRINT_IS_SO_LOAD_SUCCESS_BOOLEAN_SYNC, Boolean.FALSE);
        if (objM != null) {
            return ((Boolean) objM).booleanValue();
        }
        return false;
    }

    public static void e(boolean z16) {
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_FINGER_PRINT_IS_SO_LOAD_SUCCESS_BOOLEAN_SYNC, Boolean.valueOf(z16));
    }
}
