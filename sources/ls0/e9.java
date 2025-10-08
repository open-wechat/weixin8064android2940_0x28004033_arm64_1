package ls0;

import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes6.dex */
public final class e9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q9 f299550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f299551e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(q9 q9Var, di5.l lVar) {
        super(2);
        this.f299550d = q9Var;
        this.f299551e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camSession.N(new d9(this.f299550d, this.f299551e, cb6));
        return oh5.f0.f319900a;
    }
}
