package s62;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import nt0.w1;
import wq4.de1;
import wq4.ku1;
import wq4.tf1;
import wq4.th1;
import wq4.xa1;
import zd2.t4;

/* loaded from: classes3.dex */
public final class i1 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352203c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352203c = "LiveTopDescInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        com.tencent.mm.protobuf.g byteString;
        LinkedList list;
        FinderContact finderContact;
        FinderContact finderContact2;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        de1 de1Var = new de1();
        if (xa1Var != null && (byteString = xa1Var.getByteString(4)) != null) {
            th1 th1Var = (th1) xa1Var.getCustom(13);
            if (!kotlin.jvm.internal.o.b((th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getUsername(), w1.s())) {
                th1 th1Var2 = (th1) xa1Var.getCustom(13);
                String username = (th1Var2 == null || (finderContact = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact.getUsername();
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                if (!kotlin.jvm.internal.o.b(username, np2.c.e(context))) {
                    de1Var.parseFrom(byteString.g());
                    ku1 ku1Var = new ku1();
                    ku1Var.set(8, new th1());
                    th1 th1Var3 = (th1) ku1Var.getCustom(8);
                    if (th1Var3 != null && (list = th1Var3.getList(11)) != null) {
                        tf1 tf1Var = new tf1();
                        tf1Var.set(0, -10001);
                        tf1Var.set(4, a3.f181960a.getResources().getString(R.string.f47445nj1));
                        list.add(tf1Var);
                    }
                    ku1Var.set(0, de1Var.getString(0));
                    ku1Var.set(2, de1Var.getString(1));
                    tb2.e eVar = this.f342852a;
                    ((t4) eVar.a(t4.class)).f444088i.clear();
                    ((t4) eVar.a(t4.class)).f444088i.add(ku1Var);
                }
            }
        }
        m2.j(this.f352203c, "receiver promote msg: " + ah0.b0.g(de1Var), null);
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20121};
    }
}
