package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomMsgText extends f {
    public String content;

    public static final ChatroomMsgText create() {
        return new ChatroomMsgText();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof ChatroomMsgText) && oy0.f.a(this.content, ((ChatroomMsgText) fVar).content);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.content;
            if (str != null) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.content;
            if (str2 != null) {
                return 0 + gl5.a.j(1, str2);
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
        ChatroomMsgText chatroomMsgText = (ChatroomMsgText) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        chatroomMsgText.content = aVar3.k(iIntValue);
        return 0;
    }

    public ChatroomMsgText setContent(String str) {
        this.content = str;
        return this;
    }
}
