package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import com.tencent.mm.xeffect.effect.EffectManager;

/* loaded from: classes13.dex */
public final class m0 implements kj3.r {

    /* renamed from: a */
    public final /* synthetic */ long f335340a;

    /* renamed from: b */
    public final /* synthetic */ kj3.y f335341b;

    /* renamed from: c */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335342c;

    public m0(long j16, kj3.y yVar, MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout) {
        this.f335340a = j16;
        this.f335341b = yVar;
        this.f335342c = multiVideoFullScreenPluginLayout;
    }

    @Override // kj3.r
    public void a() {
        kb4.g gVar = kb4.g.f288272a;
        EffectManager effectManager = kb4.g.f288277f;
        kotlin.jvm.internal.o.d(effectManager);
        effectManager.e(this.f335340a);
    }

    @Override // kj3.r
    public void b() {
        kb4.g gVar = kb4.g.f288272a;
        EffectManager effectManager = kb4.g.f288277f;
        kotlin.jvm.internal.o.d(effectManager);
        effectManager.n(this.f335340a);
    }

    @Override // kj3.r
    public void c(float f16, float f17, float f18, float f19) {
        kb4.g gVar = kb4.g.f288272a;
        EffectManager effectManager = kb4.g.f288277f;
        kotlin.jvm.internal.o.d(effectManager);
        effectManager.l(this.f335341b.f290693h);
        this.f335342c.getMultiPreviewPlugin().B();
    }
}
