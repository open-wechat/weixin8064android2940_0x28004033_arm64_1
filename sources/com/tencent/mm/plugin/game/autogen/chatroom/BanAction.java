package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class BanAction extends f {
    public String desc;
    public int type;

    public static final BanAction create() {
        return new BanAction();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof BanAction)) {
            return false;
        }
        BanAction banAction = (BanAction) fVar;
        return oy0.f.a(Integer.valueOf(this.type), Integer.valueOf(banAction.type)) && oy0.f.a(this.desc, banAction.desc);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.type);
            String str = this.desc;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.type) + 0;
            String str2 = this.desc;
            return str2 != null ? iE + gl5.a.j(2, str2) : iE;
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
        BanAction banAction = (BanAction) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            banAction.type = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        banAction.desc = aVar3.k(iIntValue);
        return 0;
    }

    public BanAction setDesc(String str) {
        this.desc = str;
        return this;
    }

    public BanAction setType(int i16) {
        this.type = i16;
        return this;
    }
}
