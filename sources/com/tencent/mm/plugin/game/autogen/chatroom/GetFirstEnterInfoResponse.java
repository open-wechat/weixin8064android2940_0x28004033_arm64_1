package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class GetFirstEnterInfoResponse extends yf5 {
    public LinkedList<ContentBlock> content_list = new LinkedList<>();
    public JumpInfo enter_jump_info;

    public static final GetFirstEnterInfoResponse create() {
        return new GetFirstEnterInfoResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetFirstEnterInfoResponse)) {
            return false;
        }
        GetFirstEnterInfoResponse getFirstEnterInfoResponse = (GetFirstEnterInfoResponse) fVar;
        return oy0.f.a(this.BaseResponse, getFirstEnterInfoResponse.BaseResponse) && oy0.f.a(this.content_list, getFirstEnterInfoResponse.content_list) && oy0.f.a(this.enter_jump_info, getFirstEnterInfoResponse.enter_jump_info);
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
            aVar.g(2, 8, this.content_list);
            JumpInfo jumpInfo = this.enter_jump_info;
            if (jumpInfo != null) {
                aVar.i(3, jumpInfo.computeSize());
                this.enter_jump_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, this.content_list);
            JumpInfo jumpInfo2 = this.enter_jump_info;
            return jumpInfo2 != null ? i17 + gl5.a.i(3, jumpInfo2.computeSize()) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.content_list.clear();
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
        GetFirstEnterInfoResponse getFirstEnterInfoResponse = (GetFirstEnterInfoResponse) objArr[1];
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
                getFirstEnterInfoResponse.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                ContentBlock contentBlock = new ContentBlock();
                if (bArr3 != null && bArr3.length > 0) {
                    contentBlock.parseFrom(bArr3);
                }
                getFirstEnterInfoResponse.content_list.add(contentBlock);
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            JumpInfo jumpInfo3 = new JumpInfo();
            if (bArr4 != null && bArr4.length > 0) {
                jumpInfo3.parseFrom(bArr4);
            }
            getFirstEnterInfoResponse.enter_jump_info = jumpInfo3;
        }
        return 0;
    }

    public GetFirstEnterInfoResponse setContent_list(LinkedList<ContentBlock> linkedList) {
        this.content_list = linkedList;
        return this;
    }

    public GetFirstEnterInfoResponse setEnter_jump_info(JumpInfo jumpInfo) {
        this.enter_jump_info = jumpInfo;
        return this;
    }
}
