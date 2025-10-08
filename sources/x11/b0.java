package x11;

import android.graphics.Canvas;
import android.util.DisplayMetrics;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class b0 implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            return false;
        }
        try {
            DisplayMetrics displayMetrics = zc1.z.f443518a;
            Math.round(zc1.z.f() * ((float) jSONArray.getDouble(0)));
        } catch (JSONException unused) {
            m2.j("MicroMsg.SetLineHeight", "get 'lineHeight' error", null);
        }
        return false;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        return false;
    }

    @Override // x11.d
    public String getMethod() {
        return "setLineHeight";
    }
}
