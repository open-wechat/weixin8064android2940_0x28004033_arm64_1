package lu2;

import android.text.SpannableStringBuilder;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;

/* loaded from: classes9.dex */
public class u implements f1 {

    /* renamed from: a */
    public final /* synthetic */ ChatroomMsgPack f300698a;

    /* renamed from: b */
    public final /* synthetic */ v f300699b;

    public u(v vVar, ChatroomMsgPack chatroomMsgPack) {
        this.f300699b = vVar;
        this.f300698a = chatroomMsgPack;
    }

    @Override // lu2.f1
    public void a(SpannableStringBuilder spannableStringBuilder) throws Exception {
        if (spannableStringBuilder != null) {
            this.f300699b.Z.b(spannableStringBuilder);
        }
    }

    @Override // lu2.f1
    public void b(long j16) {
        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
        v vVar = this.f300699b;
        long j17 = vVar.f300712i;
        long j18 = vVar.f300711h;
        ChatroomMsgPack chatroomMsgPack = this.f300698a;
        fVar.g(1L, j16, j17, j18, chatroomMsgPack.seq, chatroomMsgPack.from_username, 0L, vVar.X);
    }
}
