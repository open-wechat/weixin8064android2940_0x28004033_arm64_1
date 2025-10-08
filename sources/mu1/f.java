package mu1;

import android.content.Context;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f307000d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f307000d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f307000d.f307003g.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new lu1.b(context, new LinkedList());
    }
}
