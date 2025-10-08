package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class Panel extends f {
    public String desc;
    public String icon;
    public JumpInfo jump_info;
    public int type;

    public static final Panel create() {
        return new Panel();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof Panel)) {
            return false;
        }
        Panel panel = (Panel) fVar;
        return oy0.f.a(Integer.valueOf(this.type), Integer.valueOf(panel.type)) && oy0.f.a(this.icon, panel.icon) && oy0.f.a(this.desc, panel.desc) && oy0.f.a(this.jump_info, panel.jump_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.type);
            String str = this.icon;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.desc;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            JumpInfo jumpInfo = this.jump_info;
            if (jumpInfo != null) {
                aVar.i(4, jumpInfo.computeSize());
                this.jump_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.type) + 0;
            String str3 = this.icon;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.desc;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            JumpInfo jumpInfo2 = this.jump_info;
            return jumpInfo2 != null ? iE + gl5.a.i(4, jumpInfo2.computeSize()) : iE;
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
        Panel panel = (Panel) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            panel.type = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            panel.icon = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            panel.desc = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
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
            panel.jump_info = jumpInfo3;
        }
        return 0;
    }

    public Panel setDesc(String str) {
        this.desc = str;
        return this;
    }

    public Panel setIcon(String str) {
        this.icon = str;
        return this;
    }

    public Panel setJump_info(JumpInfo jumpInfo) {
        this.jump_info = jumpInfo;
        return this;
    }

    public Panel setType(int i16) {
        this.type = i16;
        return this;
    }
}
