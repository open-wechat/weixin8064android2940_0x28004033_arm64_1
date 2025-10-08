package lu2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgImgLink;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgContent;

/* loaded from: classes9.dex */
public final class m extends x {
    public ImageView Z;

    /* renamed from: l1, reason: collision with root package name */
    public View f300675l1;

    /* renamed from: p0, reason: collision with root package name */
    public ImageView f300676p0;

    /* renamed from: x0, reason: collision with root package name */
    public ImageView f300677x0;

    /* renamed from: y0, reason: collision with root package name */
    public TextView f300678y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(View itemView, int i16) {
        super(itemView, i16);
        kotlin.jvm.internal.o.g(itemView, "itemView");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    @Override // lu2.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack r21) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lu2.m.j(com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack):void");
    }

    @Override // lu2.x
    public View o(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f300710g).inflate(R.layout.beq, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.f41592gj4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.Z = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.gj6);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f300676p0 = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.gj8);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f300677x0 = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.gj9);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f300678y0 = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.gj7);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f300675l1 = viewFindViewById5;
        return viewInflate;
    }

    @Override // lu2.x
    public void v(View view) {
        MsgContent msgContent;
        ChatroomMsgImgLink chatroomMsgImgLink;
        long j16;
        ChatroomMsgPack chatroomMsgPack = this.f300713m;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || (chatroomMsgImgLink = msgContent.chatroom_img_link) == null || r()) {
            return;
        }
        int iH = bu2.y.h(this.f300710g, chatroomMsgImgLink.jump_info);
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
        com.tencent.mm.game.report.f.j(fVar, 1L, j17, j18, j19, chatroomMsgPack2.seq, chatroomMsgPack2.from_username, 0L, this.X, null, 256, null);
    }
}
