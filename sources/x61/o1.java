package x61;

import com.tencent.mm.sdk.platformtools.l2;
import java.util.Map;

/* loaded from: classes8.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ boolean f420958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(boolean z16) {
        super(2);
        this.f420958d = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Map outRes = (Map) obj2;
        kotlin.jvm.internal.o.g(outRes, "outRes");
        outRes.put("locationEnabled", Boolean.valueOf(!this.f420958d ? !(l2.a() || l2.b()) : !(f0.f420935n.get() || f0.f420936o.get())));
        return oh5.f0.f319900a;
    }
}
