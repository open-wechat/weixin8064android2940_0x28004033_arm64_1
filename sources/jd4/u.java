package jd4;

import com.tencent.mm.autogen.mmdata.rpt.video_background_eventStruct;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import wk5.p0;

/* loaded from: classes13.dex */
public final class u {

    /* renamed from: b */
    public static long f279539b;

    /* renamed from: c */
    public static long f279540c;

    /* renamed from: d */
    public static long f279541d;

    /* renamed from: e */
    public static long f279542e;

    /* renamed from: f */
    public static long f279543f;

    /* renamed from: g */
    public static long f279544g;

    /* renamed from: h */
    public static long f279545h;

    /* renamed from: a */
    public static final u f279538a = new u();

    /* renamed from: i */
    public static JSONArray f279546i = new JSONArray();

    public final void a() {
        JSONArray jSONArray;
        video_background_eventStruct video_background_eventstruct = new video_background_eventStruct();
        video_background_eventstruct.f60258d = f279539b;
        video_background_eventstruct.f60259e = f279540c;
        long j16 = f279541d;
        video_background_eventstruct.f60260f = j16;
        video_background_eventstruct.f60261g = f279542e;
        video_background_eventstruct.f60262h = f279543f;
        video_background_eventstruct.f60263i = f279544g;
        video_background_eventstruct.f60264j = f279545h;
        if (j16 == 2) {
            jSONArray = f279546i;
        } else {
            sd4.c cVar = sd4.c.f354941a;
            jSONArray = sd4.c.f354944d;
        }
        if (jSONArray.length() > 0 && f279543f > 0) {
            String string = jSONArray.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            video_background_eventstruct.f60265k = video_background_eventstruct.b("Background_event", p0.y0(i0.r(string, ",", ";", false), 1024), true);
            video_background_eventstruct.k();
        }
        f279539b = 0L;
        f279540c = 0L;
        f279541d = 0L;
        f279542e = 0L;
        f279543f = 0L;
        f279544g = 0L;
        f279545h = 0L;
        f279546i = new JSONArray();
    }

    public final void b(int i16, boolean z16) throws JSONException {
        JSONArray jSONArray = f279546i;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", i16);
        jSONObject.put("isFront", z16 ? 1 : 2);
        jSONObject.put("timeStamp", System.currentTimeMillis());
        jSONArray.put(jSONObject);
    }

    public final void c(boolean z16, boolean z17) {
        f279541d = z16 ? 2L : 1L;
        f279542e = z17 ? 1L : 2L;
        f279543f = System.currentTimeMillis();
    }
}
