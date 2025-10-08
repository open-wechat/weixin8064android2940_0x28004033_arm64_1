package lu2;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.TickleInfo;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes9.dex */
public class n implements f1 {

    /* renamed from: a */
    public final /* synthetic */ ChatroomMsgPack f300681a;

    /* renamed from: b */
    public final /* synthetic */ o f300682b;

    public n(o oVar, ChatroomMsgPack chatroomMsgPack) {
        this.f300682b = oVar;
        this.f300681a = chatroomMsgPack;
    }

    @Override // lu2.f1
    public void a(SpannableStringBuilder spannableStringBuilder) throws Exception {
        du2.h hVar;
        if (spannableStringBuilder != null) {
            o oVar = this.f300682b;
            MMNeat7extView mMNeat7extView = oVar.Z;
            oVar.getClass();
            ChatroomMsgPack chatroomMsgPack = this.f300681a;
            TickleInfo tickleInfo = chatroomMsgPack.msg_options.tickle_info;
            if (tickleInfo != null && tickleInfo.is_tickle && (hVar = oVar.N) != null) {
                hu2.e eVar = (hu2.e) hVar;
                if (eVar.field_userName.equals(chatroomMsgPack.from_username) || eVar.field_userName.equals(chatroomMsgPack.msg_options.tickle_info.to_username)) {
                    spannableStringBuilder.setSpan(new StyleSpan(1), 0, spannableStringBuilder.length(), 18);
                }
            }
            mMNeat7extView.b(spannableStringBuilder);
        }
    }

    @Override // lu2.f1
    public void b(long j16) {
        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
        o oVar = this.f300682b;
        long j17 = oVar.f300712i;
        long j18 = oVar.f300711h;
        ChatroomMsgPack chatroomMsgPack = this.f300681a;
        fVar.g(1L, j16, j17, j18, chatroomMsgPack.seq, chatroomMsgPack.from_username, 0L, oVar.X);
    }
}
