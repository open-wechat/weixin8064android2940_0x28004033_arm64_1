package jh4;

import oh5.f0;

/* loaded from: classes6.dex */
public final class l extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ m f280085d;

    /* renamed from: e */
    public final /* synthetic */ String f280086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, String str) {
        super(3);
        this.f280085d = mVar;
        this.f280086e = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        c cVar = (c) this.f280085d.f280076b;
        String str = this.f280086e;
        lf0.g gVar = new lf0.g();
        gVar.h("err_code", (Integer) obj2);
        gVar.h("err_msg", "fail");
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        c.v(cVar, str, string, null, 4, null);
        return f0.f319900a;
    }
}
