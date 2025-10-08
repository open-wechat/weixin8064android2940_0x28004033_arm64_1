package ko2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f292701d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(e0 e0Var) {
        super(2);
        this.f292701d = e0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        m2.j("FinderLiveNoticeBigCardWidget", "#initView next_confirm click", null);
        di5.a aVar = this.f292701d.E;
        if (aVar != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
