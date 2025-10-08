package xb4;

import android.os.Bundle;
import oh5.f0;
import ui3.y;
import ui3.z;

/* loaded from: classes13.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s f422242d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(s sVar) {
        super(1);
        this.f422242d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        mj3.d dVar;
        mj3.d dVar2;
        mj3.d dVar3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        s sVar = this.f422242d;
        if (zBooleanValue) {
            kj3.a aVar = sVar.f422263t;
            if (aVar != null && (dVar = aVar.f290587c) != null) {
                dVar.d(0L, 2147483647L);
            }
        } else {
            kj3.a aVar2 = sVar.f422263t;
            if (aVar2 != null) {
                aVar2.f290586b = null;
            }
            if (aVar2 != null && (dVar3 = aVar2.f290587c) != null) {
                dVar3.d(sVar.f422261r, sVar.f422262s);
            }
            kj3.a aVar3 = sVar.f422263t;
            long jC = (aVar3 == null || (dVar2 = aVar3.f290587c) == null) ? sVar.f422259p : dVar2.c();
            sVar.f422263t = null;
            y yVar = y.f373228n2;
            z zVar = sVar.f289929d;
            z.p(zVar, yVar, null, 2, null);
            y yVar2 = y.f373207b2;
            Bundle bundle = new Bundle();
            bundle.putLong("PARAM_1_LONG", jC);
            zVar.l(yVar2, bundle);
        }
        return f0.f319900a;
    }
}
