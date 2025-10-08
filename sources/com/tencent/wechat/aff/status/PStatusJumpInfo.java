package com.tencent.wechat.aff.status;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class PStatusJumpInfo extends f {
    private static final PStatusJumpInfo DEFAULT_INSTANCE = new PStatusJumpInfo();
    public String jumpType = "";
    public String busiId = "";
    public String busiBuf = "";
    public String keyBusiBuf = "";

    public static PStatusJumpInfo create() {
        return new PStatusJumpInfo();
    }

    public static PStatusJumpInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static PStatusJumpInfo newBuilder() {
        return new PStatusJumpInfo();
    }

    public PStatusJumpInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof PStatusJumpInfo)) {
            return false;
        }
        PStatusJumpInfo pStatusJumpInfo = (PStatusJumpInfo) fVar;
        return oy0.f.a(this.jumpType, pStatusJumpInfo.jumpType) && oy0.f.a(this.busiId, pStatusJumpInfo.busiId) && oy0.f.a(this.busiBuf, pStatusJumpInfo.busiBuf) && oy0.f.a(this.keyBusiBuf, pStatusJumpInfo.keyBusiBuf);
    }

    public String getBusiBuf() {
        return this.busiBuf;
    }

    public String getBusiId() {
        return this.busiId;
    }

    public String getJumpType() {
        return this.jumpType;
    }

    public String getKeyBusiBuf() {
        return this.keyBusiBuf;
    }

    public PStatusJumpInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new PStatusJumpInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.jumpType;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.busiId;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.busiBuf;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.keyBusiBuf;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.jumpType;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.busiId;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.busiBuf;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.keyBusiBuf;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.jumpType = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.busiId = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.busiBuf = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.keyBusiBuf = aVar3.k(iIntValue);
        return 0;
    }

    public PStatusJumpInfo setBusiBuf(String str) {
        this.busiBuf = str;
        return this;
    }

    public PStatusJumpInfo setBusiId(String str) {
        this.busiId = str;
        return this;
    }

    public PStatusJumpInfo setJumpType(String str) {
        this.jumpType = str;
        return this;
    }

    public PStatusJumpInfo setKeyBusiBuf(String str) {
        this.keyBusiBuf = str;
        return this;
    }

    public PStatusJumpInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public PStatusJumpInfo parseFrom(byte[] bArr) {
        return (PStatusJumpInfo) super.parseFrom(bArr);
    }
}
