package qr2;

import oh5.f0;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f339343d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(t tVar) {
        super(1);
        this.f339343d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l callback = (di5.l) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f339343d.b(false, false, true, new l(callback));
        return f0.f319900a;
    }
}
