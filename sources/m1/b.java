package m1;

import java.util.Collection;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Collection f301898d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Collection collection) {
        super(1);
        this.f301898d = collection;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(this.f301898d.contains(obj));
    }
}
