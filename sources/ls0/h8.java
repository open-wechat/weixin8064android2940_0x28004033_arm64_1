package ls0;

import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class h8 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q9 f299667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.t f299669f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(q9 q9Var, String str, com.tencent.maas.camstudio.t tVar) {
        super(2);
        this.f299667d = q9Var;
        this.f299668e = str;
        this.f299669f = tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g((MJCamSession) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(cb6, "cb");
        this.f299667d.f299948d.l(this.f299668e, this.f299669f, new t8(cb6));
        return oh5.f0.f319900a;
    }
}
