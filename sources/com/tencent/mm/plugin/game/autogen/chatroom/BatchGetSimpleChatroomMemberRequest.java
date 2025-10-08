package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.df5;
import wq4.jd;

/* loaded from: classes2.dex */
public class BatchGetSimpleChatroomMemberRequest extends df5 {
    public LinkedList<String> username_list = new LinkedList<>();

    public static final BatchGetSimpleChatroomMemberRequest create() {
        return new BatchGetSimpleChatroomMemberRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof BatchGetSimpleChatroomMemberRequest)) {
            return false;
        }
        BatchGetSimpleChatroomMemberRequest batchGetSimpleChatroomMemberRequest = (BatchGetSimpleChatroomMemberRequest) fVar;
        return oy0.f.a(this.BaseRequest, batchGetSimpleChatroomMemberRequest.BaseRequest) && oy0.f.a(this.username_list, batchGetSimpleChatroomMemberRequest.username_list);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 1, this.username_list);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 1, this.username_list);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.username_list.clear();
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
        BatchGetSimpleChatroomMemberRequest batchGetSimpleChatroomMemberRequest = (BatchGetSimpleChatroomMemberRequest) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            batchGetSimpleChatroomMemberRequest.username_list.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            jd jdVar3 = new jd();
            if (bArr2 != null && bArr2.length > 0) {
                jdVar3.parseFrom(bArr2);
            }
            batchGetSimpleChatroomMemberRequest.BaseRequest = jdVar3;
        }
        return 0;
    }

    public BatchGetSimpleChatroomMemberRequest setUsername_list(LinkedList<String> linkedList) {
        this.username_list = linkedList;
        return this;
    }
}
