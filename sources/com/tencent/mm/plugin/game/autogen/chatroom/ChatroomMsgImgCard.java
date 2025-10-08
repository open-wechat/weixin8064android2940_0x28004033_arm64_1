package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomMsgImgCard extends f {
    public String desc;
    public JumpInfo img_jump_info;
    public String pic_url;
    public boolean show_video_play;

    public static final ChatroomMsgImgCard create() {
        return new ChatroomMsgImgCard();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomMsgImgCard)) {
            return false;
        }
        ChatroomMsgImgCard chatroomMsgImgCard = (ChatroomMsgImgCard) fVar;
        return oy0.f.a(this.pic_url, chatroomMsgImgCard.pic_url) && oy0.f.a(this.desc, chatroomMsgImgCard.desc) && oy0.f.a(this.img_jump_info, chatroomMsgImgCard.img_jump_info) && oy0.f.a(Boolean.valueOf(this.show_video_play), Boolean.valueOf(chatroomMsgImgCard.show_video_play));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.pic_url;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.desc;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            JumpInfo jumpInfo = this.img_jump_info;
            if (jumpInfo != null) {
                aVar.i(3, jumpInfo.computeSize());
                this.img_jump_info.writeFields(aVar);
            }
            aVar.a(4, this.show_video_play);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.pic_url;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.desc;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            JumpInfo jumpInfo2 = this.img_jump_info;
            if (jumpInfo2 != null) {
                iJ += gl5.a.i(3, jumpInfo2.computeSize());
            }
            return iJ + gl5.a.a(4, this.show_video_play);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        ChatroomMsgImgCard chatroomMsgImgCard = (ChatroomMsgImgCard) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            chatroomMsgImgCard.pic_url = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            chatroomMsgImgCard.desc = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            chatroomMsgImgCard.show_video_play = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            JumpInfo jumpInfo3 = new JumpInfo();
            if (bArr != null && bArr.length > 0) {
                jumpInfo3.parseFrom(bArr);
            }
            chatroomMsgImgCard.img_jump_info = jumpInfo3;
        }
        return 0;
    }

    public ChatroomMsgImgCard setDesc(String str) {
        this.desc = str;
        return this;
    }

    public ChatroomMsgImgCard setImg_jump_info(JumpInfo jumpInfo) {
        this.img_jump_info = jumpInfo;
        return this;
    }

    public ChatroomMsgImgCard setPic_url(String str) {
        this.pic_url = str;
        return this;
    }

    public ChatroomMsgImgCard setShow_video_play(boolean z16) {
        this.show_video_play = z16;
        return this;
    }
}
