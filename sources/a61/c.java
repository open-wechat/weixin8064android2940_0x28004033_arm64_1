package a61;

import java.util.Set;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class c extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f1380d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Set set) {
        super(1);
        this.f1380d = set;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f1380d.add(it);
        return f0.f319900a;
    }
}
