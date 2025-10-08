package lu2;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgApp;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.Color;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgContent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class c extends x {
    public ImageView Z;

    /* renamed from: l1 */
    public TextView f300618l1;

    /* renamed from: p0 */
    public Button f300619p0;

    /* renamed from: x0 */
    public TextView f300620x0;

    /* renamed from: y0 */
    public TextView f300621y0;

    public c(View view, int i16) {
        super(view, i16);
    }

    @Override // lu2.x
    public void j(ChatroomMsgPack chatroomMsgPack) {
        MsgContent msgContent;
        ChatroomMsgApp chatroomMsgApp;
        String str;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || (chatroomMsgApp = msgContent.chatroom_app) == null) {
            return;
        }
        this.f300620x0.setText(chatroomMsgApp.title);
        if (x8.K0(chatroomMsgApp.des)) {
            this.f300621y0.setVisibility(8);
        } else {
            this.f300621y0.setVisibility(0);
            this.f300621y0.setText(chatroomMsgApp.des);
        }
        if (x8.K0(chatroomMsgApp.second_des)) {
            this.f300618l1.setVisibility(8);
        } else {
            this.f300618l1.setVisibility(0);
            this.f300618l1.setText(chatroomMsgApp.second_des);
        }
        GradientDrawable gradientDrawable = (GradientDrawable) this.f300619p0.getBackground();
        if (gradientDrawable != null) {
            Color color = chatroomMsgApp.button_bg_color;
            if (color == null || (str = color.dark_color) == null) {
                str = null;
            }
            gradientDrawable.setColor(bu2.y.k(str, R.color.ae));
        }
        this.f300619p0.setText(chatroomMsgApp.button_des);
        Object tag = this.Z.getTag();
        if ((tag instanceof String) && ((String) tag).equals(chatroomMsgApp.bg_pic_url)) {
            return;
        }
        aw2.y.a().e(null, chatroomMsgApp.bg_pic_url, null, new b(this, chatroomMsgApp));
    }

    @Override // lu2.x
    public View o(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f300710g).inflate(R.layout.ben, (ViewGroup) null);
        this.Z = (ImageView) viewInflate.findViewById(R.id.a1h);
        Button button = (Button) viewInflate.findViewById(R.id.a1g);
        this.f300619p0 = button;
        button.setClickable(false);
        this.f300620x0 = (TextView) viewInflate.findViewById(R.id.a1n);
        this.f300621y0 = (TextView) viewInflate.findViewById(R.id.a1j);
        this.f300618l1 = (TextView) viewInflate.findViewById(R.id.a1m);
        return viewInflate;
    }

    @Override // lu2.x
    public void v(View view) {
        MsgContent msgContent;
        long j16;
        ChatroomMsgPack chatroomMsgPack = this.f300713m;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || msgContent.chatroom_app == null || r()) {
            return;
        }
        int iH = bu2.y.h(this.f300710g, this.f300713m.msg_content.chatroom_app.jump_info);
        if (iH == 1) {
            j16 = 6;
        } else if (iH == 2) {
            j16 = 7;
        } else if (iH != 3) {
            return;
        } else {
            j16 = 28;
        }
        long j17 = j16;
        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
        long j18 = this.f300712i;
        long j19 = this.f300711h;
        ChatroomMsgPack chatroomMsgPack2 = this.f300713m;
        fVar.g(1L, j17, j18, j19, chatroomMsgPack2.seq, chatroomMsgPack2.from_username, 0L, this.X);
    }
}
