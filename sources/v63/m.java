package v63;

import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.List;
import vn.d1;

/* loaded from: classes13.dex */
public class m extends q3 {

    /* renamed from: a */
    public boolean f379399a;

    /* renamed from: b */
    public float f379400b;

    /* renamed from: c */
    public float f379401c;

    /* renamed from: d */
    public int f379402d;

    /* renamed from: e */
    public int f379403e;

    /* renamed from: f */
    public final /* synthetic */ n f379404f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, Looper looper) {
        super(looper);
        this.f379404f = nVar;
        this.f379399a = false;
    }

    public Rect b(float f16, float f17, float f18, int i16, int i17) {
        float f19 = f18 * 80.0f;
        float f26 = ((f16 / i16) * 2000.0f) - 1000.0f;
        float f27 = f19 / 2.0f;
        float f28 = f26 - f27;
        float f29 = (((f17 / i17) * 2000.0f) - 1000.0f) - f27;
        RectF rectF = new RectF();
        rectF.set(f28, f29, f28 + f19, f19 + f29);
        int iRound = Math.round(rectF.left);
        int i18 = -1000;
        if (iRound > 1000) {
            iRound = 1000;
        } else if (iRound < -1000) {
            iRound = -1000;
        }
        int iRound2 = Math.round(rectF.top);
        if (iRound2 > 1000) {
            iRound2 = 1000;
        } else if (iRound2 < -1000) {
            iRound2 = -1000;
        }
        int iRound3 = Math.round(rectF.right);
        if (iRound3 > 1000) {
            iRound3 = 1000;
        } else if (iRound3 < -1000) {
            iRound3 = -1000;
        }
        int iRound4 = Math.round(rectF.bottom);
        if (iRound4 > 1000) {
            i18 = 1000;
        } else if (iRound4 >= -1000) {
            i18 = iRound4;
        }
        return new Rect(iRound, iRound2, iRound3, i18);
    }

    public void c(d1 d1Var) {
        if (d1Var == null) {
            m2.s("MicroMsg.MMSightCamera", "want to auto focus, but camera is null, do nothing", null);
            return;
        }
        if (!n.R) {
            m2.s("MicroMsg.MMSightCamera", "auto focus not back", null);
            return;
        }
        n.R = false;
        try {
            m2.j("MicroMsg.MMSightCamera", "triggerAutoFocus", null);
            Camera camera = d1Var.f384764a;
            if (camera != null) {
                camera.cancelAutoFocus();
            }
            d1Var.b(this.f379404f.N);
        } catch (Exception e16) {
            m2.s("MicroMsg.MMSightCamera", "autofocus fail, exception %s", e16.getMessage());
            n.R = true;
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        boolean z16 = true;
        if (i16 == 4353) {
            if (this.f379399a) {
                return;
            }
            Camera camera = (Camera) message.obj;
            Camera.Parameters parameters = camera.getParameters();
            m2.j("MicroMsg.MMSightCamera", "zoomed %s curZoomStep %s params.getZoom() %s", Boolean.FALSE, 0, Integer.valueOf(parameters.getZoom()));
            int zoom = parameters.getZoom() + 0;
            if (zoom <= 0) {
                zoom = 0;
            } else {
                sendMessageDelayed(obtainMessage(4353, message.obj), 20L);
                z16 = false;
            }
            parameters.setZoom(zoom);
            try {
                camera.setParameters(parameters);
            } catch (Exception unused) {
            }
            if (z16) {
                this.f379402d = 0;
                this.f379403e = 0;
                return;
            }
            return;
        }
        if (i16 != 4354) {
            return;
        }
        d1 d1Var = (d1) message.obj;
        if (this.f379402d == 0 || this.f379403e == 0 || eo.h.a(14)) {
            c(d1Var);
            return;
        }
        float f16 = this.f379400b;
        float f17 = this.f379401c;
        int i17 = this.f379402d;
        int i18 = this.f379403e;
        if (d1Var == null) {
            m2.s("MicroMsg.MMSightCamera", "want to auto focus, but camera is null, do nothing", null);
            return;
        }
        if (!n.R) {
            m2.s("MicroMsg.MMSightCamera", "auto focus not back", null);
            return;
        }
        n.R = false;
        try {
            Camera camera2 = d1Var.f384764a;
            if (camera2 != null) {
                camera2.cancelAutoFocus();
            }
            m2.j("MicroMsg.MMSightCamera", "ashutest:: touch %f %f, display %d %d", Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(i17), Integer.valueOf(i18));
            Rect rectB = b(f16, f17, 1.0f, i17, i18);
            Rect rectB2 = b(f16, f17, 1.5f, i17, i18);
            m2.j("MicroMsg.MMSightCamera", "ashutest:: focus rect %s, meter rect %s", rectB, rectB2);
            Camera.Parameters parametersC = d1Var.c();
            List<String> supportedFocusModes = parametersC.getSupportedFocusModes();
            if (supportedFocusModes != null && supportedFocusModes.contains("auto")) {
                parametersC.setFocusMode("auto");
            }
            if (parametersC.getMaxNumFocusAreas() > 0) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(new Camera.Area(rectB, 1000));
                parametersC.setFocusAreas(arrayList);
            }
            if (parametersC.getMaxNumMeteringAreas() > 0) {
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add(new Camera.Area(rectB2, 1000));
                parametersC.setMeteringAreas(arrayList2);
            }
            d1Var.f(parametersC);
            d1Var.b(this.f379404f.N);
        } catch (Exception e16) {
            m2.s("MicroMsg.MMSightCamera", "autofocus with area fail, exception %s", e16.getMessage());
            n.R = true;
        }
    }
}
