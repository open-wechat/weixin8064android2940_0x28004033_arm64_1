package x11;

import android.graphics.Canvas;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetFontFamilyActionArg;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class t implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) throws JSONException {
        if (jSONArray.length() == 0) {
            return false;
        }
        try {
            String string = jSONArray.getString(0);
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            b21.b bVar = iVar.f388312a;
            bVar.f11236g = string;
            bVar.setTypeface(Typeface.create(string, bVar.f11237h));
            b21.b bVar2 = iVar.f388313b;
            bVar2.f11236g = string;
            bVar2.setTypeface(Typeface.create(string, bVar2.f11237h));
            return true;
        } catch (JSONException unused) {
            m2.j("MicroMsg.SetFontFamily", "get 'fontFamily' error.", null);
            return false;
        }
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetFontFamilyActionArg setFontFamilyActionArg = (SetFontFamilyActionArg) drawActionArg;
        if (setFontFamilyActionArg == null) {
            return false;
        }
        String str = setFontFamilyActionArg.f72687e;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        b21.b bVar = iVar.f388312a;
        bVar.f11236g = str;
        bVar.setTypeface(Typeface.create(str, bVar.f11237h));
        b21.b bVar2 = iVar.f388313b;
        bVar2.f11236g = str;
        bVar2.setTypeface(Typeface.create(str, bVar2.f11237h));
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setFontFamily";
    }
}
