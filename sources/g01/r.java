package g01;

import com.tencent.mm.plugin.account.security.ui.MySafeDeviceListUI;
import java.util.Comparator;

/* loaded from: classes10.dex */
public class r implements Comparator {
    public r(MySafeDeviceListUI mySafeDeviceListUI) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((d01.h) obj).field_createtime;
        long j17 = ((d01.h) obj2).field_createtime;
        if (j16 - j17 > 0) {
            return -1;
        }
        return j16 == j17 ? 0 : 1;
    }
}
