package pa4;

import hu0.j1;

/* loaded from: classes9.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f326215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f326216e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(j1 j1Var, String str) {
        super(1);
        this.f326215d = j1Var;
        this.f326216e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q callback = (q) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        callback.b(this.f326215d.f264994b, this.f326216e);
        return oh5.f0.f319900a;
    }
}
