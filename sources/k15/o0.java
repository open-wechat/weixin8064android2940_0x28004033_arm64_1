package k15;

import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(2);
        this.f285688d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String event = (String) obj;
        String data = (String) obj2;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        di5.p pVar = (di5.p) ((oh5.n) this.f285688d.f195683z).getValue();
        if (pVar != null) {
            pVar.invoke(event, data);
        }
        return oh5.f0.f319900a;
    }
}
