package sb2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedList;
import md2.k4;
import qb2.d7;
import qb2.fd;
import wq4.jo1;
import wq4.oc1;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class x0 extends p2 {

    /* renamed from: m, reason: collision with root package name */
    public final String f354608m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(r62.a liveBuContext) {
        super(liveBuContext);
        kotlin.jvm.internal.o.g(liveBuContext, "liveBuContext");
        this.f354608m = "CommentItemJoinFansClub";
    }

    @Override // sb2.p2, r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        String string;
        jo1 jo1Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean z16 = msg instanceof d7;
        if (z16) {
            Object objB = msg.B();
            oc1 oc1Var = objB instanceof oc1 ? (oc1) objB : null;
            string = (oc1Var == null || (jo1Var = (jo1) oc1Var.getCustom(0)) == null) ? null : jo1Var.getString(8);
        } else {
            string = a3.f181960a.getResources().getString(R.string.dyq);
        }
        String strG0 = k4.G0(k4.f304092a, msg.a(), msg.i(), false, 4, null);
        String string2 = context.getString(R.string.dlq, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String str = strG0 + string2;
        th1 th1VarP = msg.p();
        LinkedList list = th1VarP != null ? th1VarP.getList(11) : null;
        StringBuilder sb6 = new StringBuilder("badgeInfo size = ");
        sb6.append(list != null ? list.size() : 0);
        com.tencent.mm.sdk.platformtools.m2.j(this.f354608m, sb6.toString(), null);
        q(msg, context, holder, str, list);
        com.tencent.mm.sdk.platformtools.m2.j("CommentItemJoinFansClub", "onBindJoinFansClubMsg:" + z16 + ",sysMsg:" + str + ',', null);
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new d7(msg);
    }

    @Override // r62.h
    public int m() {
        return 20050;
    }
}
