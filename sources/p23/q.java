package p23;

import android.graphics.Rect;
import android.os.Handler;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f323873f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f323874g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f323875h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f323876i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r0 r0Var, int i16, int i17, int i18, int i19, int i26) {
        super(0);
        this.f323871d = r0Var;
        this.f323872e = i16;
        this.f323873f = i17;
        this.f323874g = i18;
        this.f323875h = i19;
        this.f323876i = i26;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323871d;
        String str = r0Var.f323899t;
        StringBuilder sb6 = new StringBuilder("canvas view update ");
        int i16 = this.f323872e;
        sb6.append(i16);
        sb6.append(' ');
        int i17 = this.f323873f;
        sb6.append(i17);
        sb6.append(' ');
        int i18 = this.f323874g;
        sb6.append(i18);
        sb6.append(' ');
        int i19 = this.f323875h;
        sb6.append(i19);
        sb6.append(' ');
        int i26 = this.f323876i;
        sb6.append(i26);
        m2.j(str, sb6.toString(), null);
        MBBuildConfig mBBuildConfig = r0Var.f323885f;
        j23.n nVar = mBBuildConfig != null ? mBBuildConfig.f139137q : null;
        j23.l lVar = mBBuildConfig != null ? mBBuildConfig.f139138r : null;
        if (nVar != null) {
            c43.g gVar = (c43.g) r0Var.f323890k.get(Integer.valueOf(i16));
            if (gVar != null) {
                gVar.f19535s = new Rect(i17, i18, i19 + i17, i26 + i18);
                Handler handler = gVar.f19524e;
                Runnable runnable = gVar.f19537u;
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, 1000L);
            }
        } else if (lVar != null) {
            m2.j("MicroMsg.MagicSclMBFrameBiz", "onCanvasViewLayout canvasId: " + i16, null);
        } else {
            MBSurfaceStub mBSurfaceStub = (MBSurfaceStub) r0Var.f323889j.get(Integer.valueOf(i16));
            if (mBSurfaceStub != null) {
                r0 r0Var2 = this.f323871d;
                r0Var2.x(new p(r0Var2, this.f323872e, mBSurfaceStub, this.f323873f, this.f323874g, this.f323875h, this.f323876i));
            }
        }
        return oh5.f0.f319900a;
    }
}
