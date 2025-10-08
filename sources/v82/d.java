package v82;

import b32.h;
import b32.s1;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import kotlin.jvm.internal.o;
import wq4.jp1;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a */
    public final FinderLiveKTVReportStruct f380215a;

    /* renamed from: b */
    public final long f380216b;

    public d(f fVar, String uId, String sId) {
        o.g(uId, "uId");
        o.g(sId, "sId");
        FinderLiveKTVReportStruct finderLiveKTVReportStruct = new FinderLiveKTVReportStruct();
        jp1 jp1Var = ((x0) fVar.f443727d.a(x0.class)).f444317q;
        finderLiveKTVReportStruct.f54329f = jp1Var != null ? jp1Var.getLong(0) : 0L;
        finderLiveKTVReportStruct.f54330g = ((x0) fVar.f443727d.a(x0.class)).f444313m;
        s1 s1VarB = h.f11556a.b(((v0) fVar.business(v0.class)).f444185n);
        finderLiveKTVReportStruct.f54331h = finderLiveKTVReportStruct.b("AnchorNickName", s1VarB != null ? s1VarB.G0() : "", true);
        finderLiveKTVReportStruct.f54332i = w4.d(a3.f181960a);
        finderLiveKTVReportStruct.f54328e = finderLiveKTVReportStruct.b("UniqueId", uId, true);
        finderLiveKTVReportStruct.f54327d = finderLiveKTVReportStruct.b("SongId", sId, true);
        this.f380215a = finderLiveKTVReportStruct;
        this.f380216b = System.currentTimeMillis();
    }
}
