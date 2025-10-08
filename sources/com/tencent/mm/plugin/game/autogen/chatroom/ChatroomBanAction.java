package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomBanAction extends f {
    public BanAction ban_action;

    public static final ChatroomBanAction create() {
        return new ChatroomBanAction();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof ChatroomBanAction) && oy0.f.a(this.ban_action, ((ChatroomBanAction) fVar).ban_action);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            BanAction banAction = this.ban_action;
            if (banAction != null) {
                aVar.i(1, banAction.computeSize());
                this.ban_action.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            BanAction banAction2 = this.ban_action;
            if (banAction2 != null) {
                return 0 + gl5.a.i(1, banAction2.computeSize());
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
        ChatroomBanAction chatroomBanAction = (ChatroomBanAction) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            BanAction banAction3 = new BanAction();
            if (bArr != null && bArr.length > 0) {
                banAction3.parseFrom(bArr);
            }
            chatroomBanAction.ban_action = banAction3;
        }
        return 0;
    }

    public ChatroomBanAction setBan_action(BanAction banAction) {
        this.ban_action = banAction;
        return this;
    }
}
