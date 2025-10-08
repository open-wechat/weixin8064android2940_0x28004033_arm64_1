package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import com.tencent.mm.xeffect.effect.EffectManager;

/* loaded from: classes13.dex */
public final class k1 implements kj3.r {

    /* renamed from: a */
    public final /* synthetic */ long f335331a;

    /* renamed from: b */
    public final /* synthetic */ kj3.y f335332b;

    /* renamed from: c */
    public final /* synthetic */ MultiVideoPluginLayout f335333c;

    public k1(long j16, kj3.y yVar, MultiVideoPluginLayout multiVideoPluginLayout) {
        this.f335331a = j16;
        this.f335332b = yVar;
        this.f335333c = multiVideoPluginLayout;
    }

    @Override // kj3.r
    public void a() {
        kb4.g gVar = kb4.g.f288272a;
        EffectManager effectManager = kb4.g.f288277f;
        kotlin.jvm.internal.o.d(effectManager);
        effectManager.e(this.f335331a);
    }

    @Override // kj3.r
    public void b() {
        kb4.g gVar = kb4.g.f288272a;
        EffectManager effectManager = kb4.g.f288277f;
        kotlin.jvm.internal.o.d(effectManager);
        effectManager.n(this.f335331a);
    }

    @Override // kj3.r
    public void c(float f16, float f17, float f18, float f19) {
        kb4.g gVar = kb4.g.f288272a;
        EffectManager effectManager = kb4.g.f288277f;
        kotlin.jvm.internal.o.d(effectManager);
        effectManager.l(this.f335332b.f290693h);
        this.f335333c.getMultiPreviewPlugin().B();
    }
}
