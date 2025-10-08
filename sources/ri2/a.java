package ri2;

import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import oh5.x;
import ph5.n0;
import wk5.i0;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a */
    public static final a f346303a = new a();

    /* renamed from: b */
    public static int f346304b = 0;

    /* renamed from: c */
    public static long f346305c = 0;

    /* renamed from: d */
    public static long f346306d = 0;

    /* renamed from: e */
    public static String f346307e = "";

    /* renamed from: f */
    public static int f346308f;

    /* renamed from: g */
    public static int f346309g;

    /* renamed from: h */
    public static boolean f346310h;

    /* renamed from: i */
    public static boolean f346311i;

    public static /* synthetic */ void d(a aVar, boolean z16, boolean z17, long j16, boolean z18, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            z18 = false;
        }
        aVar.c(z16, z17, j16, z18);
    }

    public final boolean a() {
        int i16 = f346309g - 1;
        f346309g = i16;
        if (i16 > 0) {
            return false;
        }
        f346309g = 0;
        if ((f346304b & 1) != 0) {
            d(this, true, true, f346306d, false, 8, null);
        } else {
            d(this, false, false, 0L, false, 8, null);
        }
        return true;
    }

    public final void b(boolean z16, boolean z17) {
        int i16 = f346304b;
        int i17 = z16 ? i16 | 4 : i16 & (-5);
        f346304b = i17;
        long j16 = f346305c;
        if (!z16) {
            f346305c = 0L;
        }
        if (i16 == i17 && j16 == f346305c && !z17) {
            return;
        }
        e();
    }

    public final void c(boolean z16, boolean z17, long j16, boolean z18) {
        long j17 = f346306d;
        int i16 = f346304b;
        if (z16) {
            f346306d = j16;
            int i17 = z17 ? i16 | 1 : i16 | 2;
            f346304b = i17;
            if (z17 && f346309g <= 0) {
                f346304b = i17 & (-3);
            }
        } else {
            f346306d = 0L;
            f346304b = (i16 & 4) != 0 ? 4 : 0;
        }
        if (i16 == f346304b && j17 == f346306d && !z18) {
            return;
        }
        e();
    }

    public final void e() {
        String str;
        if (f346304b > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("\"userType\":" + f346304b);
            if (f346305c != 0) {
                arrayList.add("\"feedID\":" + ((Object) x.a(f346305c)));
            }
            if (f346306d != 0) {
                arrayList.add("\"liveID\":" + ((Object) x.a(f346306d)));
            }
            if (f346310h) {
                arrayList.add("\"isFloat\":4");
            } else if (f346311i) {
                arrayList.add("\"isFloat\":2");
            }
            str = "{" + n0.e0(arrayList, ",", null, null, 0, null, null, 62, null) + '}';
        } else {
            str = "";
        }
        f346307e = str;
        m2.j("FinderCrash", "json=" + f346307e, null);
        MMCrashReportContents.Y.e(f346307e);
        MMBugReportContents.f50582k.f50787p.e(f346307e);
        i0.s(f346307e, ',', ';', false, 4, null);
    }
}
