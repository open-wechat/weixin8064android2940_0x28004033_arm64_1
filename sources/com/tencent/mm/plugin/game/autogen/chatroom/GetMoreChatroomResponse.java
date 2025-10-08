package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class GetMoreChatroomResponse extends yf5 {
    public String chatroom_filter;
    public boolean has_next;
    public LinkedList<ChatroomRecInfo> chatroom_info_list = new LinkedList<>();
    public LinkedList<BanAction> ban_action_list = new LinkedList<>();

    public static final GetMoreChatroomResponse create() {
        return new GetMoreChatroomResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetMoreChatroomResponse)) {
            return false;
        }
        GetMoreChatroomResponse getMoreChatroomResponse = (GetMoreChatroomResponse) fVar;
        return oy0.f.a(this.BaseResponse, getMoreChatroomResponse.BaseResponse) && oy0.f.a(this.chatroom_info_list, getMoreChatroomResponse.chatroom_info_list) && oy0.f.a(Boolean.valueOf(this.has_next), Boolean.valueOf(getMoreChatroomResponse.has_next)) && oy0.f.a(this.chatroom_filter, getMoreChatroomResponse.chatroom_filter) && oy0.f.a(this.ban_action_list, getMoreChatroomResponse.ban_action_list);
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
            aVar.g(2, 8, this.chatroom_info_list);
            aVar.a(3, this.has_next);
            String str = this.chatroom_filter;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.g(5, 8, this.ban_action_list);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, this.chatroom_info_list) + gl5.a.a(3, this.has_next);
            String str2 = this.chatroom_filter;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.g(5, 8, this.ban_action_list);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.chatroom_info_list.clear();
            this.ban_action_list.clear();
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
        GetMoreChatroomResponse getMoreChatroomResponse = (GetMoreChatroomResponse) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                getMoreChatroomResponse.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                ChatroomRecInfo chatroomRecInfo = new ChatroomRecInfo();
                if (bArr3 != null && bArr3.length > 0) {
                    chatroomRecInfo.parseFrom(bArr3);
                }
                getMoreChatroomResponse.chatroom_info_list.add(chatroomRecInfo);
            }
            return 0;
        }
        if (iIntValue == 3) {
            getMoreChatroomResponse.has_next = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            getMoreChatroomResponse.chatroom_filter = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            BanAction banAction = new BanAction();
            if (bArr4 != null && bArr4.length > 0) {
                banAction.parseFrom(bArr4);
            }
            getMoreChatroomResponse.ban_action_list.add(banAction);
        }
        return 0;
    }

    public GetMoreChatroomResponse setBan_action_list(LinkedList<BanAction> linkedList) {
        this.ban_action_list = linkedList;
        return this;
    }

    public GetMoreChatroomResponse setChatroom_filter(String str) {
        this.chatroom_filter = str;
        return this;
    }

    public GetMoreChatroomResponse setChatroom_info_list(LinkedList<ChatroomRecInfo> linkedList) {
        this.chatroom_info_list = linkedList;
        return this;
    }

    public GetMoreChatroomResponse setHas_next(boolean z16) {
        this.has_next = z16;
        return this;
    }
}
