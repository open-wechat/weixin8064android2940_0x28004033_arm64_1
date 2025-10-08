package dc1;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import com.tencent.mm.plugin.appbrand.skyline.nativeview.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import ne1.h;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f209944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f209945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f209946f;

    public e(String str, h0 h0Var, h0 h0Var2) {
        this.f209944d = str;
        this.f209945e = h0Var;
        this.f209946f = h0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("updateWithParams params:");
        String str = this.f209944d;
        sb6.append(str);
        m2.j("MicroMsg.SkylineNativeViewFactoryRichText", sb6.toString(), null);
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("data")) {
            String strOptString = jSONObject.optString("data");
            try {
                l lVar = (l) this.f209945e.f292782d;
                if (lVar != null) {
                    Canvas canvasLockHardwareCanvas = lVar.f83719n.lockHardwareCanvas();
                    try {
                        canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        lVar.f83719n.unlockCanvasAndPost(canvasLockHardwareCanvas);
                    } catch (Throwable th6) {
                        lVar.f83719n.unlockCanvasAndPost(canvasLockHardwareCanvas);
                        throw th6;
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.SkylineNativeViewFactoryRichText", "clean fail! ex:" + e16.getMessage(), null);
            }
            h hVar = (h) this.f209946f.f292782d;
            if (hVar != null) {
                o.d(strOptString);
                hVar.c(strOptString);
            }
        }
    }
}
