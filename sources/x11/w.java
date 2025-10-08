package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetFontWeightArg;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class w implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            return false;
        }
        try {
            c(iVar, jSONArray.getString(0));
            return true;
        } catch (JSONException unused) {
            m2.j("MicroMsg.SetFontWeight", "get 'fontWeight' error.", null);
            return false;
        }
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetFontWeightArg setFontWeightArg = (SetFontWeightArg) drawActionArg;
        if (setFontWeightArg == null) {
            return false;
        }
        c(iVar, setFontWeightArg.f72690e);
        return true;
    }

    public final boolean c(w11.i iVar, String str) {
        str.getClass();
        if (str.equals("normal")) {
            iVar.f388312a.setFakeBoldText(false);
            iVar.f388313b.setFakeBoldText(false);
        } else if (str.equals("bold")) {
            iVar.f388312a.setFakeBoldText(true);
            iVar.f388313b.setFakeBoldText(true);
        }
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setFontWeight";
    }
}
