package jd4;

import androidx.lifecycle.j0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;
import yc4.v;

/* loaded from: classes13.dex */
public final class q {

    /* renamed from: c */
    public static Long f279498c;

    /* renamed from: e */
    public static int f279500e;

    /* renamed from: h */
    public static int f279503h;

    /* renamed from: i */
    public static long f279504i;

    /* renamed from: k */
    public static boolean f279506k;

    /* renamed from: n */
    public static boolean f279509n;

    /* renamed from: q */
    public static boolean f279512q;

    /* renamed from: s */
    public static oh5.l f279514s;

    /* renamed from: t */
    public static int f279515t;

    /* renamed from: v */
    public static long f279517v;

    /* renamed from: y */
    public static long f279520y;

    /* renamed from: z */
    public static long f279521z;

    /* renamed from: a */
    public static final q f279496a = new q();

    /* renamed from: b */
    public static final HashSet f279497b = new HashSet();

    /* renamed from: d */
    public static o f279499d = o.f279486d;

    /* renamed from: f */
    public static String f279501f = "0";

    /* renamed from: g */
    public static final ConcurrentLinkedQueue f279502g = new ConcurrentLinkedQueue();

    /* renamed from: j */
    public static String f279505j = "";

    /* renamed from: l */
    public static String f279507l = "";

    /* renamed from: m */
    public static String f279508m = "";

    /* renamed from: o */
    public static boolean f279510o = true;

    /* renamed from: p */
    public static String f279511p = "";

    /* renamed from: r */
    public static String f279513r = "";

    /* renamed from: u */
    public static String f279516u = "";

    /* renamed from: w */
    public static final j0 f279518w = new j0(null);

    /* renamed from: x */
    public static final oh5.g f279519x = oh5.h.b(oh5.i.f319905f, p.f279495d);

    public final void a(Integer num, Long l16, String str, Boolean bool) {
        if (num != null) {
            f279503h = num.intValue();
            if (l16 != null) {
                f279504i = l16.longValue();
                if (str == null) {
                    return;
                }
                f279505j = str;
                if (bool != null) {
                    f279506k = bool.booleanValue();
                    v.aa().f269434n = f279506k;
                    v.aa().f269433m = c();
                    f279518w.postValue(new oh5.l(num, l16));
                    ((nd4.i) f279519x.getValue()).c();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(long r27, long r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 947
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jd4.q.b(long, long):void");
    }

    public final String c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("roomKey", f279504i);
        jSONObject2.put("roomId", f279503h);
        jSONObject2.put("callName", f279505j);
        jSONObject2.put("callType", f279506k);
        boolean z16 = x8.f182599a;
        jSONObject2.put("timeStamp", System.currentTimeMillis());
        jSONObject.put("voipInfo", jSONObject2.toString());
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
