package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ws implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ys f432097d;

    public ws(ys ysVar) {
        this.f432097d = ysVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Object objN3 = ys.N3(this.f432097d, "liveGameDataBannerNotify", ((Boolean) obj).booleanValue(), continuation);
        return objN3 == uh5.a.f373049d ? objN3 : oh5.f0.f319900a;
    }
}
