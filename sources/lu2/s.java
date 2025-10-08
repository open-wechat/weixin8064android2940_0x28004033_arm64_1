package lu2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgContent;
import com.tencent.mm.ui.widget.MMNeat7extView;
import tw4.g4;

/* loaded from: classes9.dex */
public class s extends x {
    public MMNeat7extView Z;

    public s(View view, int i16) {
        super(view, i16);
    }

    @Override // lu2.x
    public void j(ChatroomMsgPack chatroomMsgPack) throws Exception {
        MsgContent msgContent;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || msgContent.chatroom_text == null) {
            return;
        }
        MMNeat7extView mMNeat7extView = this.Z;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = chatroomMsgPack.msg_content.chatroom_text.content;
        ((w90.e) xVar).getClass();
        mMNeat7extView.b(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f300710g, str));
    }

    @Override // lu2.x
    public View o(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f300710g).inflate(R.layout.f45191bf0, (ViewGroup) null);
        this.Z = (MMNeat7extView) viewInflate.findViewById(R.id.f41591gj3);
        return viewInflate;
    }

    @Override // lu2.x
    public void s(g4 g4Var) {
        int iY = g4Var.y(9531);
        int iY2 = g4Var.y(9532);
        if (g4Var.findItem(1001) == null) {
            Context context = this.f300710g;
            if (iY >= 0) {
                g4Var.e(1001, iY + 1, context.getString(R.string.f46330sr), R.raw.icons_filled_copy, 0, false);
            } else if (iY2 >= 0) {
                g4Var.e(1001, iY2 + 1, context.getString(R.string.f46330sr), R.raw.icons_filled_copy, 0, false);
            } else {
                g4Var.e(1001, 0, context.getString(R.string.f46330sr), R.raw.icons_filled_copy, 0, false);
            }
        }
    }

    @Override // lu2.x
    public void w(int i16) {
        if (i16 == 1001) {
            com.tencent.mm.sdk.platformtools.b0.e(this.Z.a());
            Context context = this.f300710g;
            tw4.e1.V(context, context.getString(R.string.f46332st));
        }
    }
}
