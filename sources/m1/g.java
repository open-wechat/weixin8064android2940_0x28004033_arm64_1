package m1;

import java.util.Collection;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class g extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Collection f301905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Collection collection) {
        super(1);
        this.f301905d = collection;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(this.f301905d.contains(obj));
    }
}
