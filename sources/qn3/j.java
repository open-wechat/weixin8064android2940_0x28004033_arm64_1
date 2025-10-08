package qn3;

import tw4.e0;

/* loaded from: classes14.dex */
public final class j implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f338232a;

    public j(l lVar) {
        this.f338232a = lVar;
    }

    public void a(float f16, float f17) {
        Float fValueOf = Float.valueOf(f16);
        Float fValueOf2 = Float.valueOf(f17);
        if (fValueOf == null || fValueOf2 == null) {
            return;
        }
        w wVar = this.f338232a.f338246l;
        fValueOf.floatValue();
        float fFloatValue = fValueOf2.floatValue();
        if (wVar.f338284b == null) {
            return;
        }
        wVar.d();
        s sVar = wVar.f338292j;
        float f18 = sVar.f338279b;
        ym3.a aVar = wVar.f338284b;
        if (aVar != null) {
            aVar.c();
        }
        wVar.a();
        wVar.a();
        float f19 = wVar.f338288f;
        float f26 = fFloatValue - f19;
        float f27 = wVar.f338290h;
        if (f26 > f27) {
            wVar.f338288f = fFloatValue;
            if (wVar.f338289g != 1) {
                wVar.f338289g = 1;
                m mVar = wVar.f338285c;
                if (mVar != null) {
                    ((n) mVar).a(wVar.a() ? 1 : 2);
                }
            }
        } else if (f19 - fFloatValue > f27) {
            wVar.f338288f = fFloatValue;
            if (wVar.f338289g != 2) {
                wVar.f338289g = 2;
                m mVar2 = wVar.f338285c;
                if (mVar2 != null) {
                    ((n) mVar2).b(wVar.a() ? 1 : 2);
                }
            }
        }
        if (sVar.f338278a && Math.abs(sVar.f338279b - fFloatValue) <= 0.001d) {
            sVar.f338278a = false;
            wVar.f338289g = 0;
        }
        ym3.a aVar2 = wVar.f338284b;
        float fC = aVar2 != null ? aVar2.c() : 1.0f;
        u uVar = new u(wVar);
        v vVar = new v(wVar);
        q qVar = wVar.f338286d;
        kotlin.jvm.internal.o.d(qVar);
        if (!qVar.f338275a) {
            if (fFloatValue - fC > wVar.f338291i) {
                uVar.invoke();
                return;
            } else {
                vVar.invoke();
                return;
            }
        }
        q qVar2 = wVar.f338286d;
        kotlin.jvm.internal.o.d(qVar2);
        if (fFloatValue - qVar2.f338277c > wVar.f338291i) {
            uVar.invoke();
            return;
        }
        q qVar3 = wVar.f338286d;
        kotlin.jvm.internal.o.d(qVar3);
        if (fFloatValue - qVar3.f338276b > wVar.f338291i) {
            uVar.invoke();
        } else {
            vVar.invoke();
        }
    }
}
