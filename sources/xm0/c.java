package xm0;

import android.content.Context;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import di5.l;
import eo.h;
import vn.g1;
import vn.v1;
import wm0.o;

/* loaded from: classes13.dex */
public final class c extends q3 {

    /* renamed from: o */
    public static final /* synthetic */ int f424779o = 0;

    /* renamed from: a */
    public final Context f424780a;

    /* renamed from: b */
    public final o f424781b;

    /* renamed from: c */
    public final String f424782c;

    /* renamed from: d */
    public final Handler f424783d;

    /* renamed from: e */
    public final HandlerThread f424784e;

    /* renamed from: f */
    public l f424785f;

    /* renamed from: g */
    public ym0.l f424786g;

    /* renamed from: h */
    public float f424787h;

    /* renamed from: i */
    public float f424788i;

    /* renamed from: j */
    public int f424789j;

    /* renamed from: k */
    public int f424790k;

    /* renamed from: l */
    public boolean f424791l;

    /* renamed from: m */
    public String f424792m;

    /* renamed from: n */
    public final ImageReader.OnImageAvailableListener f424793n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Looper looper, Context mContext, o camera) {
        int i16;
        super(looper);
        kotlin.jvm.internal.o.g(looper, "looper");
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(camera, "camera");
        this.f424780a = mContext;
        this.f424781b = camera;
        this.f424782c = "MicroMsg.BaseCameraHandler";
        this.f424791l = true;
        this.f424792m = "auto";
        m2.j("MicroMsg.BaseCameraHandler", "init camera handler", null);
        HandlerThread handlerThread = new HandlerThread("CameraHandler");
        this.f424784e = handlerThread;
        handlerThread.start();
        this.f424783d = new Handler(handlerThread.getLooper());
        int[] iArr = ln0.c.f298815a;
        g1 g1Var = v1.f384941i;
        if ((g1Var == null || (i16 = g1Var.f384821w) == -1 || i16 != 1) ? false : true) {
            this.f424786g = new ym0.l(mContext);
        }
        this.f424793n = new b(this);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.what == 4354) {
            int i16 = this.f424789j;
            String str = this.f424782c;
            o oVar = this.f424781b;
            if (i16 == 0 || this.f424790k == 0 || h.a(14)) {
                this.f424791l = false;
                this.f424792m = oVar.o();
                this.f424791l = !oVar.a();
                m2.j(str, "triggerAutoFocus ret " + this.f424791l, null);
                return;
            }
            float f16 = this.f424787h;
            float f17 = this.f424788i;
            int i17 = this.f424789j;
            int i18 = this.f424790k;
            if (oVar == null) {
                m2.s(str, "want to auto focus, but camera is null, do nothing", null);
            } else {
                if (!this.f424791l) {
                    m2.s(str, "auto focus not back", null);
                    return;
                }
                this.f424791l = false;
                this.f424792m = oVar.o();
                this.f424791l = oVar.y(this.f424781b.n(f16, f17, 1.25f, i17, i18), this.f424781b.n(f16, f17, 1.0f, i17, i18));
            }
        }
    }
}
