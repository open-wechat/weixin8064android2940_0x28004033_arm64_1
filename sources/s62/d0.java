package s62;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e0 f352189d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var) {
        super(1);
        this.f352189d = e0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderContact finderContact4;
        xa1 it = (xa1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        e0 e0Var = this.f352189d;
        e0Var.getClass();
        k4 k4Var = k4.f304092a;
        th1 th1Var = (th1) it.getCustom(13);
        boolean zD2 = k4Var.d2((th1Var == null || (finderContact4 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact4.getUsername());
        StringBuilder sb6 = new StringBuilder("filterGiftMsg isMySelfMsg:");
        sb6.append(zD2);
        sb6.append(", fromUserName:");
        th1 th1Var2 = (th1) it.getCustom(13);
        sb6.append((th1Var2 == null || (finderContact3 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact3.getUsername());
        sb6.append(", client_msg_id:");
        sb6.append(it.getString(2));
        sb6.append(", type:");
        sb6.append(it.getInteger(1));
        sb6.append(", fromNickName:");
        th1 th1Var3 = (th1) it.getCustom(13);
        sb6.append((th1Var3 == null || (finderContact2 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact2.getNickname());
        sb6.append(",toNickName:");
        th1 th1Var4 = (th1) it.getCustom(0);
        sb6.append((th1Var4 == null || (finderContact = (FinderContact) th1Var4.getCustom(0)) == null) ? null : finderContact.getNickname());
        m2.j(e0Var.f352192c, sb6.toString(), null);
        return Boolean.valueOf(!zD2);
    }
}
