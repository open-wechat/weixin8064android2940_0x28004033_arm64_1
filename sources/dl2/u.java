package dl2;

import java.util.function.Predicate;
import sf2.d3;

/* loaded from: classes12.dex */
public final class u implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d3 f214872a;

    public u(d3 d3Var) {
        this.f214872a = d3Var;
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        return kotlin.jvm.internal.o.b(((d3) obj).field_mediaId, this.f214872a.field_mediaId);
    }
}
