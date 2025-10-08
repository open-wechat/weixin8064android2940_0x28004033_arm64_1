package ct4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f205976d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h0 h0Var) {
        super(1);
        this.f205976d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h0 h0Var = this.f205976d;
        r rVar = (r) h0Var.f292782d;
        if (rVar != null) {
            rVar.f205995f = null;
        }
        if (rVar != null) {
            rVar.c();
        }
        StringBuilder sb6 = new StringBuilder("continuation is cancel ");
        r rVar2 = (r) h0Var.f292782d;
        sb6.append(rVar2 != null ? rVar2.f205994e : null);
        sb6.append(' ');
        r rVar3 = (r) h0Var.f292782d;
        sb6.append(rVar3 != null ? Integer.valueOf(rVar3.hashCode()) : null);
        m2.j("MicroMsg.Pipeline.Pipeline", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
