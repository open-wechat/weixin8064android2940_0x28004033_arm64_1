package in3;

import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.fi5;

/* loaded from: classes13.dex */
public final class a extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f271229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h0 h0Var) {
        super(3);
        this.f271229d = h0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        ((Number) obj3).longValue();
        if (zBooleanValue) {
            b.f271230a.c(true, jLongValue);
            r4 r4Var = b.f271232c;
            if (r4Var != null) {
                r4Var.remove("key_crash_info");
            }
        } else {
            b.f271230a.c(false, 0L);
            r4 r4Var2 = b.f271232c;
            if (r4Var2 != null) {
                r4Var2.D("key_crash_info", ((fi5) this.f271229d.f292782d).toByteArray());
            }
        }
        return f0.f319900a;
    }
}
