package s82;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;
import oh5.f0;

/* loaded from: classes14.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y82.d f353773d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(y82.d dVar) {
        super(1);
        this.f353773d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderLiveKTVReportStruct it = (FinderLiveKTVReportStruct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        y82.d dVar = this.f353773d;
        it.f54339p = dVar.f432859d;
        it.f54340q = dVar.f432860e;
        it.f54334k = dVar.f432857b;
        it.p(dVar.f432858c);
        return f0.f319900a;
    }
}
