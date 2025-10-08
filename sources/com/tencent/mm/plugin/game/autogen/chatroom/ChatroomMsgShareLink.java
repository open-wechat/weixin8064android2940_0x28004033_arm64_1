package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomMsgShareLink extends f {
    public String desc;
    public JumpInfo jump_info;
    public String pic_url;
    public String title;

    public static final ChatroomMsgShareLink create() {
        return new ChatroomMsgShareLink();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomMsgShareLink)) {
            return false;
        }
        ChatroomMsgShareLink chatroomMsgShareLink = (ChatroomMsgShareLink) fVar;
        return oy0.f.a(this.pic_url, chatroomMsgShareLink.pic_url) && oy0.f.a(this.title, chatroomMsgShareLink.title) && oy0.f.a(this.desc, chatroomMsgShareLink.desc) && oy0.f.a(this.jump_info, chatroomMsgShareLink.jump_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.pic_url;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.title;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.desc;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            JumpInfo jumpInfo = this.jump_info;
            if (jumpInfo != null) {
                aVar.i(4, jumpInfo.computeSize());
                this.jump_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.pic_url;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.title;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.desc;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            JumpInfo jumpInfo2 = this.jump_info;
            return jumpInfo2 != null ? iJ + gl5.a.i(4, jumpInfo2.computeSize()) : iJ;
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
        ChatroomMsgShareLink chatroomMsgShareLink = (ChatroomMsgShareLink) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            chatroomMsgShareLink.pic_url = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            chatroomMsgShareLink.title = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            chatroomMsgShareLink.desc = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            JumpInfo jumpInfo3 = new JumpInfo();
            if (bArr != null && bArr.length > 0) {
                jumpInfo3.parseFrom(bArr);
            }
            chatroomMsgShareLink.jump_info = jumpInfo3;
        }
        return 0;
    }

    public ChatroomMsgShareLink setDesc(String str) {
        this.desc = str;
        return this;
    }

    public ChatroomMsgShareLink setJump_info(JumpInfo jumpInfo) {
        this.jump_info = jumpInfo;
        return this;
    }

    public ChatroomMsgShareLink setPic_url(String str) {
        this.pic_url = str;
        return this;
    }

    public ChatroomMsgShareLink setTitle(String str) {
        this.title = str;
        return this;
    }
}
