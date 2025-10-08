package xb0;

import com.tencent.mm.autogen.events.WebSearchHalfScreenStatusChangeEvent;
import dl.n20;

/* loaded from: classes9.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f422107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f422108e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(di5.p pVar, int i16) {
        super(2);
        this.f422107d = pVar;
        this.f422108e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String status = (String) obj;
        String str = (String) obj2;
        kotlin.jvm.internal.o.g(status, "status");
        String str2 = kotlin.jvm.internal.o.b(status, "STATE_DRAGGING") ? "heightWillChange" : kotlin.jvm.internal.o.b(status, "STATE_IDLE") ? "heightDidChange" : "";
        if (str2.length() > 0) {
            WebSearchHalfScreenStatusChangeEvent webSearchHalfScreenStatusChangeEvent = new WebSearchHalfScreenStatusChangeEvent();
            int i16 = this.f422108e;
            n20 n20Var = webSearchHalfScreenStatusChangeEvent.f52328g;
            n20Var.f213643a = i16;
            n20Var.f213644b = str2;
            webSearchHalfScreenStatusChangeEvent.e();
        }
        di5.p pVar = this.f422107d;
        if (pVar == null) {
            return null;
        }
        pVar.invoke(status, str);
        return oh5.f0.f319900a;
    }
}
