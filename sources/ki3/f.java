package ki3;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f290022d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ViewGroup viewGroup) {
        super(0);
        this.f290022d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f290022d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new fk3.a(context, viewGroup, true);
    }
}
