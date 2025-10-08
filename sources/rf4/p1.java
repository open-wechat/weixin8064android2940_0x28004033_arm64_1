package rf4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class p1 {

    /* renamed from: a, reason: collision with root package name */
    public static p1 f345096a;

    /* renamed from: b, reason: collision with root package name */
    public static ArrayList f345097b;

    public boolean a(i0 i0Var) {
        if (i0Var == null) {
            m2.e("MicroMsg.WalletPushNotifyManager", "hy: the callback for registering is null. register failed", null);
            return false;
        }
        if (f345097b == null) {
            f345097b = new ArrayList();
        }
        f345097b.add(i0Var);
        return true;
    }

    public boolean b(i0 i0Var) {
        ArrayList arrayList = f345097b;
        if (arrayList == null) {
            m2.e("MicroMsg.WalletPushNotifyManager", "hy: callback pool is null. release failed", null);
            return false;
        }
        arrayList.remove(i0Var);
        return true;
    }
}
