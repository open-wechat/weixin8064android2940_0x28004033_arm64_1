package s62;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import java.util.LinkedList;
import md2.k4;
import wq4.th1;
import wq4.xa1;
import x52.nl;

/* loaded from: classes3.dex */
public final class h0 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352200c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352200c = "LiveGiftWallInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        Iterator it = msgList.iterator();
        while (it.hasNext()) {
            xa1 xa1Var = (xa1) it.next();
            String username = null;
            m2.j(this.f352200c, "msgType = " + xa1Var.getInteger(1), null);
            tb2.e eVar = this.f342852a;
            ((ld2.e1) ((zd2.v0) eVar.a(zd2.v0.class)).f444149g).b(new j82.c(xa1Var));
            k4 k4Var = k4.f304092a;
            if (!k4Var.C1(eVar) && k4Var.h0() == 1 && xa1Var.getInteger(1) == 20090) {
                th1 th1Var = (th1) xa1Var.getCustom(13);
                if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                    username = finderContact.getUsername();
                }
                if (k4Var.d2(username)) {
                    nl nlVar = nl.f420402a;
                    if (((Boolean) nl.f420480j5.p()).booleanValue() || !rg0.j1.u().d().o(y2.USERINFO_FINDER_LIVE_GIFT_WALL_FIRST_TOP_BOOLEAN_SYNC, false)) {
                        if (!rg0.j1.u().d().o(y2.USERINFO_ACCOUNT_LIVE_VISITOR_HONOR_RANK_SWITCH_ENABLE_BOOLEAN_SYNC, false)) {
                            rg0.j1.u().d().x(y2.USERINFO_FINDER_LIVE_GIFT_WALL_FIRST_TOP_BOOLEAN_SYNC, Boolean.TRUE);
                            ah0.v.V(new g0(xa1Var));
                        }
                    }
                }
            }
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20090, 20091, 20092};
    }
}
