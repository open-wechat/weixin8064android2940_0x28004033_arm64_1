package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class ChattingInfo extends f {
    public String avator;
    public int chating_type;
    public String desc;
    public int version;

    public static final ChattingInfo create() {
        return new ChattingInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChattingInfo)) {
            return false;
        }
        ChattingInfo chattingInfo = (ChattingInfo) fVar;
        return oy0.f.a(this.desc, chattingInfo.desc) && oy0.f.a(Integer.valueOf(this.chating_type), Integer.valueOf(chattingInfo.chating_type)) && oy0.f.a(this.avator, chattingInfo.avator) && oy0.f.a(Integer.valueOf(this.version), Integer.valueOf(chattingInfo.version));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.desc;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.chating_type);
            String str2 = this.avator;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.version);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.desc;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.chating_type);
            String str4 = this.avator;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.version);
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
        ChattingInfo chattingInfo = (ChattingInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            chattingInfo.desc = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            chattingInfo.chating_type = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            chattingInfo.avator = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        chattingInfo.version = aVar3.g(iIntValue);
        return 0;
    }

    public ChattingInfo setAvator(String str) {
        this.avator = str;
        return this;
    }

    public ChattingInfo setChating_type(int i16) {
        this.chating_type = i16;
        return this;
    }

    public ChattingInfo setDesc(String str) {
        this.desc = str;
        return this;
    }

    public ChattingInfo setVersion(int i16) {
        this.version = i16;
        return this;
    }
}
