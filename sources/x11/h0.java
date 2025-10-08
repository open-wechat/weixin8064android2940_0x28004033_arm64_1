package x11;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetStrokeStyleActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class h0 implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        if (jSONArray.length() < 2) {
            return false;
        }
        String strOptString = jSONArray.optString(0);
        if ("linear".equalsIgnoreCase(strOptString)) {
            if (jSONArray.length() >= 3 && (jSONArrayOptJSONArray2 = jSONArray.optJSONArray(1)) != null && jSONArrayOptJSONArray2.length() >= 4) {
                float fG = zc1.z.g(jSONArrayOptJSONArray2, 0);
                float fG2 = zc1.z.g(jSONArrayOptJSONArray2, 1);
                float fG3 = zc1.z.g(jSONArrayOptJSONArray2, 2);
                float fG4 = zc1.z.g(jSONArrayOptJSONArray2, 3);
                JSONArray jSONArrayOptJSONArray3 = jSONArray.optJSONArray(2);
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() != 0) {
                    int[] iArr = new int[jSONArrayOptJSONArray3.length()];
                    float[] fArr = new float[jSONArrayOptJSONArray3.length()];
                    for (int i16 = 0; i16 < jSONArrayOptJSONArray3.length(); i16++) {
                        JSONArray jSONArrayOptJSONArray4 = jSONArrayOptJSONArray3.optJSONArray(i16);
                        if (jSONArrayOptJSONArray4.length() >= 2) {
                            fArr[i16] = (float) jSONArrayOptJSONArray4.optDouble(0);
                            iArr[i16] = zc1.z.b(jSONArrayOptJSONArray4.optJSONArray(1));
                        }
                    }
                    iVar.f388312a.setShader(new LinearGradient(fG, fG2, fG3, fG4, iArr, fArr, Shader.TileMode.CLAMP));
                }
            }
            return false;
        }
        if ("radial".equalsIgnoreCase(strOptString)) {
            if (jSONArray.length() < 3 || (jSONArrayOptJSONArray = jSONArray.optJSONArray(1)) == null || jSONArrayOptJSONArray.length() < 3) {
                return false;
            }
            float fG5 = zc1.z.g(jSONArrayOptJSONArray, 1);
            float fG6 = zc1.z.g(jSONArrayOptJSONArray, 2);
            float fG7 = zc1.z.g(jSONArrayOptJSONArray, 3);
            JSONArray jSONArrayOptJSONArray5 = jSONArray.optJSONArray(2);
            int[] iArr2 = new int[jSONArrayOptJSONArray5.length()];
            float[] fArr2 = new float[jSONArrayOptJSONArray5.length()];
            for (int i17 = 0; i17 < jSONArrayOptJSONArray5.length(); i17++) {
                JSONArray jSONArrayOptJSONArray6 = jSONArrayOptJSONArray5.optJSONArray(i17);
                if (jSONArrayOptJSONArray6.length() >= 2) {
                    fArr2[i17] = (float) jSONArrayOptJSONArray6.optDouble(0);
                    iArr2[i17] = zc1.z.b(jSONArrayOptJSONArray6.optJSONArray(1));
                }
            }
            iVar.f388312a.setShader(new RadialGradient(fG5, fG6, fG7, iArr2, fArr2, Shader.TileMode.CLAMP));
        } else if ("normal".equalsIgnoreCase(strOptString)) {
            JSONArray jSONArrayOptJSONArray7 = jSONArray.optJSONArray(1);
            if (jSONArrayOptJSONArray7 == null || jSONArrayOptJSONArray7.length() < 4) {
                return false;
            }
            iVar.f388312a.setColor(zc1.z.b(jSONArrayOptJSONArray7));
        }
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetStrokeStyleActionArg setStrokeStyleActionArg = (SetStrokeStyleActionArg) drawActionArg;
        if (setStrokeStyleActionArg == null) {
            return false;
        }
        return setStrokeStyleActionArg.a(iVar, canvas);
    }

    @Override // x11.d
    public String getMethod() {
        return "setStrokeStyle";
    }
}
