package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class SyncChatroomMemberResponse extends yf5 {
    public LinkedList<String> member_username_list = new LinkedList<>();
    public String next_version;

    public static final SyncChatroomMemberResponse create() {
        return new SyncChatroomMemberResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof SyncChatroomMemberResponse)) {
            return false;
        }
        SyncChatroomMemberResponse syncChatroomMemberResponse = (SyncChatroomMemberResponse) fVar;
        return oy0.f.a(this.BaseResponse, syncChatroomMemberResponse.BaseResponse) && oy0.f.a(this.next_version, syncChatroomMemberResponse.next_version) && oy0.f.a(this.member_username_list, syncChatroomMemberResponse.member_username_list);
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
            aVar.g(3, 1, this.member_username_list);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.next_version;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.g(3, 1, this.member_username_list);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.member_username_list.clear();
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
        SyncChatroomMemberResponse syncChatroomMemberResponse = (SyncChatroomMemberResponse) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                syncChatroomMemberResponse.next_version = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            syncChatroomMemberResponse.member_username_list.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i18);
            kd kdVar3 = new kd();
            if (bArr2 != null && bArr2.length > 0) {
                kdVar3.parseFrom(bArr2);
            }
            syncChatroomMemberResponse.BaseResponse = kdVar3;
        }
        return 0;
    }

    public SyncChatroomMemberResponse setMember_username_list(LinkedList<String> linkedList) {
        this.member_username_list = linkedList;
        return this;
    }

    public SyncChatroomMemberResponse setNext_version(String str) {
        this.next_version = str;
        return this;
    }
}
