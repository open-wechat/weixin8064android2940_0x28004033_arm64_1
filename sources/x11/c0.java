package x11;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetLineJoinActionArg;
import org.json.JSONArray;

/* loaded from: classes12.dex */
public class c0 implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() < 1) {
            return false;
        }
        c(iVar, jSONArray.optString(0));
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetLineJoinActionArg setLineJoinActionArg = (SetLineJoinActionArg) drawActionArg;
        if (setLineJoinActionArg == null) {
            return false;
        }
        c(iVar, setLineJoinActionArg.f72696e);
        return true;
    }

    public final boolean c(w11.i iVar, String str) {
        if ("miter".equalsIgnoreCase(str)) {
            iVar.f388313b.setStrokeJoin(Paint.Join.MITER);
            iVar.f388312a.setStrokeJoin(Paint.Join.MITER);
            return true;
        }
        if ("round".equalsIgnoreCase(str)) {
            iVar.f388313b.setStrokeJoin(Paint.Join.ROUND);
            iVar.f388312a.setStrokeJoin(Paint.Join.ROUND);
            return true;
        }
        if (!"bevel".equalsIgnoreCase(str)) {
            return true;
        }
        iVar.f388313b.setStrokeJoin(Paint.Join.BEVEL);
        iVar.f388312a.setStrokeJoin(Paint.Join.BEVEL);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setLineJoin";
    }
}
