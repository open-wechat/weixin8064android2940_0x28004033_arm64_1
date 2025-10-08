package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetTextBaseLineActionArg;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class j0 implements d {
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
        SetTextBaseLineActionArg setTextBaseLineActionArg = (SetTextBaseLineActionArg) drawActionArg;
        if (setTextBaseLineActionArg == null) {
            return false;
        }
        c(iVar, setTextBaseLineActionArg.f72709e);
        return true;
    }

    public final boolean c(w11.i iVar, String str) {
        m2.j("MicroMsg.SetTextBaselineAction", "SetTextBaselineAction, align:%s", str);
        if ("top".equalsIgnoreCase(str)) {
            b21.b bVar = iVar.f388312a;
            b21.a aVar = b21.a.TOP;
            bVar.f11233d = aVar;
            iVar.f388313b.f11233d = aVar;
            return true;
        }
        if ("middle".equalsIgnoreCase(str)) {
            b21.b bVar2 = iVar.f388312a;
            b21.a aVar2 = b21.a.MIDDLE;
            bVar2.f11233d = aVar2;
            iVar.f388313b.f11233d = aVar2;
            return true;
        }
        if ("bottom".equalsIgnoreCase(str)) {
            b21.b bVar3 = iVar.f388312a;
            b21.a aVar3 = b21.a.BOTTOM;
            bVar3.f11233d = aVar3;
            iVar.f388313b.f11233d = aVar3;
            return true;
        }
        if (!"normal".equalsIgnoreCase(str)) {
            return true;
        }
        b21.b bVar4 = iVar.f388312a;
        b21.a aVar4 = b21.a.NORMAL;
        bVar4.f11233d = aVar4;
        iVar.f388313b.f11233d = aVar4;
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "setTextBaseline";
    }
}
