package ls0;

import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class e8 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q9 f299547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299548e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.t f299549f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8(q9 q9Var, String str, com.tencent.maas.camstudio.t tVar) {
        super(2);
        this.f299547d = q9Var;
        this.f299548e = str;
        this.f299549f = tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g((MJCamSession) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(cb6, "cb");
        this.f299547d.f299948d.j(this.f299548e, this.f299549f, new t8(cb6));
        return oh5.f0.f319900a;
    }
}
