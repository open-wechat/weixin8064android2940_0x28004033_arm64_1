package nd0;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class j implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f310049d;

    public j(k kVar) {
        this.f310049d = kVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws JSONException {
        x xVar;
        WindowInsets rootWindowInsets;
        k kVar = this.f310049d;
        View view = kVar.f310053g;
        int i16 = m.f310062a;
        if (view == null || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            xVar = null;
        } else {
            x xVar2 = new x(rootWindowInsets);
            w wVar = xVar2.f310087a;
            wVar.p(xVar2);
            wVar.d(view.getRootView());
            xVar = xVar2;
        }
        if (xVar != null) {
            w wVar2 = xVar.f310087a;
            l lVarF = wVar2.f(8);
            l lVarF2 = wVar2.f(7);
            int i17 = lVarF.f310061d;
            if (kVar.f310055i == i17) {
                return;
            }
            kVar.f310055i = i17;
            int i18 = lVarF2.f310061d;
            if (i17 > i18) {
                i17 -= i18;
            }
            Activity activity = kVar.f310050d;
            if (activity == null) {
                return;
            }
            double d16 = i17 / activity.getResources().getDisplayMetrics().density;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(m51.v.NAME, i17 != 0);
                jSONObject.put("keyboardHeight", d16);
                jSONObject.put("inputAccessoryHeight", 0);
            } catch (JSONException unused) {
            }
            String string = jSONObject.toString();
            if (kVar.f310054h == null || TextUtils.isEmpty(string)) {
                return;
            }
            kVar.f310054h.success(string);
        }
    }
}
