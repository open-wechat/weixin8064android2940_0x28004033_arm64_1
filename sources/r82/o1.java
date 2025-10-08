package r82;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;

/* loaded from: classes3.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ae2.r f343265d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(ae2.r rVar) {
        super(1);
        this.f343265d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderLiveKTVReportStruct it = (FinderLiveKTVReportStruct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ae2.d dVar = this.f343265d.f2680a;
        it.f54337n = dVar == ae2.d.f2592e ? 1 : 0;
        it.f54338o = dVar != ae2.d.f2594g ? 0 : 1;
        return oh5.f0.f319900a;
    }
}
