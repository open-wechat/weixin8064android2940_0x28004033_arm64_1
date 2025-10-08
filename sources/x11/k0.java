package x11;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.DisplayMetrics;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetTransformActionArg;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class k0 implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 6) {
            return false;
        }
        try {
            float f16 = (float) jSONArray.getDouble(0);
            float f17 = (float) jSONArray.getDouble(1);
            float f18 = (float) jSONArray.getDouble(2);
            float f19 = (float) jSONArray.getDouble(3);
            DisplayMetrics displayMetrics = zc1.z.f443518a;
            c(canvas, f16, f17, f18, f19, zc1.z.f() * ((float) jSONArray.getDouble(4)), zc1.z.f() * ((float) jSONArray.getDouble(5)));
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetTransformActionArg setTransformActionArg = (SetTransformActionArg) drawActionArg;
        if (setTransformActionArg == null) {
            return false;
        }
        c(canvas, setTransformActionArg.f72710e, setTransformActionArg.f72711f, setTransformActionArg.f72712g, setTransformActionArg.f72713h, setTransformActionArg.f72714i, setTransformActionArg.f72715m);
        return true;
    }

    public final boolean c(Canvas canvas, float f16, float f17, float f18, float f19, float f26, float f27) {
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.setValues(new float[]{f16, f18, f26, f17, f19, f27, 0.0f, 0.0f, 1.0f});
        canvas.setMatrix(matrix);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setTransform";
    }
}
