package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetGlobalAlphaActionArg;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class x implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) throws JSONException {
        try {
            int i16 = jSONArray.getInt(0);
            b21.b bVar = iVar.f388312a;
            float f16 = i16 / 255.0f;
            bVar.f11234e = f16;
            bVar.setColor(bVar.f11235f);
            b21.b bVar2 = iVar.f388313b;
            bVar2.f11234e = f16;
            bVar2.setColor(bVar2.f11235f);
            return true;
        } catch (JSONException e16) {
            m2.e("MicroMsg.SetGlobalAlphaAction", "getGlobalAlpha value error. exception : %s", e16);
            return false;
        }
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetGlobalAlphaActionArg setGlobalAlphaActionArg = (SetGlobalAlphaActionArg) drawActionArg;
        if (setGlobalAlphaActionArg == null) {
            return false;
        }
        int i16 = setGlobalAlphaActionArg.f72691e;
        b21.b bVar = iVar.f388312a;
        float f16 = i16 / 255.0f;
        bVar.f11234e = f16;
        bVar.setColor(bVar.f11235f);
        b21.b bVar2 = iVar.f388313b;
        bVar2.f11234e = f16;
        bVar2.setColor(bVar2.f11235f);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setGlobalAlpha";
    }
}
