package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class UserBanAction extends f {
    public LinkedList<BanAction> ban_action_list = new LinkedList<>();

    public static final UserBanAction create() {
        return new UserBanAction();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof UserBanAction) && oy0.f.a(this.ban_action_list, ((UserBanAction) fVar).ban_action_list);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.ban_action_list);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.ban_action_list) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.ban_action_list.clear();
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
        UserBanAction userBanAction = (UserBanAction) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            BanAction banAction = new BanAction();
            if (bArr2 != null && bArr2.length > 0) {
                banAction.parseFrom(bArr2);
            }
            userBanAction.ban_action_list.add(banAction);
        }
        return 0;
    }

    public UserBanAction setBan_action_list(LinkedList<BanAction> linkedList) {
        this.ban_action_list = linkedList;
        return this;
    }
}
