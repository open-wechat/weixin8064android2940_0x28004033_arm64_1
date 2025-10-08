package rz1;

import android.hardware.SensorManager;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.youtu.ytfacetrack.YTFaceTrack;
import com.tencent.youtu.ytposedetect.YTPoseDetectInterface;
import rg0.j1;

/* loaded from: classes13.dex */
public class u implements u0 {
    public static u B = new u();
    public v A;

    /* renamed from: d */
    public n f351111d;

    /* renamed from: e */
    public d0 f351112e;

    /* renamed from: f */
    public int f351113f;

    /* renamed from: g */
    public String f351114g;

    /* renamed from: h */
    public String f351115h;

    /* renamed from: i */
    public String f351116i;

    /* renamed from: m */
    public String f351117m;

    /* renamed from: n */
    public String f351118n;

    /* renamed from: o */
    public String f351119o;

    /* renamed from: p */
    public float f351120p;

    /* renamed from: q */
    public String f351121q;

    /* renamed from: r */
    public t f351122r;

    /* renamed from: s */
    public MMActivity f351123s;

    /* renamed from: t */
    public q3 f351124t;

    /* renamed from: u */
    public int f351125u;

    /* renamed from: v */
    public int f351126v;

    /* renamed from: w */
    public int f351127w;

    /* renamed from: x */
    public FaceActionUI f351128x;

    /* renamed from: y */
    public int f351129y = 0;

    /* renamed from: z */
    public boolean f351130z = false;

    public void a() {
        FaceActionUI faceActionUI = this.f351128x;
        if (faceActionUI != null) {
            int i16 = this.f351129y;
            if (i16 == 0 || i16 == 1) {
                faceActionUI.L6("cancel", 90004, null, Boolean.valueOf(faceActionUI.f94654x));
            } else if (i16 == 2) {
                faceActionUI.L6("cancel", 0, null, Boolean.valueOf(faceActionUI.f94654x));
            } else if (i16 == 3) {
                faceActionUI.L6("cancel", 90006, null, Boolean.valueOf(faceActionUI.f94654x));
            }
        }
    }

    public void b(boolean z16) {
        m2.j("MicroMsg.FaceCheckActionMgr", "release, recreate: %s", Boolean.valueOf(z16));
        if (this.f351111d != null) {
            try {
                m2.j("MicroMsg.FaceCheckActionEngine", "release", null);
                com.tencent.mm.plugin.facedetect.e.aa();
                YTPoseDetectInterface.releaseModel();
                YTFaceTrack.GlobalRelease();
                j.f351087a.f351097j = null;
            } catch (Exception e16) {
                m2.n("MicroMsg.FaceCheckActionEngine", e16, "release error", new Object[0]);
            }
            this.f351111d = new n();
        }
        if (this.f351112e != null) {
            if (oz1.s.e().h()) {
                oz1.s.e().d();
            }
            this.f351112e = null;
        }
        if (z16) {
            q3 q3Var = this.f351124t;
            if (q3Var != null) {
                q3Var.getSerial().f220771b.g();
                this.f351124t = null;
            }
            B = new u();
        }
        v vVar = this.A;
        if (vVar != null) {
            SensorManager sensorManager = vVar.f351131d;
            if (sensorManager != null) {
                sensorManager.unregisterListener(vVar);
            }
            this.A = null;
        }
    }

    public void c(FaceActionUI faceActionUI) {
        lq2.c.j("reqCfg");
        qz1.a aVar = new qz1.a(this.f351113f, this.f351114g, this.f351115h);
        j1.d().a(2696, this);
        j1.d().g(aVar);
        this.f351128x = faceActionUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a6  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r31, int r32, java.lang.String r33, com.tencent.mm.modelbase.n1 r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 671
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rz1.u.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
