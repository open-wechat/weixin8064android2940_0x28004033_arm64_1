package ne;

import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineLogic;
import io.flutter.embedding.engine.renderer.FlutterRenderer;

/* loaded from: classes8.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f310623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f310624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(t0 t0Var, s1 s1Var) {
        super(1);
        this.f310623d = t0Var;
        this.f310624e = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s1 s1Var;
        ke.z1 z1Var;
        FlutterRenderer flutterRendererObtainRenderer;
        String reason = (String) obj;
        kotlin.jvm.internal.o.g(reason, "reason");
        t0 t0Var = this.f310623d;
        if (!(!t0Var.f310653h.isEmpty()) && (z1Var = (s1Var = this.f310624e).f310641i) != null && (flutterRendererObtainRenderer = SkylineLogic.obtainRenderer(z1Var.f288746d)) != null) {
            ke.z1 z1Var2 = s1Var.f310641i;
            kotlin.jvm.internal.o.d(z1Var2);
            m2.j("SkylineViewRenderEngine", "[" + reason + "]sendViewportMetricsToFlutter, windowId:%d, width:%s, height:%s", Integer.valueOf(z1Var2.f288746d), Integer.valueOf(t0Var.getWidth()), Integer.valueOf(t0Var.getHeight()));
            u flutterViewportMetricsCompat$luggage_skyline_ext_release = t0Var.getFlutterViewportMetricsCompat$luggage_skyline_ext_release();
            View view = flutterViewportMetricsCompat$luggage_skyline_ext_release.f310660b;
            int width = view.getWidth();
            FlutterRenderer.ViewportMetrics viewportMetrics = flutterViewportMetricsCompat$luggage_skyline_ext_release.f310659a;
            viewportMetrics.width = width;
            viewportMetrics.height = view.getHeight();
            viewportMetrics.devicePixelRatio = view.getResources().getDisplayMetrics().density;
            viewportMetrics.physicalTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            flutterRendererObtainRenderer.setViewportMetrics(viewportMetrics);
        }
        return oh5.f0.f319900a;
    }
}
