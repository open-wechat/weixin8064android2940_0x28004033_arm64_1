package i13;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f266230a = new k();

    /* renamed from: b, reason: collision with root package name */
    public static String f266231b = "";

    /* renamed from: c, reason: collision with root package name */
    public static int f266232c;

    /* renamed from: d, reason: collision with root package name */
    public static int f266233d;

    /* renamed from: e, reason: collision with root package name */
    public static int f266234e;

    public final void a(int i16) {
        String str = f266231b;
        if (str == null || str.length() == 0) {
            f266231b = UUID.randomUUID().toString();
        }
        m2.j("MicroMsg.LuckyMoneyPrepareActionReport", "reportData\uff1auuid %s, source_way:%s target_type:%s hb_mode :%s action\uff1a%s", f266231b, Integer.valueOf(f266232c), Integer.valueOf(f266233d), Integer.valueOf(f266234e), Integer.valueOf(i16));
        g0.INSTANCE.c(28838, f266231b, Integer.valueOf(f266232c), Integer.valueOf(f266233d), Integer.valueOf(f266234e), Integer.valueOf(i16));
    }
}
