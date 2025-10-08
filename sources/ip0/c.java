package ip0;

import di5.l;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f271797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f271798e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, g gVar) {
        super(1);
        this.f271797d = aVar;
        this.f271798e = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        a aVar = this.f271797d;
        aVar.a(fFloatValue);
        float f16 = aVar.f271793d;
        g gVar = this.f271798e;
        gVar.L(f16);
        gVar.K();
        p onValueChangedCallback = gVar.getOnValueChangedCallback();
        if (onValueChangedCallback != null) {
            onValueChangedCallback.invoke(aVar.f271790a, Float.valueOf(aVar.f271793d));
        }
        return f0.f319900a;
    }
}
