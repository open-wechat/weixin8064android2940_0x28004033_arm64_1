package jk4;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mh4.z0;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.c1;
import sb0.g2;

/* loaded from: classes9.dex */
public final class w extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public int f280779d;

    /* renamed from: e, reason: collision with root package name */
    public int f280780e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f280781f;

    /* renamed from: g, reason: collision with root package name */
    public x f280782g;

    /* renamed from: h, reason: collision with root package name */
    public float f280783h;

    /* renamed from: i, reason: collision with root package name */
    public final List f280784i;

    /* renamed from: m, reason: collision with root package name */
    public final Map f280785m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f280783h = 1.0f;
        this.f280784i = new ArrayList();
        this.f280785m = new LinkedHashMap();
    }

    public final Map I3() {
        String str;
        Map map = this.f280785m;
        if (map.size() <= 0) {
            return null;
        }
        Iterator it = ((LinkedHashMap) map).values().iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = Long.valueOf(Math.min(((Number) next).longValue(), ((Number) it.next()).longValue()));
        }
        long jLongValue = ((Number) next).longValue();
        oh5.l[] lVarArr = new oh5.l[2];
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f280780e);
        sb6.append("|39|");
        x xVar = this.f280782g;
        if (xVar == null || (str = xVar.f280788c) == null) {
            str = "";
        }
        sb6.append(eo.r0.b(str, ProtocolPackage.ServerEncoding));
        lVarArr[0] = new oh5.l("itemid", sb6.toString());
        lVarArr[1] = new oh5.l("item_exptime", Long.valueOf(System.currentTimeMillis() - jLongValue));
        return c1.j(lVarArr);
    }

    public final void J3(JSONArray jSONArray, boolean z16) {
        Object next;
        oh5.f0 f0Var = null;
        if (jSONArray != null) {
            ys4.b bVar = new ys4.b(jSONArray);
            while (true) {
                if (!bVar.hasNext()) {
                    next = null;
                    break;
                }
                next = bVar.next();
                kotlin.jvm.internal.o.e(next, "null cannot be cast to non-null type org.json.JSONObject");
                if (((JSONObject) next).optInt("type") == 39) {
                    break;
                }
            }
            if (next != null) {
                this.f280781f = z16;
                this.f280782g = new x((JSONObject) next);
                ah0.v.V(new v(this));
                if (!z16) {
                    try {
                        JSONArray jSONArrayOptJSONArray = ((JSONObject) next).optJSONArray("items");
                        if (jSONArrayOptJSONArray != null) {
                            ArrayList arrayList = new ArrayList();
                            ys4.c.d(jSONArrayOptJSONArray, new s(arrayList));
                            ((g2) ((z0) bv4.n0.c(z0.class))).aa().A("websearch:FINDER_REC_QUERY_PERMANENT_KEY", new JSONArray((Collection) arrayList).toString());
                        }
                    } catch (Exception unused) {
                    }
                }
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null) {
            ah0.v.V(new t(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        View viewFindViewById;
        super.onCreateAfter(bundle);
        this.f280783h = getActivity().getResources().getDisplayMetrics().density;
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.f42850s23);
        if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(R.id.cgz)) == null) {
            return;
        }
        float f16 = 16;
        float f17 = this.f280783h;
        viewFindViewById.setPadding((int) (f16 * f17), (int) (6 * f17), (int) (f16 * f17), (int) (10 * f17));
    }
}
