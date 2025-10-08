package xm2;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public final class ma extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ di5.p f425073d;

    /* renamed from: e */
    public final /* synthetic */ na f425074e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(di5.p pVar, na naVar) {
        super(2);
        this.f425073d = pVar;
        this.f425074e = naVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Long lValueOf = Long.valueOf(((Number) obj).longValue() - this.f425074e.f425089a);
        this.f425073d.invoke(lValueOf, (Bitmap) obj2);
        return oh5.f0.f319900a;
    }
}
