package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawImageActionArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class h implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        int length = jSONArray.length();
        if (length < 3) {
            return false;
        }
        return c(iVar, canvas, length, jSONArray.optString(0), zc1.z.g(jSONArray, 1), zc1.z.g(jSONArray, 2), zc1.z.g(jSONArray, 3), zc1.z.g(jSONArray, 4), jSONArray.optInt(5), jSONArray.optInt(6), jSONArray.optInt(7), jSONArray.optInt(8));
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        DrawImageActionArg drawImageActionArg = (DrawImageActionArg) drawActionArg;
        if (drawImageActionArg == null) {
            return false;
        }
        return c(iVar, canvas, drawImageActionArg.f72632e, drawImageActionArg.f72633f, drawImageActionArg.f72634g, drawImageActionArg.f72635h, drawImageActionArg.f72636i, drawImageActionArg.f72637m, drawImageActionArg.f72638n, drawImageActionArg.f72639o, drawImageActionArg.f72640p, drawImageActionArg.f72641q);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(w11.i r17, android.graphics.Canvas r18, int r19, java.lang.String r20, float r21, float r22, float r23, float r24, int r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x11.h.c(w11.i, android.graphics.Canvas, int, java.lang.String, float, float, float, float, int, int, int, int):boolean");
    }

    @Override // x11.d
    public String getMethod() {
        return "drawImage";
    }
}
