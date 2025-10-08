package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class GetUserAtMemberListResponse extends yf5 {
    public LinkedList<String> at_member_username_list = new LinkedList<>();

    public static final GetUserAtMemberListResponse create() {
        return new GetUserAtMemberListResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetUserAtMemberListResponse)) {
            return false;
        }
        GetUserAtMemberListResponse getUserAtMemberListResponse = (GetUserAtMemberListResponse) fVar;
        return oy0.f.a(this.BaseResponse, getUserAtMemberListResponse.BaseResponse) && oy0.f.a(this.at_member_username_list, getUserAtMemberListResponse.at_member_username_list);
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
            aVar.g(2, 1, this.at_member_username_list);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 1, this.at_member_username_list);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.at_member_username_list.clear();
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
        GetUserAtMemberListResponse getUserAtMemberListResponse = (GetUserAtMemberListResponse) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            getUserAtMemberListResponse.at_member_username_list.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            kd kdVar3 = new kd();
            if (bArr2 != null && bArr2.length > 0) {
                kdVar3.parseFrom(bArr2);
            }
            getUserAtMemberListResponse.BaseResponse = kdVar3;
        }
        return 0;
    }

    public GetUserAtMemberListResponse setAt_member_username_list(LinkedList<String> linkedList) {
        this.at_member_username_list = linkedList;
        return this;
    }
}
