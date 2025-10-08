package gc;

import kotlin.Result;
import oh5.f0;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f237231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(di5.l lVar) {
        super(1);
        this.f237231d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String path = (String) obj;
        kotlin.jvm.internal.o.g(path, "path");
        this.f237231d.invoke(Result.m310boximpl(Result.m311constructorimpl(path)));
        return f0.f319900a;
    }
}
