package r82;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;

/* loaded from: classes3.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.l f343133d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(oh5.l lVar) {
        super(1);
        this.f343133d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        ch0.j jVar;
        String string;
        ch0.j jVar2;
        ch0.j jVar3;
        FinderLiveKTVReportStruct it = (FinderLiveKTVReportStruct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        oh5.l lVar = this.f343133d;
        it.f54334k = (lVar == null || (jVar3 = (ch0.j) lVar.f319908e) == null) ? 0 : jVar3.f23798f;
        String str2 = "";
        if (lVar == null || (jVar2 = (ch0.j) lVar.f319908e) == null || (str = jVar2.f23799g) == null) {
            str = "";
        }
        it.p(str);
        if (lVar != null && (jVar = (ch0.j) lVar.f319908e) != null && (string = Integer.valueOf(jVar.f23797e).toString()) != null) {
            str2 = string;
        }
        it.q(str2);
        return oh5.f0.f319900a;
    }
}
