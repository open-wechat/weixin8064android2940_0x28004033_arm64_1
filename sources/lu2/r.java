package lu2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgSys;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgTpl;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgContent;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public class r extends x {
    public MMNeat7extView Z;

    /* renamed from: p0, reason: collision with root package name */
    public final h1 f300692p0;

    public r(View view, int i16) {
        super(view, i16);
        this.f300692p0 = new h1();
    }

    @Override // lu2.x
    public void j(ChatroomMsgPack chatroomMsgPack) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        MsgContent msgContent;
        ChatroomMsgSys chatroomMsgSys;
        ChatroomMsgTpl chatroomMsgTpl;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || (chatroomMsgSys = msgContent.chatroom_sys) == null || (chatroomMsgTpl = chatroomMsgSys.chatroom_msg_tpl) == null) {
            return;
        }
        this.f300692p0.a(this.f300710g, chatroomMsgTpl.tpl_block_list, r(), new q(this, chatroomMsgPack));
    }

    @Override // lu2.x
    public boolean l() {
        return true;
    }

    @Override // lu2.x
    public View o(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f300710g).inflate(R.layout.bez, (ViewGroup) null);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) viewInflate.findViewById(R.id.f41591gj3);
        this.Z = mMNeat7extView;
        mMNeat7extView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(mMNeat7extView, new com.tencent.mm.pluginsdk.ui.span.w0(this.Z.getContext())));
        return viewInflate;
    }
}
