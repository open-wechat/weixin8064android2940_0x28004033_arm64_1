package nd2;

import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f310252a;

    /* renamed from: b, reason: collision with root package name */
    public final tb2.e f310253b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f310254c;

    public x0(MMActivity activity, tb2.e liveData) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f310252a = activity;
        this.f310253b = liveData;
        this.f310254c = new LinkedList();
    }

    public final b1 a(h3 h3Var, int i16) {
        e1 e1Var = e1.f310141a;
        a1 a1Var = (a1) e1.f310144d.get(h3Var);
        if (a1Var == null) {
            return null;
        }
        b1 b1VarB = ((y0) a1Var).b(i16);
        b1VarB.c(((zd2.v0) this.f310253b.a(zd2.v0.class)).f444185n);
        return b1VarB;
    }
}
