package r82;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;

/* loaded from: classes3.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f343157d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f343157d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        FinderLiveKTVReportStruct it = (FinderLiveKTVReportStruct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        id2.b bVar = (id2.b) this.f343157d.f292782d;
        if (bVar == null || (str = bVar.f269344b) == null) {
            str = "";
        }
        it.p(str);
        v82.a[] aVarArr = v82.a.f380202d;
        it.q("loadSoFail");
        return oh5.f0.f319900a;
    }
}
