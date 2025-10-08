package mp3;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FindMoreManageReportStruct;
import g12.h;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: b */
    public static String f306140b = "";

    /* renamed from: c */
    public static boolean f306141c = true;

    /* renamed from: d */
    public static String f306142d = "";

    /* renamed from: a */
    public static final b f306139a = new b();

    /* renamed from: e */
    public static final Set f306143e = new LinkedHashSet();

    /* renamed from: f */
    public static final Set f306144f = new LinkedHashSet();

    /* renamed from: g */
    public static final Map f306145g = c1.j(new l("settings_sns_switch", 0L), new l("settings_scan_switch", 1L), new l("settings_shake_switch", 2L), new l("settings_search_switch", 3L), new l("settings_nearby_switch", 4L), new l("settings_shopping_switch", 6L), new l("settings_game_switch", 7L), new l("settings_miniprogram_switch", 8L), new l("settings_wechatout_switch", 9L), new l("settings_look_switch", 10L), new l("settings_finder_switch", 11L), new l("settings_nearby_live_friend_switch", 12L), new l("settings_ting_switch", 14L), new l("settings_ignore", 0L));

    public final long a(String str) {
        if (o.b(str, ((h) ((op2.e) n0.c(op2.e.class))).aa())) {
            return 13L;
        }
        Long l16 = (Long) f306145g.get(str);
        if (l16 != null) {
            return l16.longValue();
        }
        return 9999L;
    }

    public final void b(long j16, long j17, long j18) {
        FindMoreManageReportStruct findMoreManageReportStruct = new FindMoreManageReportStruct();
        findMoreManageReportStruct.f53597d = findMoreManageReportStruct.b("sessionid", f306140b, true);
        findMoreManageReportStruct.f53598e = j16;
        findMoreManageReportStruct.f53599f = j17;
        findMoreManageReportStruct.f53600g = j18;
        if (f306141c) {
            f306142d = ph5.n0.e0(f306143e, "#", null, null, 0, null, null, 62, null);
            f306141c = false;
        }
        findMoreManageReportStruct.f53601h = findMoreManageReportStruct.b("expose_items", f306142d, true);
        findMoreManageReportStruct.k();
    }

    public final void c(boolean z16, String item, long j16) {
        o.g(item, "item");
        b(z16 ? 3L : 4L, a(item), j16);
    }

    public final void d(String key) {
        o.g(key, "key");
        long jA = a(key);
        f306144f.add(Long.valueOf(a(key)));
        f306143e.remove(Long.valueOf(jA));
        f306141c = true;
    }
}
