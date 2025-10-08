package t1;

import java.util.Collection;
import java.util.List;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f360142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Collection f360143e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(int i16, Collection collection) {
        super(1);
        this.f360142d = i16;
        this.f360143e = collection;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.addAll(this.f360142d, this.f360143e));
    }
}
