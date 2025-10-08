package nd2;

import com.tencent.mm.ui.MMActivity;
import qb2.w6;
import wq4.jo1;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a */
    public final MMActivity f310242a;

    /* renamed from: b */
    public final tb2.e f310243b;

    public v(MMActivity activity, tb2.e liveData) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f310242a = activity;
        this.f310243b = liveData;
    }

    public static final xa1 a(v vVar, com.tencent.mm.protobuf.g gVar, int i16) {
        vVar.getClass();
        xa1 xa1Var = new xa1();
        xa1Var.set(1, Integer.valueOf(i16));
        th1 th1Var = new th1();
        th1Var.set(11, ((zd2.v0) vVar.f310243b.a(zd2.v0.class)).f444155h);
        xa1Var.set(13, th1Var);
        xa1Var.set(4, gVar);
        return xa1Var;
    }

    public static final jo1 b(v vVar) {
        vVar.getClass();
        z52.h hVar = (z52.h) w6.f335066d.get("MMFinderLiveGift100001");
        if (hVar != null) {
            return hVar.e1();
        }
        return null;
    }
}
