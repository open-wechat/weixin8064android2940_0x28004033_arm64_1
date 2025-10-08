package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class GetChatroomMsgRequest extends df5 {
    public int channel_id;
    public String chatroom_name;
    public long seq_gt;
    public long seq_lt;

    public static final GetChatroomMsgRequest create() {
        return new GetChatroomMsgRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetChatroomMsgRequest)) {
            return false;
        }
        GetChatroomMsgRequest getChatroomMsgRequest = (GetChatroomMsgRequest) fVar;
        return oy0.f.a(this.BaseRequest, getChatroomMsgRequest.BaseRequest) && oy0.f.a(this.chatroom_name, getChatroomMsgRequest.chatroom_name) && oy0.f.a(Long.valueOf(this.seq_gt), Long.valueOf(getChatroomMsgRequest.seq_gt)) && oy0.f.a(Long.valueOf(this.seq_lt), Long.valueOf(getChatroomMsgRequest.seq_lt)) && oy0.f.a(Integer.valueOf(this.channel_id), Integer.valueOf(getChatroomMsgRequest.channel_id));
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
            aVar.h(3, this.seq_gt);
            aVar.h(4, this.seq_lt);
            aVar.e(5, this.channel_id);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.chatroom_name;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.h(3, this.seq_gt) + gl5.a.h(4, this.seq_lt) + gl5.a.e(5, this.channel_id);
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
        GetChatroomMsgRequest getChatroomMsgRequest = (GetChatroomMsgRequest) objArr[1];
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
                getChatroomMsgRequest.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            getChatroomMsgRequest.chatroom_name = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            getChatroomMsgRequest.seq_gt = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            getChatroomMsgRequest.seq_lt = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        getChatroomMsgRequest.channel_id = aVar3.g(iIntValue);
        return 0;
    }

    public GetChatroomMsgRequest setChannel_id(int i16) {
        this.channel_id = i16;
        return this;
    }

    public GetChatroomMsgRequest setChatroom_name(String str) {
        this.chatroom_name = str;
        return this;
    }

    public GetChatroomMsgRequest setSeq_gt(long j16) {
        this.seq_gt = j16;
        return this;
    }

    public GetChatroomMsgRequest setSeq_lt(long j16) {
        this.seq_lt = j16;
        return this;
    }
}
