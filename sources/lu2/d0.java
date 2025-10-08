package lu2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;

/* loaded from: classes9.dex */
public class d0 extends o55.r {

    /* renamed from: l1, reason: collision with root package name */
    public final /* synthetic */ View f300629l1;

    /* renamed from: p1, reason: collision with root package name */
    public final /* synthetic */ x f300630p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(x xVar, Context context, View view) {
        super(context);
        this.f300630p1 = xVar;
        this.f300629l1 = view;
    }

    @Override // o55.r
    public boolean n(int i16, int i17) {
        x xVar = this.f300630p1;
        if (xVar.r() || xVar.l()) {
            return false;
        }
        ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
        if (chatroomMsgPack != null) {
            com.tencent.mm.game.report.g.f64197a.g(1L, 27L, xVar.f300712i, xVar.f300711h, chatroomMsgPack.seq, chatroomMsgPack.from_username, 0L, xVar.X);
        }
        View view = this.f300629l1;
        if (view.getParent() != null) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.n(i16, i17);
    }

    @Override // o55.r, android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        View view = this.f300629l1;
        if (view.getParent() != null) {
            view.getParent().requestDisallowInterceptTouchEvent(false);
        }
        super.onDismiss();
    }
}
