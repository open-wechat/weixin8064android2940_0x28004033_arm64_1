package wy4;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import dw0.u0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lq1.v;
import ph5.n0;

/* loaded from: classes7.dex */
public final class r {

    /* renamed from: b, reason: collision with root package name */
    public static i8 f418214b = null;

    /* renamed from: c, reason: collision with root package name */
    public static long f418215c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static u0 f418216d = null;

    /* renamed from: e, reason: collision with root package name */
    public static String f418217e = "";

    /* renamed from: f, reason: collision with root package name */
    public static boolean f418218f;

    /* renamed from: a, reason: collision with root package name */
    public static final r f418213a = new r();

    /* renamed from: g, reason: collision with root package name */
    public static final List f418219g = new ArrayList();

    public final void a() {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        i8 i8Var = f418214b;
        if (i8Var == null) {
            return;
        }
        List list = f418219g;
        float fFloatValue = 1.0f;
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new oh5.l(Float.valueOf(1.0f), Long.valueOf(f418215c)));
        HashMap map = new HashMap();
        map.put("oper_user_type", Integer.valueOf(i8Var.J0() > 0 ? 2 : 1));
        map.put("msgid", String.valueOf(i8Var.getMsgId()));
        map.put("chat_type", Integer.valueOf(d3.E4(f418217e) ? 2 : 1));
        u0 u0Var = f418216d;
        long j16 = 0;
        map.put("chat_voice_message_duration_total", Long.valueOf(u0Var != null ? u0Var.f216729b : 0L));
        map.put("chat_voice_msg_speed_origin_duration", Long.valueOf(arrayList.isEmpty() ? f418215c : ((Number) ((oh5.l) n0.V(list)).f319908e).longValue()));
        if (arrayList.isEmpty()) {
            jLongValue = 0;
        } else {
            Iterator it = arrayList.iterator();
            jLongValue = 0;
            long jLongValue4 = 0;
            while (it.hasNext()) {
                oh5.l lVar = (oh5.l) it.next();
                if (jLongValue4 > j16) {
                    jLongValue += ((Number) lVar.f319908e).longValue() - jLongValue4;
                }
                if (((Number) lVar.f319907d).floatValue() > 1.0f) {
                    jLongValue4 = ((Number) lVar.f319908e).longValue();
                    j16 = 0;
                } else {
                    j16 = 0;
                    jLongValue4 = 0;
                }
            }
        }
        map.put("chat_voice_msg_speed_up_duration", Long.valueOf(jLongValue));
        if (arrayList.size() < 2) {
            jLongValue2 = 0;
        } else {
            Iterator it5 = arrayList.iterator();
            jLongValue2 = 0;
            loop2: while (true) {
                while (it5.hasNext()) {
                    oh5.l lVar2 = (oh5.l) it5.next();
                    if (jLongValue3 > 0) {
                        jLongValue2 += ((Number) lVar2.f319908e).longValue() - jLongValue3;
                    }
                    jLongValue3 = (((Number) lVar2.f319907d).floatValue() > 1.0f ? 1 : (((Number) lVar2.f319907d).floatValue() == 1.0f ? 0 : -1)) == 0 ? ((Number) lVar2.f319908e).longValue() : 0L;
                }
            }
        }
        map.put("chat_voice_msg_speed_reset_duration", Long.valueOf(jLongValue2));
        ((kq1.a) ((v) bv4.n0.c(v.class))).lc("chat_voice_message_end", map, 33749);
        if (f418218f) {
            HashMap map2 = new HashMap();
            map2.put("oper_user_type", Integer.valueOf(i8Var.J0() > 0 ? 2 : 1));
            u0 u0Var2 = f418216d;
            map2.put("chat_voice_message_duration_total", Long.valueOf(u0Var2 != null ? u0Var2.f216729b : 0L));
            map2.put("msgid", String.valueOf(i8Var.getMsgId()));
            map2.put("chat_type", Integer.valueOf(d3.E4(f418217e) ? 2 : 1));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it6 = arrayList.iterator();
            long jLongValue5 = 0;
            while (it6.hasNext()) {
                oh5.l lVar3 = (oh5.l) it6.next();
                if (!linkedHashMap.containsKey(Float.valueOf(fFloatValue))) {
                    linkedHashMap.put(Float.valueOf(fFloatValue), 0L);
                }
                Float fValueOf = Float.valueOf(fFloatValue);
                Object obj = linkedHashMap.get(Float.valueOf(fFloatValue));
                kotlin.jvm.internal.o.d(obj);
                linkedHashMap.put(fValueOf, Long.valueOf(((Number) obj).longValue() + (((Number) lVar3.f319908e).longValue() - jLongValue5)));
                jLongValue5 = ((Number) lVar3.f319908e).longValue();
                fFloatValue = ((Number) lVar3.f319907d).floatValue();
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(((Number) entry.getKey()).floatValue());
                sb6.append(':');
                sb6.append(((Number) entry.getValue()).longValue());
                arrayList2.add(sb6.toString());
            }
            map2.put("chat_voice_message_duration_played", n0.e0(arrayList2, "#", null, null, 0, null, null, 62, null));
            map2.put("bg_play_trigger_type", 1);
            map2.put("chat_username", f418217e);
            ((kq1.a) ((v) bv4.n0.c(v.class))).lc("chat_voice_msg_bg_play", map2, 33749);
        }
        f418215c = 0L;
        f418214b = null;
        f418216d = null;
        f418217e = "";
        f418218f = false;
        ((ArrayList) list).clear();
    }

    public final void b(String str, String str2, i8 i8Var, String str3) {
        HashMap map = new HashMap();
        map.put("msgid", String.valueOf(i8Var.getMsgId()));
        map.put("chat_type", Integer.valueOf(d3.E4(str3) ? 2 : 1));
        map.put("chat_username", str3);
        map.put("oper_user_type", Integer.valueOf(i8Var.J0() <= 0 ? 1 : 2));
        ((kq1.a) ((v) bv4.n0.c(v.class))).yc(str, str2, map, 33749);
    }

    public final void c(String str, boolean z16, boolean z17) {
        i8 i8Var = f418214b;
        if (i8Var == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("oper_user_type", Integer.valueOf(i8Var.J0() > 0 ? 2 : 1));
        map.put("chat_voice_message_duration_played", Long.valueOf(f418215c));
        u0 u0Var = f418216d;
        map.put("chat_voice_message_duration_total", Long.valueOf(u0Var != null ? u0Var.f216729b : 0L));
        map.put("msgid", String.valueOf(i8Var.getMsgId()));
        map.put("chat_type", Integer.valueOf(d3.E4(f418217e) ? 2 : 1));
        if (z16) {
            map.put("bg_play_trigger_type", 1);
        }
        ((kq1.a) ((v) bv4.n0.c(v.class))).yc(str, z17 ? "view_exp" : "view_clk", map, 33749);
    }
}
