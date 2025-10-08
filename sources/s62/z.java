package s62;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import md2.k4;
import pp2.f5;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f352254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(e0 e0Var) {
        super(1);
        this.f352254d = e0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderContact finderContact;
        xa1 it = (xa1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        e0 e0Var = this.f352254d;
        tb2.e eVar = e0Var.f342852a;
        if (!((zd2.v0) eVar.a(zd2.v0.class)).f444206q4) {
            k4 k4Var = k4.f304092a;
            th1 th1Var = (th1) it.getCustom(0);
            if (k4Var.d2((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername())) {
                ((zd2.v0) eVar.a(zd2.v0.class)).f444206q4 = true;
                ((w6) ((f5) bv4.n0.c(f5.class))).xf();
            }
        }
        ld2.g1 g1Var = new ld2.g1(it);
        m2.j(e0Var.f352192c, "filterGiftMsg: giftShowInfo=" + g1Var.hashCode() + ", " + g1Var + ", client_msg_id=" + it.getString(2) + ", local_client_msg_id=" + it.getString(14) + ", quoted_msg_seq=" + it.getLong(3) + ", seq=" + it.getLong(12), null);
        return g1Var;
    }
}
