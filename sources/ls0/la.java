package ls0;

import com.tencent.maas.camstudio.MJCamoSession;

/* loaded from: classes15.dex */
public final class la extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.p f299804e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.t f299805f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(String str, com.tencent.maas.camstudio.p pVar, com.tencent.maas.camstudio.t tVar) {
        super(2);
        this.f299803d = str;
        this.f299804e = pVar;
        this.f299805f = tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        va vaVar = new va(cb6);
        camoSession.E(this.f299803d, this.f299804e, this.f299805f, vaVar);
        return oh5.f0.f319900a;
    }
}
