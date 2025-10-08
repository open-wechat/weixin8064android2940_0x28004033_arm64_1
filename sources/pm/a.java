package pm;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.t1;
import lq1.v;
import nt0.w1;
import ph5.c1;

/* loaded from: classes7.dex */
public final class a implements t1 {

    /* renamed from: a */
    public final /* synthetic */ n f328678a;

    public a(n nVar) {
        this.f328678a = nVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            n nVar = this.f328678a;
            nVar.b(str, R.string.g2b);
            v vVar = (v) n0.c(v.class);
            oh5.l[] lVarArr = new oh5.l[4];
            lVarArr[0] = new oh5.l("base_chatroom_user_role", Integer.valueOf(((Boolean) ((oh5.n) nVar.f328701h).getValue()).booleanValue() ? 1 : ((Boolean) ((oh5.n) nVar.f328702i).getValue()).booleanValue() ? 2 : 3));
            lVarArr[1] = new oh5.l("room_username", nVar.f328695b);
            lVarArr[2] = new oh5.l("Inviter_username", w1.s());
            lVarArr[3] = new oh5.l("Invitee_username", nVar.f328696c);
            ((kq1.a) vVar).lc("base_chatroom_invite", c1.j(lVarArr), 25772);
        }
    }
}
