package ls0;

import com.tencent.maas.camstudio.MJCamoSession;

/* loaded from: classes15.dex */
public final class qa extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJCamoSession f299957d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa(MJCamoSession mJCamoSession) {
        super(1);
        this.f299957d = mJCamoSession;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l complete = (di5.l) obj;
        kotlin.jvm.internal.o.g(complete, "complete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "teardown start", null);
        MJCamoSession mJCamoSession = this.f299957d;
        mJCamoSession.h();
        mJCamoSession.u0(new pa(mJCamoSession, complete));
        return oh5.f0.f319900a;
    }
}
