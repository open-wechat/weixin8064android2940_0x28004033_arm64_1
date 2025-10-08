package x11;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetTextAlignActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class i0 implements d {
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
        SetTextAlignActionArg setTextAlignActionArg = (SetTextAlignActionArg) drawActionArg;
        if (setTextAlignActionArg == null) {
            return false;
        }
        c(iVar, setTextAlignActionArg.f72708e);
        return true;
    }

    public final boolean c(w11.i iVar, String str) {
        if ("left".equalsIgnoreCase(str)) {
            iVar.f388312a.setTextAlign(Paint.Align.LEFT);
            iVar.f388313b.setTextAlign(Paint.Align.LEFT);
            return true;
        }
        if ("right".equalsIgnoreCase(str)) {
            iVar.f388312a.setTextAlign(Paint.Align.RIGHT);
            iVar.f388313b.setTextAlign(Paint.Align.RIGHT);
            return true;
        }
        if (!"center".equalsIgnoreCase(str)) {
            return true;
        }
        iVar.f388312a.setTextAlign(Paint.Align.CENTER);
        iVar.f388313b.setTextAlign(Paint.Align.CENTER);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setTextAlign";
    }
}
