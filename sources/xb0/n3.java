package xb0;

import com.tencent.mm.autogen.events.WebSearchHalfScreenStatusChangeEvent;
import dl.n20;

/* loaded from: classes9.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f422106d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(int i16) {
        super(2);
        this.f422106d = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String event = (String) obj;
        String _data = (String) obj2;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(_data, "_data");
        if (event.length() > 0) {
            WebSearchHalfScreenStatusChangeEvent webSearchHalfScreenStatusChangeEvent = new WebSearchHalfScreenStatusChangeEvent();
            int i16 = this.f422106d;
            n20 n20Var = webSearchHalfScreenStatusChangeEvent.f52328g;
            n20Var.f213643a = i16;
            n20Var.f213644b = event;
            n20Var.f213645c = _data;
            webSearchHalfScreenStatusChangeEvent.e();
        }
        return oh5.f0.f319900a;
    }
}
