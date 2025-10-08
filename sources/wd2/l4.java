package wd2;

import android.content.ComponentCallbacks2;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import dz0.ra;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class l4 implements tw4.r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p4 f390950a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f390951b;

    public l4(p4 p4Var, int i16) {
        this.f390950a = p4Var;
        this.f390951b = i16;
    }

    @Override // tw4.r4
    public void a(View view, int i16, MenuItem menuItem) throws JSONException {
        View viewFindViewById;
        View viewFindViewById2;
        ViewGroup.LayoutParams layoutParams = (view == null || (viewFindViewById2 = view.findViewById(R.id.o4l)) == null) ? null : viewFindViewById2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        p4 p4Var = this.f390950a;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = is4.a.b(p4Var.getContext(), 8);
            marginLayoutParams.rightMargin = is4.a.b(p4Var.getContext(), 8);
        }
        if (view == null || (viewFindViewById = view.findViewById(R.id.lqe)) == null) {
            return;
        }
        if (menuItem != null && menuItem.getItemId() == p4Var.f391023e) {
            p4Var.getClass();
            int i17 = this.f390951b;
            String str = i17 == 1 ? "finderprofile.startlive.live" : i17 == 3 ? "live.personalcenter.startlive.live" : i17 == 2 ? "finder.personalcenter.startlive.live" : "";
            if (str.length() == 0) {
                return;
            }
            xc2.e eVar = xc2.e.f422337a;
            ComponentCallbacks2 context = p4Var.getContext();
            eVar.k(context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, str, new k4(viewFindViewById, p4Var, str));
            eVar.j(str, true);
            ra raVar = (ra) bv4.n0.c(ra.class);
            yc2.a1 a1Var = yc2.a1.f433727e;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put(oa.b.SOURCE, 4);
            jSONObject.put("ref_source", i17);
            ((f12.d1) raVar).da(str, 60L, jSONObject);
        }
    }
}
