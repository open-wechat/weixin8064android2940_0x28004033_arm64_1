package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomMsgTpl extends f {
    public LinkedList<TplBlock> tpl_block_list = new LinkedList<>();

    public static final ChatroomMsgTpl create() {
        return new ChatroomMsgTpl();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof ChatroomMsgTpl) && oy0.f.a(this.tpl_block_list, ((ChatroomMsgTpl) fVar).tpl_block_list);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.tpl_block_list);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.tpl_block_list) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.tpl_block_list.clear();
            hl5.a aVar = new hl5.a(bArr, f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        ChatroomMsgTpl chatroomMsgTpl = (ChatroomMsgTpl) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            TplBlock tplBlock = new TplBlock();
            if (bArr2 != null && bArr2.length > 0) {
                tplBlock.parseFrom(bArr2);
            }
            chatroomMsgTpl.tpl_block_list.add(tplBlock);
        }
        return 0;
    }

    public ChatroomMsgTpl setTpl_block_list(LinkedList<TplBlock> linkedList) {
        this.tpl_block_list = linkedList;
        return this;
    }
}
