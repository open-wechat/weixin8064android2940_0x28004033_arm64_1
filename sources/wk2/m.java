package wk2;

import wq4.pr0;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f392960d;

    /* renamed from: e */
    public final /* synthetic */ pr0 f392961e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, pr0 pr0Var) {
        super(0);
        this.f392960d = pVar;
        this.f392961e = pr0Var;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar = this.f392960d;
        pVar.f393014f.notifyDataSetChanged();
        ah0.v.T(1000L, new l(pVar, this.f392961e));
        return oh5.f0.f319900a;
    }
}
