package lu2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes9.dex */
public class w extends x {
    public MMNeat7extView Z;

    public w(View view, int i16) {
        super(view, i16);
    }

    @Override // lu2.x
    public void j(ChatroomMsgPack chatroomMsgPack) throws Exception {
        this.Z.b(this.f300710g.getString(R.string.fkx));
    }

    @Override // lu2.x
    public View o(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f300710g).inflate(R.layout.f45191bf0, (ViewGroup) null);
        this.Z = (MMNeat7extView) viewInflate.findViewById(R.id.f41591gj3);
        return viewInflate;
    }
}
