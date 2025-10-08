package ls0;

import com.tencent.maas.camstudio.MJCamResourceManager;
import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class i8 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q9 f299693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299694e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.p f299695f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.t f299696g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(q9 q9Var, String str, com.tencent.maas.camstudio.p pVar, com.tencent.maas.camstudio.t tVar) {
        super(2);
        this.f299693d = q9Var;
        this.f299694e = str;
        this.f299695f = pVar;
        this.f299696g = tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g((MJCamSession) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(cb6, "cb");
        MJCamResourceManager mJCamResourceManager = this.f299693d.f299948d;
        t8 t8Var = new t8(cb6);
        mJCamResourceManager.m(this.f299694e, this.f299695f, this.f299696g, t8Var);
        return oh5.f0.f319900a;
    }
}
