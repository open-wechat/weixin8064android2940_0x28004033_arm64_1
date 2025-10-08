package x11;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetLineCapActionArg;
import org.json.JSONArray;

/* loaded from: classes12.dex */
public class z implements d {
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
        SetLineCapActionArg setLineCapActionArg = (SetLineCapActionArg) drawActionArg;
        if (setLineCapActionArg == null) {
            return false;
        }
        c(iVar, setLineCapActionArg.f72693e);
        return true;
    }

    public final boolean c(w11.i iVar, String str) {
        if ("butt".equalsIgnoreCase(str)) {
            iVar.f388313b.setStrokeCap(Paint.Cap.BUTT);
            iVar.f388312a.setStrokeCap(Paint.Cap.BUTT);
            return true;
        }
        if ("round".equalsIgnoreCase(str)) {
            iVar.f388313b.setStrokeCap(Paint.Cap.ROUND);
            iVar.f388312a.setStrokeCap(Paint.Cap.ROUND);
            return true;
        }
        if (!"square".equalsIgnoreCase(str)) {
            return true;
        }
        iVar.f388313b.setStrokeCap(Paint.Cap.SQUARE);
        iVar.f388312a.setStrokeCap(Paint.Cap.SQUARE);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setLineCap";
    }
}
