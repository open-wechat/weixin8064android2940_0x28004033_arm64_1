package ff4;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import rg0.j1;
import wq4.si3;

/* loaded from: classes10.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ si3 f228727d;

    /* renamed from: e */
    public final /* synthetic */ int f228728e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(si3 si3Var, int i16) {
        super(0);
        this.f228727d = si3Var;
        this.f228728e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArray = this.f228727d.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        String str = new String(byteArray, wk5.c.f393262c);
        j1.u().d().y(this.f228728e + "USERINFO_WECOIN_PRICE_LIST_RESPONSE_STRING_SYNC", str);
        return f0.f319900a;
    }
}
