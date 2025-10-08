package ls0;

import com.tencent.maas.camstudio.MJCamoSession;

/* loaded from: classes6.dex */
public final class hb extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vb f299672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f299673e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb(vb vbVar, di5.l lVar) {
        super(2);
        this.f299672d = vbVar;
        this.f299673e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camoSession.e0(new gb(this.f299672d, this.f299673e, cb6));
        return oh5.f0.f319900a;
    }
}
