package nb4;

import com.tencent.mm.sdk.platformtools.q3;
import oh5.f0;

/* loaded from: classes13.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f309709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(0);
        this.f309709d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar = this.f309709d;
        um0.h hVar = pVar.f309711e;
        if (hVar != null) {
            um0.i.f374260a.s(hVar);
        }
        q3 q3Var = pVar.f309713g;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        pVar.f309712f.quitSafely();
        return f0.f319900a;
    }
}
