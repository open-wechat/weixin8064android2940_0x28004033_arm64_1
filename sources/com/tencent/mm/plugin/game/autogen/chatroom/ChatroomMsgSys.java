package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomMsgSys extends f {
    public ChatroomMsgTpl chatroom_msg_tpl;
    public String title;

    public static final ChatroomMsgSys create() {
        return new ChatroomMsgSys();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomMsgSys)) {
            return false;
        }
        ChatroomMsgSys chatroomMsgSys = (ChatroomMsgSys) fVar;
        return oy0.f.a(this.title, chatroomMsgSys.title) && oy0.f.a(this.chatroom_msg_tpl, chatroomMsgSys.chatroom_msg_tpl);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.title;
            if (str != null) {
                aVar.j(1, str);
            }
            ChatroomMsgTpl chatroomMsgTpl = this.chatroom_msg_tpl;
            if (chatroomMsgTpl != null) {
                aVar.i(2, chatroomMsgTpl.computeSize());
                this.chatroom_msg_tpl.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.title;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            ChatroomMsgTpl chatroomMsgTpl2 = this.chatroom_msg_tpl;
            return chatroomMsgTpl2 != null ? iJ + gl5.a.i(2, chatroomMsgTpl2.computeSize()) : iJ;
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
        ChatroomMsgSys chatroomMsgSys = (ChatroomMsgSys) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            chatroomMsgSys.title = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ChatroomMsgTpl chatroomMsgTpl3 = new ChatroomMsgTpl();
            if (bArr != null && bArr.length > 0) {
                chatroomMsgTpl3.parseFrom(bArr);
            }
            chatroomMsgSys.chatroom_msg_tpl = chatroomMsgTpl3;
        }
        return 0;
    }

    public ChatroomMsgSys setChatroom_msg_tpl(ChatroomMsgTpl chatroomMsgTpl) {
        this.chatroom_msg_tpl = chatroomMsgTpl;
        return this;
    }

    public ChatroomMsgSys setTitle(String str) {
        this.title = str;
        return this;
    }
}
