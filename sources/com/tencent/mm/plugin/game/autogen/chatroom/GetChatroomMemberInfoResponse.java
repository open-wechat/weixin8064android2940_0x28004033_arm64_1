package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class GetChatroomMemberInfoResponse extends yf5 {
    public LinkedList<ChatroomUserData> user_data_list = new LinkedList<>();

    public static final GetChatroomMemberInfoResponse create() {
        return new GetChatroomMemberInfoResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetChatroomMemberInfoResponse)) {
            return false;
        }
        GetChatroomMemberInfoResponse getChatroomMemberInfoResponse = (GetChatroomMemberInfoResponse) fVar;
        return oy0.f.a(this.BaseResponse, getChatroomMemberInfoResponse.BaseResponse) && oy0.f.a(this.user_data_list, getChatroomMemberInfoResponse.user_data_list);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, this.user_data_list);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, this.user_data_list);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.user_data_list.clear();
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
        GetChatroomMemberInfoResponse getChatroomMemberInfoResponse = (GetChatroomMemberInfoResponse) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                getChatroomMemberInfoResponse.BaseResponse = kdVar3;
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
            ChatroomUserData chatroomUserData = new ChatroomUserData();
            if (bArr3 != null && bArr3.length > 0) {
                chatroomUserData.parseFrom(bArr3);
            }
            getChatroomMemberInfoResponse.user_data_list.add(chatroomUserData);
        }
        return 0;
    }

    public GetChatroomMemberInfoResponse setUser_data_list(LinkedList<ChatroomUserData> linkedList) {
        this.user_data_list = linkedList;
        return this;
    }
}
