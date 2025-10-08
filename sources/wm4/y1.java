package wm4;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f393973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f393974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w0 f393975f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(d2 d2Var, long j16, w0 w0Var) {
        super(0);
        this.f393973d = d2Var;
        this.f393974e = j16;
        this.f393975f = w0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() throws JSONException {
        w0 w0Var;
        Object next;
        String str;
        long j16;
        int i16;
        long j17;
        d2 d2Var = this.f393973d;
        Iterator it = d2Var.f393731f.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            w0Var = this.f393975f;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            s1 s1Var = (s1) next;
            if (kotlin.jvm.internal.o.b(s1Var.f393923b, w0Var.f393956a) && !s1Var.f393926e) {
                break;
            }
        }
        s1 s1Var2 = (s1) next;
        StringBuilder sb6 = new StringBuilder("#oldWayAppend gl_ptr=");
        long j18 = this.f393974e;
        sb6.append(j18);
        sb6.append(" same_ptr=");
        sb6.append(s1Var2 != null ? Long.valueOf(s1Var2.f393922a) : null);
        sb6.append(" same_stage=");
        sb6.append(s1Var2 != null ? Integer.valueOf(s1Var2.f393925d) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", sb6.toString(), null);
        if (s1Var2 != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("resetFaceEffectsTimer", 1);
            jSONObject.put("wv_render_params", jSONObject2);
            lc0.y yVar = d2Var.f393728c;
            long j19 = s1Var2.f393922a;
            if (yVar != null) {
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                ((k4) yVar).H(j19, string, 0);
            }
            str = "#oldWayAppend gl_ptr=";
            j16 = j18;
            s1Var2.f393927f = System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#oldWayAppend reset same effect timer: same_ptr=" + j19 + " command=" + jSONObject, null);
        } else {
            str = "#oldWayAppend gl_ptr=";
            j16 = j18;
        }
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("startPosX", w0Var.f393959d[0]);
        jSONObject4.put("startPosY", w0Var.f393959d[1]);
        long j26 = w0Var.f393958c;
        if (j26 >= 0) {
            jSONObject4.put("giftCount", j26);
            int i17 = d2Var.f393733h;
            d2Var.f393733h = i17 + 1;
            jSONObject4.put("identifierNum", i17);
        }
        JSONArray jSONArray = new JSONArray();
        Float[] fArr = w0Var.f393960e;
        jSONArray.put(fArr[0]);
        jSONArray.put(fArr[1]);
        jSONArray.put(fArr[2]);
        jSONArray.put(fArr[3]);
        jSONObject4.put("detectRegion", jSONArray);
        if (s1Var2 != null) {
            i16 = 0;
            jSONObject4.put("enableFaceEffect", 0);
        } else {
            i16 = 0;
        }
        jSONObject3.put("wv_render_params", jSONObject4);
        lc0.y yVar2 = d2Var.f393728c;
        if (yVar2 != null) {
            String string2 = jSONObject3.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            j17 = j16;
            ((k4) yVar2).H(j17, string2, i16);
        } else {
            j17 = j16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", str + j17 + " command=" + jSONObject3, null);
        d2.c(d2Var, new s1(this.f393974e, w0Var.f393956a, w0Var.f393957b, 111, s1Var2 != null ? 1 : i16, 0L, 32, null));
        return oh5.f0.f319900a;
    }
}
