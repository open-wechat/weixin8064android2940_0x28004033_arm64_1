package m61;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.ua;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.widget.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f302782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f302783e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f302784f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f302785g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ JSONObject f302786h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f302787i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f302788m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h f302789n;

    public f(h hVar, t8 t8Var, p5 p5Var, int i16, String str, JSONObject jSONObject, ArrayList arrayList, int i17) {
        this.f302789n = hVar;
        this.f302782d = t8Var;
        this.f302783e = p5Var;
        this.f302784f = i16;
        this.f302785g = str;
        this.f302786h = jSONObject;
        this.f302787i = arrayList;
        this.f302788m = i17;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        t8 t8Var = this.f302782d;
        if (t8Var.isRunning()) {
            this.f302783e.K.a(ua.ACTION_SHEET);
            Activity context = t8Var.p0();
            k0 k0VarC0 = t8Var.getRuntime().c0();
            k0VarC0.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            StringBuilder sb6 = new StringBuilder("createBottomSheet id:");
            int i16 = this.f302784f;
            sb6.append(i16);
            m2.j("Luggage.ActionSheetManager", sb6.toString(), null);
            i1 i1Var = new i1((Context) context, 1, false);
            k0VarC0.f86488a.put(i16, i1Var);
            String str = this.f302785g;
            if (!x8.K0(str)) {
                h.C(context, i1Var, str);
            }
            JSONObject jSONObject = this.f302786h;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("newTipsList");
            HashMap map = new HashMap();
            if (jSONArrayOptJSONArray != null) {
                for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
                    if (jSONObjectOptJSONObject != null) {
                        map.put(Integer.valueOf(jSONObjectOptJSONObject.optInt(oa.b.INDEX, -1)), Integer.valueOf(jSONObjectOptJSONObject.optInt("type", -1)));
                    }
                }
            }
            String appId = t8Var.getAppId();
            ue.z zVar = ue.y.f372556b;
            boolean zI = zVar != null ? zVar.i(appId) : false;
            int iL = R.color.a0c;
            try {
                if (zI) {
                    String strOptString = jSONObject.optString("itemColorDark", "");
                    context.getResources().getColor(R.color.a0c);
                    iL = zc1.z.l(strOptString);
                } else {
                    String strOptString2 = jSONObject.optString("itemColor", "");
                    context.getResources().getColor(R.color.a0c);
                    iL = zc1.z.l(strOptString2);
                }
            } catch (Exception unused) {
            }
            i1Var.f198461i = new c(this, i1Var, map, iL);
            i1Var.f198469q = new d(this, map);
            i1Var.f198453d = new e(this, k0VarC0);
            i1Var.u();
        }
    }
}
