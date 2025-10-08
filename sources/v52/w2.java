package v52;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.FinderLiveRelatedLoader;
import com.tencent.mm.protocal.protobuf.FinderObject;
import g32.n5;
import java.util.Iterator;
import java.util.LinkedList;
import qb2.nc;
import wq4.a02;
import wq4.al2;
import wq4.ct0;
import wq4.g10;
import wq4.jp1;
import wq4.pz1;
import wq4.rq0;
import wq4.y71;

/* loaded from: classes2.dex */
public final class w2 extends u2 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveRelatedLoader f378702f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(FinderLiveRelatedLoader finderLiveRelatedLoader) {
        super(finderLiveRelatedLoader);
        this.f378702f = finderLiveRelatedLoader;
    }

    @Override // v52.u2
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        y71 y71Var;
        jp1 jp1Var;
        rq0 rq0VarA = g32.i4.f235504a.a(6479);
        FinderLiveRelatedLoader finderLiveRelatedLoader = this.f378702f;
        rq0VarA.set(1, Integer.valueOf(finderLiveRelatedLoader.f105851m.f422755k));
        g10 g10Var = new g10();
        g10Var.set(0, finderLiveRelatedLoader.f105851m.f422757m);
        rq0VarA.set(4, g10Var);
        al2 al2Var = new al2();
        al2Var.set(7, Integer.valueOf(finderLiveRelatedLoader.f105851m.f422755k));
        al2Var.set(5, Integer.valueOf(finderLiveRelatedLoader.f105851m.f422755k));
        if (finderLiveRelatedLoader.f105847f) {
            xd2.q qVar = finderLiveRelatedLoader.f105851m;
            y71 y71Var2 = qVar.f422748d;
            FinderObject finderObject = qVar.f422749e;
            qVar.f422745a = finderObject != null ? finderObject.getLive_related_last_buffer() : null;
            finderLiveRelatedLoader.f105847f = false;
            y71Var = y71Var2;
        } else {
            y71Var = null;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = finderLiveRelatedLoader.f105640o;
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        a02 a02VarU = k4Var.U(context, (eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0), getTAG());
        xd2.q qVar2 = finderLiveRelatedLoader.f105851m;
        long j16 = qVar2.f422746b;
        String str = qVar2.f422751g;
        String str2 = qVar2.f422747c;
        if (str2 == null) {
            str2 = "";
        }
        com.tencent.mm.protobuf.g gVar = qVar2.f422745a;
        int i16 = qVar2.f422755k;
        float f16 = qVar2.f422753i;
        float f17 = qVar2.f422754j;
        ct0 ct0Var = qVar2.f422758n;
        LinkedList linkedList = qVar2.f422760p;
        int i17 = qVar2.f422761q;
        int i18 = y1.f378741h;
        a02 a02Var = y1.f378744k;
        if (a02Var == null) {
            a02Var = a02VarU;
        }
        n5 n5Var = new n5(j16, str, str2, gVar, i16, f16, f17, rq0VarA, y71Var, al2Var, ct0Var, linkedList, i17, a02Var, qVar2.f422762r);
        n5Var.T(2);
        n5Var.f235593q = finderLiveRelatedLoader.f105851m.f422759o;
        n5Var.f235590n = finderLiveRelatedLoader.f105849h;
        Iterator it = finderLiveRelatedLoader.f105851m.f422760p.iterator();
        while (it.hasNext()) {
            ((pz1) it.next()).getLong(0);
        }
        new StringBuilder("curIndex:").append(finderLiveRelatedLoader.f105851m.f422761q);
        getTAG();
        return n5Var;
    }
}
