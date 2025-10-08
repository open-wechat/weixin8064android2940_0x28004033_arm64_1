package tj2;

import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f365013d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar) {
        super(0);
        this.f365013d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        hf2.a0.E = 2;
        l lVar = this.f365013d;
        lVar.E3();
        lVar.getActivity().finish();
        return f0.f319900a;
    }
}
