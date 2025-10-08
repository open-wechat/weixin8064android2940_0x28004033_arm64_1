package kb2;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f288127d;

    /* renamed from: e */
    public final /* synthetic */ s f288128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ViewGroup viewGroup, s sVar) {
        super(0);
        this.f288127d = viewGroup;
        this.f288128e = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f288127d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new lb2.s(viewGroup, context, this.f288128e);
    }
}
