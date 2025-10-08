package qh1;

import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class h extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f336990d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(WeakReference weakReference) {
        super(1);
        this.f336990d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ue.e.e(new g(this.f336990d, it));
        return f0.f319900a;
    }
}
