package ls0;

import com.tencent.maas.camstudio.MJCamoSession;

/* loaded from: classes15.dex */
public final class ka extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vb f299770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299771e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.t f299772f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(vb vbVar, String str, com.tencent.maas.camstudio.t tVar) {
        super(2);
        this.f299770d = vbVar;
        this.f299771e = str;
        this.f299772f = tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g((MJCamoSession) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(cb6, "cb");
        MJCamoSession mJCamoSession = this.f299770d.f300092i;
        if (mJCamoSession != null) {
            mJCamoSession.D(this.f299771e, this.f299772f, new va(cb6));
        }
        return oh5.f0.f319900a;
    }
}
