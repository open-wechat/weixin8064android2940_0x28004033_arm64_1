package fe;

import com.tencent.luggage.sdk.processes.s;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class j extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.h f227972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(com.tencent.luggage.sdk.processes.h hVar) {
        super(1);
        this.f227972d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s record = (s) obj;
        o.g(record, "record");
        this.f227972d.b(record);
        return f0.f319900a;
    }
}
