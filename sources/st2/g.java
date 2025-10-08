package st2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f358908a = new g();

    public final void a(Context context, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        if (i16 < 200) {
            r1 r1Var = new r1(context);
            r1Var.t(is4.a.r(context, R.string.f48037fj5));
            r1Var.n(is4.a.r(context, R.string.fil));
            r1Var.l(c.f358904a);
            r1Var.o();
            return;
        }
        if (i16 == 201) {
            HashMap map = b.f358902b;
            JSONObject jSONObject = (JSONObject) map.get(Integer.valueOf(i17));
            JSONObject jSONObject2 = (JSONObject) map.get(-1);
            int iOptInt = (jSONObject == null || !jSONObject.has("min-duration-ms")) ? (jSONObject2 == null || !jSONObject2.has("min-duration-ms")) ? 1000 : jSONObject2.optInt("min-duration-ms", 1000) : jSONObject.optInt("min-duration-ms", 1000);
            r1 r1Var2 = new r1(context);
            String string = context.getString(R.string.fjd, Integer.valueOf(iOptInt / 1000));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            r1Var2.t(string);
            r1Var2.n(is4.a.r(context, R.string.fil));
            r1Var2.l(f.f358907a);
            r1Var2.o();
            return;
        }
        if (i16 >= 300) {
            if (i16 < 400) {
                r1 r1Var3 = new r1(context);
                r1Var3.t(is4.a.r(context, R.string.fj7));
                r1Var3.n(is4.a.r(context, R.string.fil));
                r1Var3.l(d.f358905a);
                r1Var3.o();
                return;
            }
            return;
        }
        HashMap map2 = b.f358902b;
        JSONObject jSONObject3 = (JSONObject) map2.get(Integer.valueOf(i17));
        JSONObject jSONObject4 = (JSONObject) map2.get(-1);
        int iOptInt2 = 300000;
        if (jSONObject3 != null && jSONObject3.has("max-duration-ms")) {
            iOptInt2 = jSONObject3.optInt("max-duration-ms", 300000);
        } else if (jSONObject4 != null && jSONObject4.has("max-duration-ms")) {
            iOptInt2 = jSONObject4.optInt("max-duration-ms", 300000);
        }
        r1 r1Var4 = new r1(context);
        String string2 = context.getString(R.string.fj_, Integer.valueOf((iOptInt2 / 1000) / 60));
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        r1Var4.t(string2);
        r1Var4.n(is4.a.r(context, R.string.fil));
        r1Var4.l(e.f358906a);
        r1Var4.o();
    }
}
