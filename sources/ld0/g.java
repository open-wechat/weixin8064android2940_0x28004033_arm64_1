package ld0;

import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import bd0.r;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.u2;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: a */
    public final Context f297506a;

    /* renamed from: b */
    public final FlutterEngine f297507b;

    /* renamed from: c */
    public final String f297508c;

    /* renamed from: d */
    public final boolean f297509d;

    /* renamed from: e */
    public final String f297510e;

    /* renamed from: f */
    public final FlutterRenderer f297511f;

    /* renamed from: g */
    public final Point f297512g;

    /* renamed from: h */
    public n f297513h;

    /* renamed from: i */
    public Surface f297514i;

    /* renamed from: j */
    public SurfaceTexture f297515j;

    /* renamed from: k */
    public final b0 f297516k;

    /* renamed from: l */
    public di5.a f297517l;

    public g(Context context, FlutterEngine engine, String engineId, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(engine, "engine");
        kotlin.jvm.internal.o.g(engineId, "engineId");
        this.f297506a = context;
        this.f297507b = engine;
        this.f297508c = engineId;
        this.f297509d = z16;
        this.f297510e = "FlutterPreRenderController";
        FlutterRenderer renderer = engine.getRenderer();
        kotlin.jvm.internal.o.f(renderer, "getRenderer(...)");
        this.f297511f = renderer;
        this.f297512g = r.f14420a.getDisplayRealSize(context);
        this.f297516k = u2.a(null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0086 A[PHI: r11
  0x0086: PHI (r11v1 io.flutter.embedding.engine.renderer.FlutterRenderer$ViewportMetrics) = 
  (r11v0 io.flutter.embedding.engine.renderer.FlutterRenderer$ViewportMetrics)
  (r11v0 io.flutter.embedding.engine.renderer.FlutterRenderer$ViewportMetrics)
  (r11v3 io.flutter.embedding.engine.renderer.FlutterRenderer$ViewportMetrics)
  (r11v3 io.flutter.embedding.engine.renderer.FlutterRenderer$ViewportMetrics)
  (r11v3 io.flutter.embedding.engine.renderer.FlutterRenderer$ViewportMetrics)
 binds: [B:145:0x007b, B:148:0x0084, B:152:0x00b2, B:166:0x0140, B:187:0x01a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ld0.g.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
