package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f352339d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352340e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f352341f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(kotlin.jvm.internal.e0 e0Var, RefreshLoadMoreLayout refreshLoadMoreLayout, kotlin.jvm.internal.e0 e0Var2) {
        super(1);
        this.f352339d = e0Var;
        this.f352340e = refreshLoadMoreLayout;
        this.f352341f = e0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        kotlin.jvm.internal.e0 e0Var = this.f352339d;
        int iB = fi5.d.b(fFloatValue - e0Var.f292774d);
        if (iB < 0) {
            iB = 0;
        }
        this.f352340e.getRecyclerView().scrollBy(0, iB);
        this.f352341f.f292774d += iB;
        e0Var.f292774d = fFloatValue;
        return oh5.f0.f319900a;
    }
}
