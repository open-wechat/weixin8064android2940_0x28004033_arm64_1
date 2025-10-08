package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomJumpInfo extends f {
    public JumpInfo manage_jump_info;

    public static final ChatroomJumpInfo create() {
        return new ChatroomJumpInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof ChatroomJumpInfo) && oy0.f.a(this.manage_jump_info, ((ChatroomJumpInfo) fVar).manage_jump_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            JumpInfo jumpInfo = this.manage_jump_info;
            if (jumpInfo != null) {
                aVar.i(1, jumpInfo.computeSize());
                this.manage_jump_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            JumpInfo jumpInfo2 = this.manage_jump_info;
            if (jumpInfo2 != null) {
                return 0 + gl5.a.i(1, jumpInfo2.computeSize());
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
        ChatroomJumpInfo chatroomJumpInfo = (ChatroomJumpInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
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
            chatroomJumpInfo.manage_jump_info = jumpInfo3;
        }
        return 0;
    }

    public ChatroomJumpInfo setManage_jump_info(JumpInfo jumpInfo) {
        this.manage_jump_info = jumpInfo;
        return this;
    }
}
