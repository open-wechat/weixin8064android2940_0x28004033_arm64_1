package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class RoleIcon extends f {
    public String icon_url;
    public JumpInfo jump_info;

    public static final RoleIcon create() {
        return new RoleIcon();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof RoleIcon)) {
            return false;
        }
        RoleIcon roleIcon = (RoleIcon) fVar;
        return oy0.f.a(this.icon_url, roleIcon.icon_url) && oy0.f.a(this.jump_info, roleIcon.jump_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.icon_url;
            if (str != null) {
                aVar.j(1, str);
            }
            JumpInfo jumpInfo = this.jump_info;
            if (jumpInfo != null) {
                aVar.i(2, jumpInfo.computeSize());
                this.jump_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.icon_url;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            JumpInfo jumpInfo2 = this.jump_info;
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
        RoleIcon roleIcon = (RoleIcon) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            roleIcon.icon_url = aVar3.k(iIntValue);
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
            roleIcon.jump_info = jumpInfo3;
        }
        return 0;
    }

    public RoleIcon setIcon_url(String str) {
        this.icon_url = str;
        return this;
    }

    public RoleIcon setJump_info(JumpInfo jumpInfo) {
        this.jump_info = jumpInfo;
        return this;
    }
}
