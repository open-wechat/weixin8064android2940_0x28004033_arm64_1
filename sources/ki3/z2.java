package ki3;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.ui.ImproveMMSightRecordButton;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes13.dex */
public final class z2 extends b {

    /* renamed from: d, reason: collision with root package name */
    public final RelativeLayout f290334d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290335e;

    /* renamed from: f, reason: collision with root package name */
    public final li3.a f290336f;

    /* renamed from: g, reason: collision with root package name */
    public final ImproveMMSightRecordButton f290337g;

    /* renamed from: h, reason: collision with root package name */
    public int f290338h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f290339i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f290340m;

    /* renamed from: n, reason: collision with root package name */
    public final int f290341n;

    /* renamed from: o, reason: collision with root package name */
    public long f290342o;

    public z2(RelativeLayout layout, ui3.z status, li3.a kitContext) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        this.f290334d = layout;
        this.f290335e = status;
        this.f290336f = kitContext;
        View viewFindViewById = layout.findViewById(R.id.lok);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f290337g = (ImproveMMSightRecordButton) viewFindViewById;
        this.f290338h = 10000;
        this.f290340m = true;
        this.f290341n = 1000;
        this.f290342o = -1L;
        kitContext.E3(new t2(this));
    }

    @Override // ki3.b
    public void a() {
    }

    @Override // ki3.b
    public void b(RecordConfigProvider config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f290338h = config.f146471w + 500;
        Boolean enablePicture = config.f146467s;
        kotlin.jvm.internal.o.f(enablePicture, "enablePicture");
        this.f290339i = enablePicture.booleanValue();
        Boolean enableVideo = config.f146468t;
        kotlin.jvm.internal.o.f(enableVideo, "enableVideo");
        boolean zBooleanValue = enableVideo.booleanValue();
        int i16 = this.f290338h;
        u2 u2Var = new u2(this);
        ImproveMMSightRecordButton improveMMSightRecordButton = this.f290337g;
        improveMMSightRecordButton.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "setInitData >> 100, " + i16, null);
        improveMMSightRecordButton.D = 100;
        improveMMSightRecordButton.E = i16;
        improveMMSightRecordButton.F = u2Var;
        improveMMSightRecordButton.I = zBooleanValue;
        Boolean enablePicture2 = config.f146467s;
        kotlin.jvm.internal.o.f(enablePicture2, "enablePicture");
        if (enablePicture2.booleanValue()) {
            improveMMSightRecordButton.setSimpleTapCallback(new v2(this));
        }
        Boolean enableVideo2 = config.f146468t;
        kotlin.jvm.internal.o.f(enableVideo2, "enableVideo");
        if (enableVideo2.booleanValue()) {
            improveMMSightRecordButton.setLongPressCallback(new w2(this));
            improveMMSightRecordButton.setLongPressScrollCallback(new x2(this));
        }
        improveMMSightRecordButton.setDelayCountDownCallback(new y2(this));
        Boolean enablePicture3 = config.f146467s;
        kotlin.jvm.internal.o.f(enablePicture3, "enablePicture");
        boolean zBooleanValue2 = enablePicture3.booleanValue();
        RelativeLayout relativeLayout = this.f290334d;
        li3.a aVar = this.f290336f;
        if (zBooleanValue2) {
            Boolean enableVideo3 = config.f146468t;
            kotlin.jvm.internal.o.f(enableVideo3, "enableVideo");
            if (enableVideo3.booleanValue()) {
                aVar.L3(new vi3.n0(1, 2, is4.a.r(relativeLayout.getContext(), R.string.f48366gw4)));
                return;
            }
        }
        Boolean enablePicture4 = config.f146467s;
        kotlin.jvm.internal.o.f(enablePicture4, "enablePicture");
        if (enablePicture4.booleanValue()) {
            aVar.L3(new vi3.n0(1, 2, is4.a.r(relativeLayout.getContext(), R.string.gw5)));
            return;
        }
        Boolean enableVideo4 = config.f146468t;
        kotlin.jvm.internal.o.f(enableVideo4, "enableVideo");
        if (enableVideo4.booleanValue()) {
            aVar.L3(new vi3.n0(1, 2, is4.a.r(relativeLayout.getContext(), R.string.gw6)));
        }
    }

    @Override // ki3.b
    public boolean c() {
        return this.f290337g.f140359u;
    }

    @Override // ki3.b
    public void d() {
        if (this.f290339i) {
            ui3.z.p(this.f290335e, ui3.y.f373241s, null, 2, null);
        } else {
            this.f290336f.L3(new vi3.n0(1, 3, is4.a.r(this.f290334d.getContext(), R.string.ht8)));
        }
    }

    @Override // ki3.b
    public void e(int i16) {
        this.f290337g.setProgressBarVisible(i16);
    }

    @Override // ki3.b
    public void f(boolean z16) {
        this.f290337g.setEnableCallback(z16);
    }

    @Override // ki3.b
    public void g(boolean z16) {
        this.f290340m = z16;
    }

    @Override // ki3.b
    public void h(int i16, int i17) {
        this.f290337g.g(i16, i17);
    }

    @Override // ki3.b
    public void i(View.OnClickListener clickListener) {
        kotlin.jvm.internal.o.g(clickListener, "clickListener");
    }

    @Override // ki3.b
    public void j() {
    }

    public final void k(boolean z16) {
        ImproveMMSightRecordButton improveMMSightRecordButton = this.f290337g;
        improveMMSightRecordButton.setTouchEnable(false);
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_1_BOOLEAN", z16);
        this.f290335e.l(ui3.y.f373225m, bundle);
        improveMMSightRecordButton.announceForAccessibility(is4.a.r(improveMMSightRecordButton.getContext(), R.string.f45940h2));
    }

    public final void l(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveRecordButtonPlugin", "startRecord is Auto >> " + z16, null);
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_1_BOOLEAN", z16);
        this.f290335e.l(ui3.y.f373219i, bundle);
    }

    @Override // ki3.r2
    public void onAttach() {
        this.f290334d.setVisibility(0);
    }

    @Override // ki3.r2
    public void onDetach() {
        this.f290334d.setVisibility(4);
    }

    @Override // ki3.r2
    public void reset() {
        this.f290337g.setTouchEnable(true);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290337g.setVisibility(i16);
        if (this.f290340m) {
            this.f290334d.bringToFront();
        }
    }
}
