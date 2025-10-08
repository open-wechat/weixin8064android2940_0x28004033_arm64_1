package x11;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetLineDashActionArg;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class a0 implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) throws JSONException {
        if (jSONArray.length() < 2) {
            return false;
        }
        try {
            JSONArray jSONArray2 = jSONArray.getJSONArray(0);
            if (jSONArray2 == null) {
                return false;
            }
            int length = jSONArray2.length();
            float[] fArr = new float[length];
            for (int i16 = 0; i16 < length; i16++) {
                fArr[i16] = zc1.z.g(jSONArray2, i16);
            }
            float fG = zc1.z.g(jSONArray, 1);
            if (fG != Float.MIN_VALUE) {
                iVar.f388312a.setPathEffect(new DashPathEffect(fArr, fG));
            }
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetLineDashActionArg setLineDashActionArg = (SetLineDashActionArg) drawActionArg;
        if (setLineDashActionArg == null) {
            return false;
        }
        float[] fArr = setLineDashActionArg.f72694e;
        float f16 = setLineDashActionArg.f72695f;
        if (fArr == null || f16 == Float.MIN_VALUE) {
            return true;
        }
        iVar.f388312a.setPathEffect(new DashPathEffect(fArr, f16));
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setLineDash";
    }
}
