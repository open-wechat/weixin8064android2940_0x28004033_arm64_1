package x11;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetPixelsActionArg;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class f0 implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        try {
            return c(iVar, canvas, (Bitmap) jSONArray.get(4), zc1.z.i(jSONArray, 0), zc1.z.i(jSONArray, 1), zc1.z.i(jSONArray, 2), zc1.z.i(jSONArray, 3));
        } catch (Exception e16) {
            m2.s("MicroMsg.SetPixelsAction", "get bitmap data error, %s", Log.getStackTraceString(e16));
            return false;
        }
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        SetPixelsActionArg setPixelsActionArg = (SetPixelsActionArg) drawActionArg;
        if (setPixelsActionArg == null) {
            return false;
        }
        return c(iVar, canvas, setPixelsActionArg.f72702i, setPixelsActionArg.f72698e, setPixelsActionArg.f72699f, setPixelsActionArg.f72700g, setPixelsActionArg.f72701h);
    }

    public final boolean c(w11.i iVar, Canvas canvas, Bitmap bitmap, int i16, int i17, int i18, int i19) {
        if (!canvas.isHardwareAccelerated()) {
            iVar.getClass();
            canvas.drawRect(i16, i17, i16 + i18, i17 + i19, iVar.f388316e);
        } else if (canvas instanceof w11.l) {
            ((w11.l) canvas).a(i16, i17, i16 + i18, i17 + i19);
        } else {
            iVar.getClass();
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new RectF(i16, i17, i16 + i18, i17 + i19), iVar.f388312a);
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return "__setPixels";
    }
}
