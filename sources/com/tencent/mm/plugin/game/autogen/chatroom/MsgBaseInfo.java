package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class MsgBaseInfo extends f {
    public long chatroom_first_seq;
    public EnterLeadSpeakInfo enter_lead_speak_info;

    public static final MsgBaseInfo create() {
        return new MsgBaseInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof MsgBaseInfo)) {
            return false;
        }
        MsgBaseInfo msgBaseInfo = (MsgBaseInfo) fVar;
        return oy0.f.a(Long.valueOf(this.chatroom_first_seq), Long.valueOf(msgBaseInfo.chatroom_first_seq)) && oy0.f.a(this.enter_lead_speak_info, msgBaseInfo.enter_lead_speak_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.h(1, this.chatroom_first_seq);
            EnterLeadSpeakInfo enterLeadSpeakInfo = this.enter_lead_speak_info;
            if (enterLeadSpeakInfo != null) {
                aVar.i(2, enterLeadSpeakInfo.computeSize());
                this.enter_lead_speak_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.chatroom_first_seq) + 0;
            EnterLeadSpeakInfo enterLeadSpeakInfo2 = this.enter_lead_speak_info;
            return enterLeadSpeakInfo2 != null ? iH + gl5.a.i(2, enterLeadSpeakInfo2.computeSize()) : iH;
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
        MsgBaseInfo msgBaseInfo = (MsgBaseInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            msgBaseInfo.chatroom_first_seq = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            EnterLeadSpeakInfo enterLeadSpeakInfo3 = new EnterLeadSpeakInfo();
            if (bArr != null && bArr.length > 0) {
                enterLeadSpeakInfo3.parseFrom(bArr);
            }
            msgBaseInfo.enter_lead_speak_info = enterLeadSpeakInfo3;
        }
        return 0;
    }

    public MsgBaseInfo setChatroom_first_seq(long j16) {
        this.chatroom_first_seq = j16;
        return this;
    }

    public MsgBaseInfo setEnter_lead_speak_info(EnterLeadSpeakInfo enterLeadSpeakInfo) {
        this.enter_lead_speak_info = enterLeadSpeakInfo;
        return this;
    }
}
