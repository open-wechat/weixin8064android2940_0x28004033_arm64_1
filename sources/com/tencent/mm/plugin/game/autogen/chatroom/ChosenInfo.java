package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class ChosenInfo extends f {
    public boolean can_be_chosen;

    public static final ChosenInfo create() {
        return new ChosenInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof ChosenInfo) && oy0.f.a(Boolean.valueOf(this.can_be_chosen), Boolean.valueOf(((ChosenInfo) fVar).can_be_chosen));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).a(1, this.can_be_chosen);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.can_be_chosen) + 0;
        }
        if (i16 == 2) {
            hl5.a aVar = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        ChosenInfo chosenInfo = (ChosenInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        chosenInfo.can_be_chosen = aVar2.c(iIntValue);
        return 0;
    }

    public ChosenInfo setCan_be_chosen(boolean z16) {
        this.can_be_chosen = z16;
        return this;
    }
}
