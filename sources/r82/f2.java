package r82;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f343198d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f343198d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderLiveKTVReportStruct it = (FinderLiveKTVReportStruct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        v82.a[] aVarArr = v82.a.f380202d;
        it.q("TimeOut");
        String string = ((JSONObject) this.f343198d.f292782d).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        it.p(wk5.i0.r(string, ",", ";", false));
        return oh5.f0.f319900a;
    }
}
