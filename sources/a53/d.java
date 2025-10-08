package a53;

import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f1230d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar) {
        super(1);
        this.f1230d = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        o oVar = this.f1230d.f1243f;
        if (oVar != null) {
            oVar.a(q.f1250e, username);
        }
        return f0.f319900a;
    }
}
