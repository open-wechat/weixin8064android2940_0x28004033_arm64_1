package sw1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import java.util.Map;
import oy1.e;
import ym5.l;

/* loaded from: classes8.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    public static int f359413b = 1000;

    /* renamed from: c, reason: collision with root package name */
    public static int f359414c = 30000;

    /* renamed from: d, reason: collision with root package name */
    public static int f359415d = 10000;

    /* renamed from: e, reason: collision with root package name */
    public static int f359416e = 4;

    /* renamed from: f, reason: collision with root package name */
    public static long f359417f = 60000;

    /* renamed from: a, reason: collision with root package name */
    public final Map f359418a;

    public b() {
        String strFa = ((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_edge_computing_threshold_controller, "", true);
        if (!l.e(strFa)) {
            String[] strArrSplit = strFa.split(";");
            if (strArrSplit.length > 0 && !l.e(strArrSplit[0])) {
                f359413b = x8.O(strArrSplit[0], 0);
            }
            if (strArrSplit.length > 1 && !l.e(strArrSplit[1])) {
                f359415d = x8.O(strArrSplit[1], 0);
            }
            if (strArrSplit.length > 2 && !l.e(strArrSplit[2])) {
                f359414c = x8.O(strArrSplit[2], 0);
            }
            if (strArrSplit.length > 3 && !l.e(strArrSplit[3])) {
                f359416e = x8.O(strArrSplit[3], 0);
            }
            if (strArrSplit.length > 4 && !l.e(strArrSplit[4])) {
                f359417f = x8.O(strArrSplit[4], 0);
            }
        }
        this.f359418a = new HashMap();
    }
}
