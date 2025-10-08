package i72;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.th1;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267839d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(xd2.p pVar) {
        super(1);
        this.f267839d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderContact finderContact;
        FinderContact finderContact2;
        th1 th1Var = ((xd2.p) obj).f422736r;
        String username = null;
        String username2 = (th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getUsername();
        th1 th1Var2 = this.f267839d.f422736r;
        if (th1Var2 != null && (finderContact = (FinderContact) th1Var2.getCustom(0)) != null) {
            username = finderContact.getUsername();
        }
        return Boolean.valueOf(kotlin.jvm.internal.o.b(username2, username));
    }
}
