package wf3;

import androidx.lifecycle.d1;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f f391601d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar) {
        super(1);
        this.f391601d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List usernameList = (List) obj;
        o.g(usernameList, "usernameList");
        f fVar = this.f391601d;
        kotlinx.coroutines.l.d(d1.a(fVar), null, null, new b(fVar, usernameList, null), 3, null);
        return f0.f319900a;
    }
}
