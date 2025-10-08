package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetFontStyleActionArg;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class v implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            return false;
        }
        try {
            c(iVar, jSONArray.getString(0));
            return true;
        } catch (JSONException unused) {
            m2.j("MicroMsg.SetFontStyle", "get 'fontStyle' error.", null);
            return false;
        }
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetFontStyleActionArg setFontStyleActionArg = (SetFontStyleActionArg) drawActionArg;
        if (setFontStyleActionArg == null) {
            return false;
        }
        c(iVar, setFontStyleActionArg.f72689e);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean c(w11.i iVar, String str) {
        str.getClass();
        switch (str) {
            case "oblique":
                iVar.f388312a.d(2);
                iVar.f388313b.d(2);
                return true;
            case "italic":
                iVar.f388312a.d(2);
                iVar.f388313b.d(2);
                return true;
            case "normal":
                iVar.f388312a.d(0);
                iVar.f388313b.d(0);
                return true;
            default:
                return true;
        }
    }

    @Override // x11.d
    public String getMethod() {
        return "setFontStyle";
    }
}
