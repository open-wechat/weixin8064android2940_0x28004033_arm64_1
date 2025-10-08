package ht1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f264782a = new k();

    /* renamed from: b, reason: collision with root package name */
    public static Integer f264783b = null;

    /* renamed from: c, reason: collision with root package name */
    public static String f264784c = null;

    /* renamed from: d, reason: collision with root package name */
    public static String f264785d = null;

    /* renamed from: e, reason: collision with root package name */
    public static Long f264786e = null;

    /* renamed from: f, reason: collision with root package name */
    public static Integer f264787f = null;

    /* renamed from: g, reason: collision with root package name */
    public static String f264788g = null;

    /* renamed from: h, reason: collision with root package name */
    public static String f264789h = null;

    /* renamed from: i, reason: collision with root package name */
    public static int f264790i = 1;

    public final void a(int i16, String str, String str2) {
        m2.j("MicroMsg.SpringEggRpt", "eggRpt: " + str + ", " + i16 + ", " + f264790i + ", " + str2, null);
        g0.INSTANCE.c(18914, str, f264783b, f264784c, f264785d, f264786e, f264787f, Integer.valueOf(i16), "", Integer.valueOf(f264790i), str2);
    }
}
