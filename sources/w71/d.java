package w71;

import android.view.View;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class d {
    public static void a(View view, JSONObject jSONObject) {
        if (view == null || jSONObject == null || !jSONObject.has("accessibility") || !jSONObject.optBoolean("accessibility", false)) {
            return;
        }
        view.setAccessibilityDelegate(new c(jSONObject.optString("ariaLabel", ""), jSONObject.optString("ariaRole", "")));
    }
}
