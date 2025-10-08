package lu2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgImgCard;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgContent;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes9.dex */
public final class i extends x {
    public ImageView Z;

    /* renamed from: p0, reason: collision with root package name */
    public ImageView f300652p0;

    /* renamed from: x0, reason: collision with root package name */
    public MMNeat7extView f300653x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(View itemView, int i16) {
        super(itemView, i16);
        kotlin.jvm.internal.o.g(itemView, "itemView");
    }

    @Override // lu2.x
    public void j(ChatroomMsgPack chatroomMsgPack) throws Exception {
        MsgContent msgContent;
        ChatroomMsgImgCard chatroomMsgImgCard;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || (chatroomMsgImgCard = msgContent.chatroom_img_card) == null) {
            return;
        }
        aw2.v vVar = new aw2.v();
        vVar.f10146e = false;
        aw2.y yVarA = aw2.y.a();
        ImageView imageView = this.Z;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("bgImg");
            throw null;
        }
        yVarA.e(imageView, chatroomMsgImgCard.pic_url, vVar.a(), null);
        if (chatroomMsgImgCard.show_video_play) {
            ImageView imageView2 = this.f300652p0;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("playImg");
                throw null;
            }
            imageView2.setVisibility(0);
        } else {
            ImageView imageView3 = this.f300652p0;
            if (imageView3 == null) {
                kotlin.jvm.internal.o.o("playImg");
                throw null;
            }
            imageView3.setVisibility(8);
        }
        MMNeat7extView mMNeat7extView = this.f300653x0;
        if (mMNeat7extView != null) {
            mMNeat7extView.b(chatroomMsgImgCard.desc);
        } else {
            kotlin.jvm.internal.o.o("descTv");
            throw null;
        }
    }

    @Override // lu2.x
    public View o(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f300710g).inflate(R.layout.bep, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.hak);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.Z = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.h8u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f300652p0 = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.h8t);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f300653x0 = (MMNeat7extView) viewFindViewById3;
        return viewInflate;
    }

    @Override // lu2.x
    public void v(View view) {
        MsgContent msgContent;
        ChatroomMsgImgCard chatroomMsgImgCard;
        ChatroomMsgPack chatroomMsgPack = this.f300713m;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || (chatroomMsgImgCard = msgContent.chatroom_img_card) == null || r()) {
            return;
        }
        bu2.y.h(this.f300710g, chatroomMsgImgCard.img_jump_info);
    }
}
