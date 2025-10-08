package q83;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f333678d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(3);
        this.f333678d = gVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ByteBuffer data = (ByteBuffer) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        o.g(data, "data");
        data.position(0);
        di5.q qVar = this.f333678d.f333687h;
        if (qVar != null) {
            qVar.invoke(data, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        return f0.f319900a;
    }
}
