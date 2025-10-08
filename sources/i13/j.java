package i13;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class j {

    /* renamed from: a */
    public static final j f266223a = new j();

    /* renamed from: b */
    public static String f266224b = "";

    /* renamed from: c */
    public static int f266225c = 0;

    /* renamed from: d */
    public static String f266226d = "";

    /* renamed from: e */
    public static String f266227e = "";

    /* renamed from: f */
    public static int f266228f;

    /* renamed from: g */
    public static int f266229g;

    public final void a(int i16) {
        m2.j("MicroMsg.LuckyMoneyMsgActionReport", "reportData\uff1aorder_id %s, send_recv: %s  hb_scene:%s cover_id:%s has_open :%s is_valid\uff1a%s action\uff1a%s", f266224b, Integer.valueOf(f266225c), f266226d, f266227e, Integer.valueOf(f266228f), Integer.valueOf(f266229g), Integer.valueOf(i16));
        g0.INSTANCE.c(28839, f266224b, Integer.valueOf(f266225c), f266226d, f266227e, Integer.valueOf(f266228f), Integer.valueOf(f266229g), Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis()));
    }
}
