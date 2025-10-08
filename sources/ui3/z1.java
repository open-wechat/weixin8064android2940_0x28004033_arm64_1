package ui3;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import wm4.k4;

/* loaded from: classes13.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordPluginLayout f373273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xi3.b f373274e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f373275f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(RecordPluginLayout recordPluginLayout, xi3.b bVar, boolean z16) {
        super(0);
        this.f373273d = recordPluginLayout;
        this.f373274e = bVar;
        this.f373275f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        k4 k4Var;
        XEffectConfig xEffectConfig;
        RecordConfigProvider configProvider = this.f373273d.getConfigProvider();
        xi3.b bVar = this.f373274e;
        if (configProvider != null && (xEffectConfig = configProvider.Q) != null && bVar != null) {
            bVar.f424028x = xEffectConfig;
            k4 k4Var2 = bVar.f424026v;
            if (k4Var2 != null) {
                k4Var2.G(xEffectConfig);
            }
        }
        if (bVar != null && (k4Var = bVar.f424026v) != null) {
            k4Var.D(this.f373275f);
        }
        return oh5.f0.f319900a;
    }
}
