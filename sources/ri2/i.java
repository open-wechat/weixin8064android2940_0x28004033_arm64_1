package ri2;

import ah0.v;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.concurrent.TimeUnit;
import pp2.k9;
import wq4.al2;

/* loaded from: classes14.dex */
public class i implements Window.OnFrameMetricsAvailableListener {

    /* renamed from: a */
    public final String f346340a;

    /* renamed from: b */
    public final View f346341b;

    /* renamed from: c */
    public final Window f346342c;

    /* renamed from: d */
    public final Handler f346343d;

    /* renamed from: e */
    public final boolean f346344e;

    /* renamed from: f */
    public final boolean f346345f;

    /* renamed from: g */
    public final int f346346g;

    /* renamed from: h */
    public final long f346347h;

    /* renamed from: i */
    public final h f346348i;

    /* renamed from: j */
    public long f346349j;

    /* renamed from: k */
    public final boolean f346350k;

    /* renamed from: l */
    public boolean f346351l;

    public i(String scene, View view, Window window, Handler handler, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(window, "window");
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f346340a = scene;
        this.f346341b = view;
        this.f346342c = window;
        this.f346343d = handler;
        this.f346344e = z16;
        this.f346345f = z17;
        int iA = k.a(window);
        this.f346346g = 1000 / iA;
        this.f346347h = TimeUnit.SECONDS.toNanos(1L) / iA;
        this.f346348i = new h(scene, iA);
        String str = z.f182616a;
        this.f346350k = true;
    }

    public boolean a() {
        boolean z16;
        h frameInfo = this.f346348i;
        long j16 = frameInfo.f346330g;
        if (frameInfo.f346331h <= 0) {
            frameInfo.f346331h = System.nanoTime();
            z16 = true;
        } else {
            z16 = false;
        }
        if (!z16) {
            return false;
        }
        Context context = this.f346341b.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
        StringBuilder sb6 = new StringBuilder("[scrollToFps] commentScene:");
        sb6.append(al2VarJ3.getInteger(5));
        sb6.append(" scene:");
        String scene = this.f346340a;
        sb6.append(scene);
        sb6.append(' ');
        sb6.append(frameInfo);
        m2.j("Finder.FpsMonitor", sb6.toString(), null);
        o oVar = o.f346360a;
        al2VarJ3.getInteger(5);
        int iA = frameInfo.a();
        kotlin.jvm.internal.o.g(scene, "scene");
        if (u.f346381e) {
            v.N("Finder.FinderFpsReporter", new n(iA, scene));
        }
        if (this.f346344e) {
            long j17 = frameInfo.f346338o;
            if (j17 != 0) {
                j jVar = j.f346352a;
                j.f346354c.d(Long.valueOf(j17), frameInfo);
                kotlin.jvm.internal.o.g(frameInfo, "frameInfo");
                v.N("Finder.FinderFpsReporter", new m(frameInfo, al2VarJ3));
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00a2  */
    @Override // android.view.Window.OnFrameMetricsAvailableListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFrameMetricsAvailable(android.view.Window r18, android.view.FrameMetrics r19, int r20) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ri2.i.onFrameMetricsAvailable(android.view.Window, android.view.FrameMetrics, int):void");
    }
}
