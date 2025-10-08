package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class q implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) throws SecurityException {
        c(iVar, canvas);
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) throws SecurityException {
        c(iVar, canvas);
        return true;
    }

    public final boolean c(w11.i iVar, Canvas canvas) throws SecurityException {
        canvas.save();
        b21.b bVar = iVar.f388312a;
        iVar.f388314c.push(bVar);
        if (iVar.f388320i) {
            b21.b bVarA = a21.c.f795b.a();
            iVar.f388312a = bVarA;
            bVar.b(bVarA);
        } else {
            iVar.f388312a = bVar.a();
        }
        if (iVar.f388312a == null) {
            iVar.f388312a = bVar;
        }
        b21.b bVar2 = iVar.f388313b;
        iVar.f388315d.push(bVar2);
        if (iVar.f388320i) {
            iVar.f388313b = a21.b.f794b.a();
        } else {
            iVar.f388313b = bVar2.a();
        }
        bVar2.b(iVar.f388313b);
        if (iVar.f388313b != null) {
            return true;
        }
        iVar.f388313b = bVar2;
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "save";
    }
}
