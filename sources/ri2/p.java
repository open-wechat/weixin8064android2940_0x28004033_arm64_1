package ri2;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class p implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ View f346362d;

    /* renamed from: e */
    public final /* synthetic */ s f346363e;

    public p(View view, s sVar) {
        this.f346362d = view;
        this.f346363e = sVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) throws JSONException {
        this.f346362d.removeOnAttachStateChangeListener(this);
        JSONObject jSONObject = new JSONObject();
        s sVar = this.f346363e;
        if (sVar.f346374n > 0) {
            jSONObject.put("avgScrollCostMs", fi5.d.c((sVar.f346373m * 1.0f) / r1));
            o.f346360a.a(sVar.f346367d, jSONObject);
        }
        o oVar = o.f346360a;
        j jVar = j.f346352a;
        oVar.b(j.f346353b);
    }
}
