package ae2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.th1;

/* loaded from: classes3.dex */
public final class b0 extends a0 {

    /* renamed from: a */
    public final m f2585a;

    /* renamed from: b */
    public final n f2586b;

    public b0(m songInfo, n nVar) {
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        this.f2585a = songInfo;
        this.f2586b = nVar;
    }

    @Override // ae2.a0
    public boolean a(a0 newState) {
        th1 th1Var;
        FinderContact finderContact;
        th1 th1Var2;
        FinderContact finderContact2;
        kotlin.jvm.internal.o.g(newState, "newState");
        if (b0.class != newState.getClass()) {
            return true;
        }
        b0 b0Var = (b0) newState;
        String username = null;
        m mVar = this.f2585a;
        String username2 = (mVar == null || (th1Var2 = mVar.f2661b) == null || (finderContact2 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact2.getUsername();
        m mVar2 = b0Var.f2585a;
        if (mVar2 != null && (th1Var = mVar2.f2661b) != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
            username = finderContact.getUsername();
        }
        return (kotlin.jvm.internal.o.b(username2, username) && kotlin.jvm.internal.o.b(this.f2586b, b0Var.f2586b)) ? false : true;
    }
}
