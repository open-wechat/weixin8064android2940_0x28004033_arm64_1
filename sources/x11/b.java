package x11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.path.PathActionArgWrapper;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONArray;

/* loaded from: classes12.dex */
public class b implements d {
    @Override // x11.d
    public boolean a(w11.i iVar, Canvas canvas, JSONArray jSONArray) {
        canvas.clipPath(c21.e.f19094a.c(jSONArray));
        return true;
    }

    @Override // x11.d
    public boolean b(w11.i iVar, Canvas canvas, DrawActionArg drawActionArg) {
        canvas.clipPath(c21.e.f19094a.b((PathActionArgWrapper) drawActionArg));
        return true;
    }

    @Override // x11.d
    public String getMethod() {
        return TPReportKeys.VodExKeys.VOD_EX_CLIP_COUNT;
    }
}
