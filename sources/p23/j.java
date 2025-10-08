package p23;

import android.util.Log;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323831e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f323832f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f323833g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f323834h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f323835i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r0 r0Var, int i16, int i17, int i18, int i19, int i26) {
        super(0);
        this.f323830d = r0Var;
        this.f323831e = i16;
        this.f323832f = i17;
        this.f323833g = i18;
        this.f323834h = i19;
        this.f323835i = i26;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(this.f323830d.f323899t, "canvas view create " + this.f323831e + ' ' + this.f323832f + ' ' + this.f323833g + ' ' + this.f323834h + ' ' + this.f323835i, null);
        MBBuildConfig mBBuildConfig = this.f323830d.f323885f;
        j23.n nVar = mBBuildConfig != null ? mBBuildConfig.f139137q : null;
        j23.l lVar = mBBuildConfig != null ? mBBuildConfig.f139138r : null;
        if (nVar != null) {
            c43.g gVar = new c43.g(nVar);
            this.f323830d.f323890k.put(Integer.valueOf(this.f323831e), gVar);
            r0 eventConsumer = this.f323830d;
            int i16 = this.f323831e;
            kotlin.jvm.internal.o.g(eventConsumer, "eventConsumer");
            gVar.f19533q = eventConsumer;
            gVar.f19532p = i16;
            gVar.f19524e.post(new c43.c(gVar, i16));
        } else if (lVar != null) {
            m2.j("MicroMsg.MagicSclMBFrameBiz", "onCanvasViewCreated canvasId: " + this.f323831e + " stack:" + Log.getStackTraceString(new Throwable()), null);
            int i17 = this.f323831e;
            r0 consumer = this.f323830d;
            t91.r0 r0Var = (t91.r0) lVar;
            kotlin.jvm.internal.o.g(consumer, "consumer");
            m2.j("MicroMsg.MagicSclMBFrameBiz", "setCanvasEventConsumer canvasId:" + i17 + " consumer:" + consumer, null);
            synchronized (r0Var) {
                t91.x0.P = consumer;
            }
            t91.x0.I.a();
        } else {
            MBSurfaceStub mBSurfaceStub = new MBSurfaceStub(this.f323830d.f323880a, null);
            this.f323830d.f323889j.put(Integer.valueOf(this.f323831e), mBSurfaceStub);
            r0 eventConsumer2 = this.f323830d;
            int i18 = this.f323831e;
            kotlin.jvm.internal.o.g(eventConsumer2, "eventConsumer");
            mBSurfaceStub.f139426i = eventConsumer2;
            mBSurfaceStub.f139424g = i18;
            r0 r0Var2 = this.f323830d;
            r0Var2.x(new i(r0Var2, this.f323831e, mBSurfaceStub));
        }
        return oh5.f0.f319900a;
    }
}
