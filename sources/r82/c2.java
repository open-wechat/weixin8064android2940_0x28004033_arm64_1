package r82;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;
import wq4.sq1;
import wq4.vq1;

/* loaded from: classes3.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sq1 f343149d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(sq1 sq1Var) {
        super(1);
        this.f343149d = sq1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderLiveKTVReportStruct it = (FinderLiveKTVReportStruct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("play_info isEmpty: ");
        sq1 sq1Var = this.f343149d;
        sb6.append(sq1Var.f410100o == null);
        sb6.append(" resource_info isEmpty: ");
        vq1 vq1Var = sq1Var.f410100o;
        sb6.append((vq1Var != null ? vq1Var.f412737e : null) == null);
        it.p(sb6.toString());
        v82.a[] aVarArr = v82.a.f380202d;
        it.q("ResourceEmpty");
        return oh5.f0.f319900a;
    }
}
