package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import java.util.Stack;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class o implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        c(iVar, canvas);
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        c(iVar, canvas);
        return true;
    }

    public final boolean c(w11.i iVar, Canvas canvas) {
        canvas.restore();
        Stack stack = iVar.f388314c;
        if (stack.isEmpty()) {
            return true;
        }
        b21.b bVar = iVar.f388312a;
        b21.b bVar2 = iVar.f388313b;
        iVar.f388312a = (b21.b) stack.pop();
        iVar.f388313b = (b21.b) iVar.f388315d.pop();
        if (!iVar.f388320i) {
            return true;
        }
        if (iVar.f388312a != bVar) {
            a21.c.f795b.c(bVar);
        }
        if (iVar.f388313b == bVar2) {
            return true;
        }
        a21.b.f794b.c(bVar2);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "restore";
    }
}
