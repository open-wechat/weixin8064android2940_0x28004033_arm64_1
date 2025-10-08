package bg3;

import java.util.List;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class g extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f15700d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(List list) {
        super(1);
        this.f15700d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return (e) this.f15700d.get(((Number) obj).intValue());
    }
}
