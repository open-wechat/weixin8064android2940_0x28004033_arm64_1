package ob4;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f317710d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar) {
        super(1);
        this.f317710d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        m2.j("MicroMsg.VLogDecoder", "onDecodeEnd", null);
        di5.l lVar = this.f317710d.f317716c;
        if (lVar != null) {
            lVar.invoke(Long.valueOf(jLongValue));
        }
        return f0.f319900a;
    }
}
