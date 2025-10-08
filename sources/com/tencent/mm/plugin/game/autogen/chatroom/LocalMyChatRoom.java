package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class LocalMyChatRoom extends f {
    public LinkedList<MyChatroomInfo> my_chatroom_info_list = new LinkedList<>();
    public MyChatroomNotice my_chatroom_notice;

    public static final LocalMyChatRoom create() {
        return new LocalMyChatRoom();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof LocalMyChatRoom)) {
            return false;
        }
        LocalMyChatRoom localMyChatRoom = (LocalMyChatRoom) fVar;
        return oy0.f.a(this.my_chatroom_info_list, localMyChatRoom.my_chatroom_info_list) && oy0.f.a(this.my_chatroom_notice, localMyChatRoom.my_chatroom_notice);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 8, this.my_chatroom_info_list);
            MyChatroomNotice myChatroomNotice = this.my_chatroom_notice;
            if (myChatroomNotice != null) {
                aVar.i(2, myChatroomNotice.computeSize());
                this.my_chatroom_notice.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.my_chatroom_info_list) + 0;
            MyChatroomNotice myChatroomNotice2 = this.my_chatroom_notice;
            return myChatroomNotice2 != null ? iG + gl5.a.i(2, myChatroomNotice2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.my_chatroom_info_list.clear();
            hl5.a aVar2 = new hl5.a(bArr, f.unknownTagHandler);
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
        LocalMyChatRoom localMyChatRoom = (LocalMyChatRoom) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                MyChatroomInfo myChatroomInfo = new MyChatroomInfo();
                if (bArr2 != null && bArr2.length > 0) {
                    myChatroomInfo.parseFrom(bArr2);
                }
                localMyChatRoom.my_chatroom_info_list.add(myChatroomInfo);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            MyChatroomNotice myChatroomNotice3 = new MyChatroomNotice();
            if (bArr3 != null && bArr3.length > 0) {
                myChatroomNotice3.parseFrom(bArr3);
            }
            localMyChatRoom.my_chatroom_notice = myChatroomNotice3;
        }
        return 0;
    }

    public LocalMyChatRoom setMy_chatroom_info_list(LinkedList<MyChatroomInfo> linkedList) {
        this.my_chatroom_info_list = linkedList;
        return this;
    }

    public LocalMyChatRoom setMy_chatroom_notice(MyChatroomNotice myChatroomNotice) {
        this.my_chatroom_notice = myChatroomNotice;
        return this;
    }
}
