package t1;

import java.util.Collection;
import java.util.List;

/* loaded from: classes5.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Collection f360146d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Collection collection) {
        super(1);
        this.f360146d = collection;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.retainAll(this.f360146d));
    }
}
