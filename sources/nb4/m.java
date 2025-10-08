package nb4;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f309708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar) {
        super(0);
        this.f309708d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        int i17;
        int i18;
        int i19;
        p pVar = this.f309708d;
        Surface surface = pVar.f309736d;
        um0.g gVar = um0.i.f374260a;
        int i26 = pVar.f309734b;
        int i27 = pVar.f309733a;
        if (surface == null) {
            i17 = 18;
            i18 = i26;
            i16 = i27;
        } else {
            i16 = 0;
            i17 = 30;
            i18 = 0;
        }
        pVar.f309711e = um0.g.l(gVar, surface, null, i16, i18, null, i17, null);
        m2.j("MicroMsg.VLog.VLogRemuxSurface", "initGL succ", null);
        lm0.c cVarB = lm0.b.b(true, 9L);
        int i28 = pVar.f309714h;
        if (i28 <= 0 || (i19 = pVar.f309715i) <= 0) {
            m2.j("MicroMsg.VLog.VLogRemuxSurface", "[OpenGL] init productionTexObj, width:" + i27 + ", height:" + i26, null);
            lm0.c.b(cVarB, pVar.f309733a, pVar.f309734b, 0, null, 0, 0, 60, null);
        } else {
            m2.j("MicroMsg.VLog.VLogRemuxSurface", "[OpenGL] init productionTexObj, width:" + i28 + ", height:" + i19, null);
            lm0.c.b(cVarB, pVar.f309714h, pVar.f309715i, 0, null, 0, 0, 60, null);
        }
        pVar.f309735c = cVarB;
        StringBuilder sb6 = new StringBuilder("[OpenGL] init egl environment after, surface: ");
        sb6.append(pVar.f309736d);
        sb6.append(", eglEnv: ");
        um0.h hVar = pVar.f309711e;
        sb6.append(hVar != null ? hVar.f374258c : null);
        m2.j("MicroMsg.VLog.VLogRemuxSurface", sb6.toString(), null);
        return f0.f319900a;
    }
}
