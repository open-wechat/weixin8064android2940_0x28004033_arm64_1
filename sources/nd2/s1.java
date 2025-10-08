package nd2;

import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f310229a;

    /* renamed from: b, reason: collision with root package name */
    public final tb2.e f310230b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f310231c;

    public s1(MMActivity activity, tb2.e liveData) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f310229a = activity;
        this.f310230b = liveData;
        this.f310231c = new LinkedList();
    }

    public static /* synthetic */ b1 b(s1 s1Var, h3 h3Var, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 1;
        }
        return s1Var.a(h3Var, i16);
    }

    public final b1 a(h3 h3Var, int i16) {
        e1 e1Var = e1.f310141a;
        a1 a1Var = (a1) e1.f310144d.get(h3Var);
        if (a1Var == null) {
            return null;
        }
        b1 b1VarB = ((y0) a1Var).b(i16);
        b1VarB.c(((zd2.v0) this.f310230b.a(zd2.v0.class)).f444185n);
        return b1VarB;
    }
}
