package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.ClearRectActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class a implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 4) {
            return false;
        }
        return c(iVar, canvas, zc1.z.g(jSONArray, 0), zc1.z.g(jSONArray, 1), zc1.z.g(jSONArray, 2), zc1.z.g(jSONArray, 3));
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        if (drawActionArg == null || !(drawActionArg instanceof ClearRectActionArg)) {
            return false;
        }
        ClearRectActionArg clearRectActionArg = (ClearRectActionArg) drawActionArg;
        return c(iVar, canvas, clearRectActionArg.f72620e, clearRectActionArg.f72621f, clearRectActionArg.f72622g, clearRectActionArg.f72623h);
    }

    public final boolean c(w11.i iVar, Canvas canvas, float f16, float f17, float f18, float f19) {
        if (!canvas.isHardwareAccelerated()) {
            iVar.getClass();
            canvas.drawRect(f16, f17, f16 + f18, f17 + f19, iVar.f388316e);
            return false;
        }
        if (canvas instanceof w11.l) {
            ((w11.l) canvas).a(f16, f17, f18 + f16, f19 + f17);
            return true;
        }
        iVar.getClass();
        return false;
    }

    @Override // x11.d
    public String getMethod() {
        return "clearRect";
    }
}
