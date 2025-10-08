package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomMsgNotice extends f {
    public ChatroomMsgTpl chatroom_msg_tpl;

    public static final ChatroomMsgNotice create() {
        return new ChatroomMsgNotice();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof ChatroomMsgNotice) && oy0.f.a(this.chatroom_msg_tpl, ((ChatroomMsgNotice) fVar).chatroom_msg_tpl);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            ChatroomMsgTpl chatroomMsgTpl = this.chatroom_msg_tpl;
            if (chatroomMsgTpl != null) {
                aVar.i(1, chatroomMsgTpl.computeSize());
                this.chatroom_msg_tpl.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            ChatroomMsgTpl chatroomMsgTpl2 = this.chatroom_msg_tpl;
            if (chatroomMsgTpl2 != null) {
                return 0 + gl5.a.i(1, chatroomMsgTpl2.computeSize());
            }
            return 0;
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
        ChatroomMsgNotice chatroomMsgNotice = (ChatroomMsgNotice) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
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
            chatroomMsgNotice.chatroom_msg_tpl = chatroomMsgTpl3;
        }
        return 0;
    }

    public ChatroomMsgNotice setChatroom_msg_tpl(ChatroomMsgTpl chatroomMsgTpl) {
        this.chatroom_msg_tpl = chatroomMsgTpl;
        return this;
    }
}
