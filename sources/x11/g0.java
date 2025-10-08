package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetShadowActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class g0 implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 4) {
            return false;
        }
        float fG = zc1.z.g(jSONArray, 0);
        float fG2 = zc1.z.g(jSONArray, 1);
        float fG3 = zc1.z.g(jSONArray, 2);
        JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(3);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() < 4) {
            return false;
        }
        int iB = zc1.z.b(jSONArrayOptJSONArray);
        iVar.f388313b.setShadowLayer(fG3, fG, fG2, iB);
        iVar.f388312a.setShadowLayer(fG3, fG, fG2, iB);
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetShadowActionArg setShadowActionArg = (SetShadowActionArg) drawActionArg;
        if (setShadowActionArg == null) {
            return false;
        }
        float f16 = setShadowActionArg.f72703e;
        float f17 = setShadowActionArg.f72704f;
        float f18 = setShadowActionArg.f72705g;
        int i16 = setShadowActionArg.f72706h;
        iVar.f388313b.setShadowLayer(f18, f16, f17, i16);
        iVar.f388312a.setShadowLayer(f18, f16, f17, i16);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setShadow";
    }
}
