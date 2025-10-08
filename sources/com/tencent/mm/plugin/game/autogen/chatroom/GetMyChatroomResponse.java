package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class GetMyChatroomResponse extends yf5 {
    public LinkedList<MyChatroomInfo> my_chatroom_info_list = new LinkedList<>();
    public MyChatroomNotice my_chatroom_notice;
    public String next_version;

    public static final GetMyChatroomResponse create() {
        return new GetMyChatroomResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetMyChatroomResponse)) {
            return false;
        }
        GetMyChatroomResponse getMyChatroomResponse = (GetMyChatroomResponse) fVar;
        return oy0.f.a(this.BaseResponse, getMyChatroomResponse.BaseResponse) && oy0.f.a(this.next_version, getMyChatroomResponse.next_version) && oy0.f.a(this.my_chatroom_info_list, getMyChatroomResponse.my_chatroom_info_list) && oy0.f.a(this.my_chatroom_notice, getMyChatroomResponse.my_chatroom_notice);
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
            String str = this.next_version;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, this.my_chatroom_info_list);
            MyChatroomNotice myChatroomNotice = this.my_chatroom_notice;
            if (myChatroomNotice != null) {
                aVar.i(4, myChatroomNotice.computeSize());
                this.my_chatroom_notice.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.next_version;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iG = i17 + gl5.a.g(3, 8, this.my_chatroom_info_list);
            MyChatroomNotice myChatroomNotice2 = this.my_chatroom_notice;
            return myChatroomNotice2 != null ? iG + gl5.a.i(4, myChatroomNotice2.computeSize()) : iG;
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
        GetMyChatroomResponse getMyChatroomResponse = (GetMyChatroomResponse) objArr[1];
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
                getMyChatroomResponse.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            getMyChatroomResponse.next_version = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                MyChatroomInfo myChatroomInfo = new MyChatroomInfo();
                if (bArr3 != null && bArr3.length > 0) {
                    myChatroomInfo.parseFrom(bArr3);
                }
                getMyChatroomResponse.my_chatroom_info_list.add(myChatroomInfo);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            MyChatroomNotice myChatroomNotice3 = new MyChatroomNotice();
            if (bArr4 != null && bArr4.length > 0) {
                myChatroomNotice3.parseFrom(bArr4);
            }
            getMyChatroomResponse.my_chatroom_notice = myChatroomNotice3;
        }
        return 0;
    }

    public GetMyChatroomResponse setMy_chatroom_info_list(LinkedList<MyChatroomInfo> linkedList) {
        this.my_chatroom_info_list = linkedList;
        return this;
    }

    public GetMyChatroomResponse setMy_chatroom_notice(MyChatroomNotice myChatroomNotice) {
        this.my_chatroom_notice = myChatroomNotice;
        return this;
    }

    public GetMyChatroomResponse setNext_version(String str) {
        this.next_version = str;
        return this;
    }
}
