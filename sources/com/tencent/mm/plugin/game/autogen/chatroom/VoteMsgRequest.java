package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class VoteMsgRequest extends df5 {
    public String chatroom_name;
    public boolean is_vote;
    public boolean need_education;
    public long seq;

    public static final VoteMsgRequest create() {
        return new VoteMsgRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof VoteMsgRequest)) {
            return false;
        }
        VoteMsgRequest voteMsgRequest = (VoteMsgRequest) fVar;
        return oy0.f.a(this.BaseRequest, voteMsgRequest.BaseRequest) && oy0.f.a(this.chatroom_name, voteMsgRequest.chatroom_name) && oy0.f.a(Long.valueOf(this.seq), Long.valueOf(voteMsgRequest.seq)) && oy0.f.a(Boolean.valueOf(this.is_vote), Boolean.valueOf(voteMsgRequest.is_vote)) && oy0.f.a(Boolean.valueOf(this.need_education), Boolean.valueOf(voteMsgRequest.need_education));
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
            String str = this.chatroom_name;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.seq);
            aVar.a(4, this.is_vote);
            aVar.a(5, this.need_education);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.chatroom_name;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.h(3, this.seq) + gl5.a.a(4, this.is_vote) + gl5.a.a(5, this.need_education);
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
        VoteMsgRequest voteMsgRequest = (VoteMsgRequest) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                voteMsgRequest.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            voteMsgRequest.chatroom_name = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            voteMsgRequest.seq = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            voteMsgRequest.is_vote = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        voteMsgRequest.need_education = aVar3.c(iIntValue);
        return 0;
    }

    public VoteMsgRequest setChatroom_name(String str) {
        this.chatroom_name = str;
        return this;
    }

    public VoteMsgRequest setIs_vote(boolean z16) {
        this.is_vote = z16;
        return this;
    }

    public VoteMsgRequest setNeed_education(boolean z16) {
        this.need_education = z16;
        return this;
    }

    public VoteMsgRequest setSeq(long j16) {
        this.seq = j16;
        return this;
    }
}
