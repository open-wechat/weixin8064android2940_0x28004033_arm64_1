package hk1;

import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f262341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(o oVar) {
        super(0);
        this.f262341d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f262341d;
        return Integer.valueOf(nk.a(oVar.getContext()) + nk.h(oVar.getContext()));
    }
}
