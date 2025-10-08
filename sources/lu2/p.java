package lu2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgShareLink;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgContent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes9.dex */
public final class p extends x {
    public ImageView Z;

    /* renamed from: p0, reason: collision with root package name */
    public MMNeat7extView f300687p0;

    /* renamed from: x0, reason: collision with root package name */
    public MMNeat7extView f300688x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(View itemView, int i16) {
        super(itemView, i16);
        kotlin.jvm.internal.o.g(itemView, "itemView");
    }

    @Override // lu2.x
    public void j(ChatroomMsgPack chatroomMsgPack) throws Exception {
        MsgContent msgContent;
        ChatroomMsgShareLink chatroomMsgShareLink;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || (chatroomMsgShareLink = msgContent.chatroom_share_link) == null) {
            return;
        }
        if (x8.K0(chatroomMsgShareLink.pic_url)) {
            ImageView imageView = this.Z;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("rightImg");
                throw null;
            }
            imageView.setVisibility(8);
        } else {
            ImageView imageView2 = this.Z;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("rightImg");
                throw null;
            }
            imageView2.setVisibility(0);
        }
        aw2.v vVar = new aw2.v();
        vVar.f10146e = false;
        aw2.y yVarA = aw2.y.a();
        ImageView imageView3 = this.Z;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("rightImg");
            throw null;
        }
        yVarA.e(imageView3, chatroomMsgShareLink.pic_url, vVar.a(), null);
        MMNeat7extView mMNeat7extView = this.f300687p0;
        if (mMNeat7extView == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        mMNeat7extView.b(chatroomMsgShareLink.title);
        MMNeat7extView mMNeat7extView2 = this.f300688x0;
        if (mMNeat7extView2 != null) {
            mMNeat7extView2.b(chatroomMsgShareLink.desc);
        } else {
            kotlin.jvm.internal.o.o("descTv");
            throw null;
        }
    }

    @Override // lu2.x
    public View o(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f300710g).inflate(R.layout.bey, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.f43135mt2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.Z = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.f43136mt3);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f300687p0 = (MMNeat7extView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.f43134mt1);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f300688x0 = (MMNeat7extView) viewFindViewById3;
        return viewInflate;
    }

    @Override // lu2.x
    public void v(View view) {
        MsgContent msgContent;
        ChatroomMsgShareLink chatroomMsgShareLink;
        ChatroomMsgPack chatroomMsgPack = this.f300713m;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || (chatroomMsgShareLink = msgContent.chatroom_share_link) == null || r()) {
            return;
        }
        bu2.y.h(this.f300710g, chatroomMsgShareLink.jump_info);
    }
}
