package j42;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import fk2.f3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sf2.j5;
import wq4.al2;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f276636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f276637e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(int i16, al2 al2Var) {
        super(0);
        this.f276636d = i16;
        this.f276637e = al2Var;
    }

    @Override // di5.a
    public Object invoke() {
        al2 al2Var;
        List listI = cl2.d0.i(cl2.e0.f24667a, this.f276636d, null, 2, null);
        Iterator it = listI.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            al2Var = this.f276637e;
            if (!zHasNext) {
                break;
            }
            j5 j5Var = (j5) it.next();
            if (j5Var instanceof BaseFinderFeed) {
                if (al2Var != null) {
                    bv4.m mVarC = bv4.n0.c(f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((f3) mVarC).se(((BaseFinderFeed) j5Var).getFeedObject().getFeedObject(), al2Var.getInteger(5), null);
                }
                for (BaseFinderFeed baseFinderFeed : ((BaseFinderFeed) j5Var).getFeedObject().getFoldedFeedList()) {
                    bv4.m mVarC2 = bv4.n0.c(f3.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    ((f3) mVarC2).se(baseFinderFeed.getFeedObject().getFeedObject(), 14, null);
                }
            }
        }
        if (al2Var != null) {
            cl2.k kVar = cl2.k.f24702a;
            int integer = al2Var.getInteger(5);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (obj instanceof BaseFinderFeed) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((BaseFinderFeed) it5.next()).getFeedObject().getFeedObject());
            }
            kVar.a(integer, arrayList2);
        }
        return listI;
    }
}
