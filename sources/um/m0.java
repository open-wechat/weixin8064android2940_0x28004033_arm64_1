package um;

import android.util.Pair;
import android.view.View;
import com.tencent.mm.chatroom.ui.uic.SelectWxChatRoomAddMemberUIC$recordMsgNetSceneEventIListener$2$1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.t3;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f374201d;

    public m0(w0 w0Var) {
        this.f374201d = w0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/uic/SelectWxChatRoomAddMemberUIC$onCreate$2$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.SelectWxChatRoomAddMemberUIC", "click warn to retry", null);
        w0 w0Var = this.f374201d;
        w0Var.f374234o = null;
        w0Var.f374238s = null;
        w0Var.f374232m = false;
        w0Var.f374236q = false;
        w0Var.f374231i = true;
        w0Var.f374235p = true;
        w0Var.M3();
        ((a15.e) ((d90.v0) bv4.n0.c(d90.v0.class))).getClass();
        List list = t3.f190173a.f190124a;
        if (x8.L0(list)) {
            m2.s("MicroMsg.SelectWxChatRoomAddMemberUIC", "onCreate: msgList is Empty", null);
        } else {
            w0Var.f374237r = new ArrayList(list);
        }
        Pair pairI = t3.i(w0Var.getActivity(), "msginfo@fakeuser", true, "msginfo@fakeuser");
        w0Var.f374233n = pairI;
        if (((Boolean) pairI.second).booleanValue()) {
            w0Var.N3();
        } else {
            ((SelectWxChatRoomAddMemberUIC$recordMsgNetSceneEventIListener$2$1) ((oh5.n) w0Var.f374239t).getValue()).alive();
        }
        cp3.a.a().f205216h++;
        m2.j("MicroMsg.SelectWxChatRoomAddMemberUIC", "click warn to retry, msgId:%s direct:%s", Long.valueOf(((g73.a) w0Var.f374233n.first).f236580a), w0Var.f374233n.second);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/uic/SelectWxChatRoomAddMemberUIC$onCreate$2$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
