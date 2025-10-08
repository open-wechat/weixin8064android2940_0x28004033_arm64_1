package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class KickOutCardInfo extends f {
    public JumpInfo right_button_jump_info;
    public String right_button_wording;

    public static final KickOutCardInfo create() {
        return new KickOutCardInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof KickOutCardInfo)) {
            return false;
        }
        KickOutCardInfo kickOutCardInfo = (KickOutCardInfo) fVar;
        return oy0.f.a(this.right_button_wording, kickOutCardInfo.right_button_wording) && oy0.f.a(this.right_button_jump_info, kickOutCardInfo.right_button_jump_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.right_button_wording;
            if (str != null) {
                aVar.j(1, str);
            }
            JumpInfo jumpInfo = this.right_button_jump_info;
            if (jumpInfo != null) {
                aVar.i(2, jumpInfo.computeSize());
                this.right_button_jump_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.right_button_wording;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            JumpInfo jumpInfo2 = this.right_button_jump_info;
            return jumpInfo2 != null ? iJ + gl5.a.i(2, jumpInfo2.computeSize()) : iJ;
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
        KickOutCardInfo kickOutCardInfo = (KickOutCardInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kickOutCardInfo.right_button_wording = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            JumpInfo jumpInfo3 = new JumpInfo();
            if (bArr != null && bArr.length > 0) {
                jumpInfo3.parseFrom(bArr);
            }
            kickOutCardInfo.right_button_jump_info = jumpInfo3;
        }
        return 0;
    }

    public KickOutCardInfo setRight_button_jump_info(JumpInfo jumpInfo) {
        this.right_button_jump_info = jumpInfo;
        return this;
    }

    public KickOutCardInfo setRight_button_wording(String str) {
        this.right_button_wording = str;
        return this;
    }
}
