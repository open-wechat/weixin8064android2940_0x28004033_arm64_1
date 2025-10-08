package rf4;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;

/* loaded from: classes4.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f344984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f344985e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        super(1);
        this.f344984d = h0Var;
        this.f344985e = h0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bankcard it = (Bankcard) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.E0()) {
            this.f344984d.f292782d = it;
            return Boolean.TRUE;
        }
        if (!it.K0()) {
            return Boolean.FALSE;
        }
        this.f344985e.f292782d = it;
        return Boolean.TRUE;
    }
}
