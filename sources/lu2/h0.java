package lu2;

import android.view.MenuItem;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import rg0.j1;
import tw4.t4;

/* loaded from: classes9.dex */
public class h0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f300649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f300650e;

    public h0(x xVar, long j16) {
        this.f300650e = xVar;
        this.f300649d = j16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 9530) {
            x xVar = this.f300650e;
            j1.d().g(new eu2.a(xVar.S, this.f300649d));
            ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
            if (chatroomMsgPack != null) {
                com.tencent.mm.game.report.g.f64197a.g(10L, 2L, xVar.f300712i, xVar.f300711h, chatroomMsgPack.seq, chatroomMsgPack.from_username, 0L, xVar.X);
            }
        }
    }
}
