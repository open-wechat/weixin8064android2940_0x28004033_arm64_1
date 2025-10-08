package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomMsgImgLink extends f {
    public JumpInfo jump_info;
    public int pic_height;
    public String pic_url;
    public int pic_width;
    public int playtime;
    public int type;

    public static final ChatroomMsgImgLink create() {
        return new ChatroomMsgImgLink();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomMsgImgLink)) {
            return false;
        }
        ChatroomMsgImgLink chatroomMsgImgLink = (ChatroomMsgImgLink) fVar;
        return oy0.f.a(Integer.valueOf(this.type), Integer.valueOf(chatroomMsgImgLink.type)) && oy0.f.a(this.pic_url, chatroomMsgImgLink.pic_url) && oy0.f.a(Integer.valueOf(this.playtime), Integer.valueOf(chatroomMsgImgLink.playtime)) && oy0.f.a(this.jump_info, chatroomMsgImgLink.jump_info) && oy0.f.a(Integer.valueOf(this.pic_width), Integer.valueOf(chatroomMsgImgLink.pic_width)) && oy0.f.a(Integer.valueOf(this.pic_height), Integer.valueOf(chatroomMsgImgLink.pic_height));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.type);
            String str = this.pic_url;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.playtime);
            JumpInfo jumpInfo = this.jump_info;
            if (jumpInfo != null) {
                aVar.i(4, jumpInfo.computeSize());
                this.jump_info.writeFields(aVar);
            }
            aVar.e(5, this.pic_width);
            aVar.e(6, this.pic_height);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.type) + 0;
            String str2 = this.pic_url;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            int iE2 = iE + gl5.a.e(3, this.playtime);
            JumpInfo jumpInfo2 = this.jump_info;
            if (jumpInfo2 != null) {
                iE2 += gl5.a.i(4, jumpInfo2.computeSize());
            }
            return iE2 + gl5.a.e(5, this.pic_width) + gl5.a.e(6, this.pic_height);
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
        ChatroomMsgImgLink chatroomMsgImgLink = (ChatroomMsgImgLink) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                chatroomMsgImgLink.type = aVar3.g(iIntValue);
                return 0;
            case 2:
                chatroomMsgImgLink.pic_url = aVar3.k(iIntValue);
                return 0;
            case 3:
                chatroomMsgImgLink.playtime = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    JumpInfo jumpInfo3 = new JumpInfo();
                    if (bArr != null && bArr.length > 0) {
                        jumpInfo3.parseFrom(bArr);
                    }
                    chatroomMsgImgLink.jump_info = jumpInfo3;
                }
                return 0;
            case 5:
                chatroomMsgImgLink.pic_width = aVar3.g(iIntValue);
                return 0;
            case 6:
                chatroomMsgImgLink.pic_height = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    public ChatroomMsgImgLink setJump_info(JumpInfo jumpInfo) {
        this.jump_info = jumpInfo;
        return this;
    }

    public ChatroomMsgImgLink setPic_height(int i16) {
        this.pic_height = i16;
        return this;
    }

    public ChatroomMsgImgLink setPic_url(String str) {
        this.pic_url = str;
        return this;
    }

    public ChatroomMsgImgLink setPic_width(int i16) {
        this.pic_width = i16;
        return this;
    }

    public ChatroomMsgImgLink setPlaytime(int i16) {
        this.playtime = i16;
        return this;
    }

    public ChatroomMsgImgLink setType(int i16) {
        this.type = i16;
        return this;
    }
}
