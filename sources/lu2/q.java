package lu2;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class q implements f1 {

    /* renamed from: a */
    public final /* synthetic */ ChatroomMsgPack f300690a;

    /* renamed from: b */
    public final /* synthetic */ r f300691b;

    public q(r rVar, ChatroomMsgPack chatroomMsgPack) {
        this.f300691b = rVar;
        this.f300690a = chatroomMsgPack;
    }

    @Override // lu2.f1
    public void a(SpannableStringBuilder spannableStringBuilder) throws Exception {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (spannableStringBuilder != null) {
            String str = this.f300690a.msg_content.chatroom_sys.title;
            boolean zK0 = x8.K0(str);
            r rVar = this.f300691b;
            if (zK0) {
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
            } else {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = rVar.f300710g;
                ((w90.e) xVar).getClass();
                SpannableString spannableString = new SpannableString(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
                spannableString.setSpan(new com.tencent.mm.plugin.game.chatroom.view.k0(str, rVar.f300710g.getResources().getColor(R.color.BW_100_Alpha_0_3), rVar.f300710g.getResources().getColor(R.color.BW_100_Alpha_0_8), (int) (s65.x.a(rVar.f300710g, 10.0f) * is4.a.q(rVar.f300710g)), s65.x.a(rVar.f300710g, 13.0f), s65.x.a(rVar.f300710g, 6.0f), s65.x.a(rVar.f300710g, 6.0f), s65.x.a(rVar.f300710g, 3.0f), s65.x.a(rVar.f300710g, 3.0f)), 0, str.length(), 33);
                spannableStringBuilder2.append((CharSequence) spannableString).append((CharSequence) "  ").append((CharSequence) spannableStringBuilder);
            }
            rVar.Z.b(spannableStringBuilder2);
        }
    }

    @Override // lu2.f1
    public void b(long j16) {
        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
        r rVar = this.f300691b;
        long j17 = rVar.f300712i;
        long j18 = rVar.f300711h;
        ChatroomMsgPack chatroomMsgPack = this.f300690a;
        fVar.g(1L, j16, j17, j18, chatroomMsgPack.seq, chatroomMsgPack.from_username, 0L, rVar.X);
    }
}
