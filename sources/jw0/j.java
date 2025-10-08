package jw0;

import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.u2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.n;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: g */
    public static long f284407g;

    /* renamed from: a */
    public static final j f284401a = new j();

    /* renamed from: b */
    public static final ArrayList f284402b = new ArrayList();

    /* renamed from: c */
    public static final ArrayList f284403c = new ArrayList();

    /* renamed from: d */
    public static String f284404d = "";

    /* renamed from: e */
    public static final u2 f284405e = new u2(100);

    /* renamed from: f */
    public static final u2 f284406f = new u2(100);

    /* renamed from: h */
    public static final oh5.g f284408h = oh5.h.a(g.f284398d);

    public final void a(long j16, String voiceId, long j17, long j18, long j19, int i16, int i17, Map map) {
        o.g(voiceId, "voiceId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("stt_req", Long.valueOf(j16));
        linkedHashMap.put("voiceid", voiceId);
        linkedHashMap.put("stt_click_ts", Long.valueOf(j17));
        linkedHashMap.put("stt_req_return_ts", Long.valueOf(j19));
        linkedHashMap.put("stt_req_send_ts", Long.valueOf(j18));
        linkedHashMap.put("stt_req_text_cnt", Integer.valueOf(i16));
        linkedHashMap.put("stt_trig_scenes", Integer.valueOf(i17));
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        ((kq1.a) ((v) n0.c(v.class))).lc("stt_req_return_end", linkedHashMap, 35963);
    }

    public final void b(View voiceinputBtn, int i16, String userName) {
        o.g(voiceinputBtn, "voiceinputBtn");
        o.g(userName, "userName");
        oh5.g gVar = f284408h;
        f284407g = ((r4) ((n) gVar).getValue()).getLong("lastExporeTime", 0L);
        if (System.currentTimeMillis() - f284407g < 7200000) {
            return;
        }
        ((r4) ((n) gVar).getValue()).putLong("lastExporeTime", System.currentTimeMillis());
        ((kq1.a) ((v) n0.c(v.class))).pe(voiceinputBtn, "speech_to_text_button");
        ((kq1.a) ((v) n0.c(v.class))).Wd(voiceinputBtn, "chat_username", userName);
        ((kq1.a) ((v) n0.c(v.class))).Wd(voiceinputBtn, "stt_trig_scenes", Integer.valueOf(i16));
        ((kq1.a) ((v) n0.c(v.class))).ae(voiceinputBtn, 32, 35268);
    }

    public final void c() {
        String str = f284404d;
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        String strE0 = ph5.n0.e0(f284402b, "#", null, null, 0, null, i.f284400d, 30, null);
        String strE02 = ph5.n0.e0(f284403c, "#", null, null, 0, null, h.f284399d, 30, null);
        if (!(wk5.n0.K(strE0))) {
            f284405e.put(f284404d, strE0);
        }
        if (wk5.n0.K(strE02)) {
            return;
        }
        f284406f.put(f284404d, strE02);
    }
}
