package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomMsgPackExtend extends f {
    public String brief_content;
    public ChatroomMsgPack msg_pack;
    public ChatroomUserData user_data;

    public static final ChatroomMsgPackExtend create() {
        return new ChatroomMsgPackExtend();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomMsgPackExtend)) {
            return false;
        }
        ChatroomMsgPackExtend chatroomMsgPackExtend = (ChatroomMsgPackExtend) fVar;
        return oy0.f.a(this.msg_pack, chatroomMsgPackExtend.msg_pack) && oy0.f.a(this.user_data, chatroomMsgPackExtend.user_data) && oy0.f.a(this.brief_content, chatroomMsgPackExtend.brief_content);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            ChatroomMsgPack chatroomMsgPack = this.msg_pack;
            if (chatroomMsgPack != null) {
                aVar.i(1, chatroomMsgPack.computeSize());
                this.msg_pack.writeFields(aVar);
            }
            ChatroomUserData chatroomUserData = this.user_data;
            if (chatroomUserData != null) {
                aVar.i(2, chatroomUserData.computeSize());
                this.user_data.writeFields(aVar);
            }
            String str = this.brief_content;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            ChatroomMsgPack chatroomMsgPack2 = this.msg_pack;
            int i17 = chatroomMsgPack2 != null ? 0 + gl5.a.i(1, chatroomMsgPack2.computeSize()) : 0;
            ChatroomUserData chatroomUserData2 = this.user_data;
            if (chatroomUserData2 != null) {
                i17 += gl5.a.i(2, chatroomUserData2.computeSize());
            }
            String str2 = this.brief_content;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        ChatroomMsgPackExtend chatroomMsgPackExtend = (ChatroomMsgPackExtend) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                ChatroomMsgPack chatroomMsgPack3 = new ChatroomMsgPack();
                if (bArr != null && bArr.length > 0) {
                    chatroomMsgPack3.parseFrom(bArr);
                }
                chatroomMsgPackExtend.msg_pack = chatroomMsgPack3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            chatroomMsgPackExtend.brief_content = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ChatroomUserData chatroomUserData3 = new ChatroomUserData();
            if (bArr2 != null && bArr2.length > 0) {
                chatroomUserData3.parseFrom(bArr2);
            }
            chatroomMsgPackExtend.user_data = chatroomUserData3;
        }
        return 0;
    }

    public ChatroomMsgPackExtend setBrief_content(String str) {
        this.brief_content = str;
        return this;
    }

    public ChatroomMsgPackExtend setMsg_pack(ChatroomMsgPack chatroomMsgPack) {
        this.msg_pack = chatroomMsgPack;
        return this;
    }

    public ChatroomMsgPackExtend setUser_data(ChatroomUserData chatroomUserData) {
        this.user_data = chatroomUserData;
        return this;
    }
}
