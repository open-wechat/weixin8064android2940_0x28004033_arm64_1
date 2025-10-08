package nd2;

import com.tencent.mm.ui.MMActivity;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: c */
    public static final i f310209c = new i(null);

    /* renamed from: a */
    public final MMActivity f310210a;

    /* renamed from: b */
    public final tb2.e f310211b;

    public p(MMActivity activity, tb2.e liveData) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f310210a = activity;
        this.f310211b = liveData;
    }

    public static final xa1 a(p pVar, com.tencent.mm.protobuf.g gVar, int i16) {
        pVar.getClass();
        xa1 xa1Var = new xa1();
        xa1Var.set(1, Integer.valueOf(i16));
        th1 th1Var = new th1();
        th1Var.set(11, ((zd2.v0) pVar.f310211b.a(zd2.v0.class)).f444155h);
        xa1Var.set(13, th1Var);
        xa1Var.set(4, gVar);
        return xa1Var;
    }
}
