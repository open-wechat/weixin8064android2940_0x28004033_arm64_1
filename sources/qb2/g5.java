package qb2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.is1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f334385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb2.e f334386e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(pp2.m4 m4Var, tb2.e eVar) {
        super(4);
        this.f334385d = m4Var;
        this.f334386e = eVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        pp2.m4 m4Var = this.f334385d;
        if (iIntValue2 == 0 && iIntValue == 0) {
            ArrayList arrayList = ((zd2.b5) ((zd2.v0) this.f334386e.a(zd2.v0.class)).business(zd2.b5.class)).f443607f;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                th1 th1Var = (th1) it.next();
                is1 is1Var = new is1();
                FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
                is1Var.set(0, finderContact != null ? finderContact.getNickname() : null);
                is1Var.set(1, Integer.valueOf((int) th1Var.getLong(15)));
                arrayList2.add(is1Var);
            }
            m4Var.a(arrayList2);
        } else {
            m4Var.a(ph5.p0.f327427d);
        }
        return oh5.f0.f319900a;
    }
}
