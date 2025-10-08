package h23;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import lq1.v;
import ph5.c1;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f258479a = new f();

    public final void a(String sendId, String sessionId, int i16, int i17, long j16, int i18, String keyword, long j17) {
        long jCurrentTimeMillis;
        kotlin.jvm.internal.o.g(sendId, "sendId");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(keyword, "keyword");
        if (j17 > 0) {
            boolean z16 = x8.f182599a;
            jCurrentTimeMillis = System.currentTimeMillis() - j17;
        } else {
            jCurrentTimeMillis = -1;
        }
        ((kq1.a) ((v) n0.c(v.class))).lc("blessing_barrage", c1.j(new oh5.l("hb_flistid", sendId), new oh5.l("hb_sessionid", sessionId), new oh5.l("hb_status", Integer.valueOf(i16)), new oh5.l("hb_scene_ui", Integer.valueOf(i17)), new oh5.l("blessing_show_time_ms", Long.valueOf(j16)), new oh5.l("blessing_word_index", Integer.valueOf(i18)), new oh5.l("blessing_word", keyword), new oh5.l("hb_voice_time", Long.valueOf(jCurrentTimeMillis))), 31016);
    }

    public final void b(String sendId, String sessionId, int i16, long j16, int i17) {
        long jCurrentTimeMillis;
        kotlin.jvm.internal.o.g(sendId, "sendId");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        if (j16 > 0) {
            boolean z16 = x8.f182599a;
            jCurrentTimeMillis = System.currentTimeMillis() - j16;
        } else {
            jCurrentTimeMillis = -1;
        }
        ((kq1.a) ((v) n0.c(v.class))).lc("blessing_barrage_switch", c1.j(new oh5.l("hb_flistid", sendId), new oh5.l("hb_sessionid", sessionId), new oh5.l("hb_scene_ui", Integer.valueOf(i16)), new oh5.l("hb_voice_time", Long.valueOf(jCurrentTimeMillis)), new oh5.l("blessing_barrage_switch_flag", Integer.valueOf(i17))), 31016);
    }
}
