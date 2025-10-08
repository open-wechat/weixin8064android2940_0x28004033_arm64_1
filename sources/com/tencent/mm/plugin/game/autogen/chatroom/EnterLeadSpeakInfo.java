package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class EnterLeadSpeakInfo extends f {
    public int disappear_second;
    public String jump_wording;
    public String lead_speak_wording;

    public static final EnterLeadSpeakInfo create() {
        return new EnterLeadSpeakInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof EnterLeadSpeakInfo)) {
            return false;
        }
        EnterLeadSpeakInfo enterLeadSpeakInfo = (EnterLeadSpeakInfo) fVar;
        return oy0.f.a(this.jump_wording, enterLeadSpeakInfo.jump_wording) && oy0.f.a(this.lead_speak_wording, enterLeadSpeakInfo.lead_speak_wording) && oy0.f.a(Integer.valueOf(this.disappear_second), Integer.valueOf(enterLeadSpeakInfo.disappear_second));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.jump_wording;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.lead_speak_wording;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.disappear_second);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.jump_wording;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.lead_speak_wording;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.disappear_second);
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
        EnterLeadSpeakInfo enterLeadSpeakInfo = (EnterLeadSpeakInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            enterLeadSpeakInfo.jump_wording = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            enterLeadSpeakInfo.lead_speak_wording = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        enterLeadSpeakInfo.disappear_second = aVar3.g(iIntValue);
        return 0;
    }

    public EnterLeadSpeakInfo setDisappear_second(int i16) {
        this.disappear_second = i16;
        return this;
    }

    public EnterLeadSpeakInfo setJump_wording(String str) {
        this.jump_wording = str;
        return this;
    }

    public EnterLeadSpeakInfo setLead_speak_wording(String str) {
        this.lead_speak_wording = str;
        return this;
    }
}
