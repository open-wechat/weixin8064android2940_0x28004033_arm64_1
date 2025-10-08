package w91;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import l23.x;
import org.json.JSONObject;
import ph5.b1;
import tk0.a0;

/* loaded from: classes8.dex */
public final class i implements j23.i {

    /* renamed from: a */
    public final /* synthetic */ p f389877a;

    /* renamed from: b */
    public final /* synthetic */ l f389878b;

    public i(p pVar, l lVar) {
        this.f389877a = pVar;
        this.f389878b = lVar;
    }

    @Override // j23.i
    public void a(Object obj, j23.g callback) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(callback, "callback");
        StringBuilder sb6 = new StringBuilder("appId[");
        p pVar = this.f389877a;
        sb6.append(pVar.f389899a);
        sb6.append("], onRequestRemoveCoverView");
        m2.j("MagicAdMiniProgramInstaller", sb6.toString(), null);
        ((FrameLayout) ((oh5.n) pVar.f389903e).getValue()).removeView(view);
        j23.g.b(callback, x.f295367a, null, 2, null);
        l lVar = this.f389878b;
        q qVar = (q) lVar.f389888d.get(Integer.valueOf(view.hashCode()));
        if (qVar != null) {
            tk0.r rVar = (tk0.r) n0.c(tk0.r.class);
            String str = qVar.f389906a;
            String strA = qVar.f389907b.a();
            String str2 = qVar.f389908c;
            ((a0) rVar).da(str, strA, str2, tk0.a.f365085g, true, str2, b1.d(new oh5.l("appId", pVar.f389899a)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    @Override // j23.i
    public Object b(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MagicAdMiniProgramInstaller", "appId[" + this.f389877a.f389899a + "], getViewAttributeFromData: " + data, null);
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("position");
        String strOptString = data.optString("frameSetName", "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        String strOptString2 = data.optString("frameSetRootPath", "");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        return new f(strOptString, strOptString2, new bk0.j(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("left", -1) : -1, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("top", -1) : -1, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("width", -1) : -1, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height", -1) : -1, -1, data.has("hide") ? data.optBoolean("hide") : -1));
    }

    @Override // j23.i
    public j23.h c(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        return new h(this.f389878b, this.f389877a);
    }

    @Override // j23.i
    public void e(Object obj, Object obj2, j23.g callback) {
        View view = (View) obj;
        f viewAttribute = (f) obj2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(viewAttribute, "viewAttribute");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f389878b.f389888d.put(Integer.valueOf(view.hashCode()), new q("MagicAdMiniProgram", new qk0.d(viewAttribute.f389872b, "", 0, 0, 12, null), viewAttribute.f389871a, view.getVisibility() == 0));
        d(view, viewAttribute, callback);
    }

    @Override // j23.i
    /* renamed from: f */
    public void d(View view, f viewAttribute, j23.g callback) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(viewAttribute, "viewAttribute");
        kotlin.jvm.internal.o.g(callback, "callback");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams layoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(0, 0);
        }
        bk0.j jVar = viewAttribute.f389873c;
        int i16 = jVar.f16580c;
        if (i16 >= 0) {
            layoutParams2.width = dk0.b.b(Integer.valueOf(i16));
        }
        int i17 = jVar.f16581d;
        if (i17 >= 0) {
            layoutParams2.height = dk0.b.b(Integer.valueOf(i17));
        }
        int i18 = jVar.f16578a;
        if (i18 >= 0) {
            layoutParams2.leftMargin = dk0.b.b(Integer.valueOf(i18));
        }
        int i19 = jVar.f16579b;
        if (i19 >= 0) {
            layoutParams2.topMargin = dk0.b.b(Integer.valueOf(i19));
        }
        view.setLayoutParams(layoutParams2);
        j23.g.b(callback, x.f295367a, null, 2, null);
    }
}
