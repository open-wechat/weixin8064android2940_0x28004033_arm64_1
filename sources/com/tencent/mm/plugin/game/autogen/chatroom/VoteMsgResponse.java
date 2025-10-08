package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class VoteMsgResponse extends yf5 {
    public JumpInfo education_jump_info;
    public String report_ext_info;
    public VoteInfo vote_info;

    public static final VoteMsgResponse create() {
        return new VoteMsgResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof VoteMsgResponse)) {
            return false;
        }
        VoteMsgResponse voteMsgResponse = (VoteMsgResponse) fVar;
        return oy0.f.a(this.BaseResponse, voteMsgResponse.BaseResponse) && oy0.f.a(this.vote_info, voteMsgResponse.vote_info) && oy0.f.a(this.education_jump_info, voteMsgResponse.education_jump_info) && oy0.f.a(this.report_ext_info, voteMsgResponse.report_ext_info);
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
            VoteInfo voteInfo = this.vote_info;
            if (voteInfo != null) {
                aVar.i(2, voteInfo.computeSize());
                this.vote_info.writeFields(aVar);
            }
            JumpInfo jumpInfo = this.education_jump_info;
            if (jumpInfo != null) {
                aVar.i(3, jumpInfo.computeSize());
                this.education_jump_info.writeFields(aVar);
            }
            String str = this.report_ext_info;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            VoteInfo voteInfo2 = this.vote_info;
            if (voteInfo2 != null) {
                i17 += gl5.a.i(2, voteInfo2.computeSize());
            }
            JumpInfo jumpInfo2 = this.education_jump_info;
            if (jumpInfo2 != null) {
                i17 += gl5.a.i(3, jumpInfo2.computeSize());
            }
            String str2 = this.report_ext_info;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        VoteMsgResponse voteMsgResponse = (VoteMsgResponse) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                voteMsgResponse.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                VoteInfo voteInfo3 = new VoteInfo();
                if (bArr2 != null && bArr2.length > 0) {
                    voteInfo3.parseFrom(bArr2);
                }
                voteMsgResponse.vote_info = voteInfo3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            voteMsgResponse.report_ext_info = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            JumpInfo jumpInfo3 = new JumpInfo();
            if (bArr3 != null && bArr3.length > 0) {
                jumpInfo3.parseFrom(bArr3);
            }
            voteMsgResponse.education_jump_info = jumpInfo3;
        }
        return 0;
    }

    public VoteMsgResponse setEducation_jump_info(JumpInfo jumpInfo) {
        this.education_jump_info = jumpInfo;
        return this;
    }

    public VoteMsgResponse setReport_ext_info(String str) {
        this.report_ext_info = str;
        return this;
    }

    public VoteMsgResponse setVote_info(VoteInfo voteInfo) {
        this.vote_info = voteInfo;
        return this;
    }
}
