package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkCustomHttpHeader extends f {
    private static final IlinkCustomHttpHeader DEFAULT_INSTANCE = new IlinkCustomHttpHeader();
    private final boolean[] hasSetFields = new boolean[3];
    private String key;
    private String value;

    public static IlinkCustomHttpHeader create() {
        return new IlinkCustomHttpHeader();
    }

    public static IlinkCustomHttpHeader getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkCustomHttpHeader newBuilder() {
        return new IlinkCustomHttpHeader();
    }

    public IlinkCustomHttpHeader build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkCustomHttpHeader)) {
            return false;
        }
        IlinkCustomHttpHeader ilinkCustomHttpHeader = (IlinkCustomHttpHeader) fVar;
        return oy0.f.a(this.key, ilinkCustomHttpHeader.key) && oy0.f.a(this.value, ilinkCustomHttpHeader.value);
    }

    public String getKey() {
        return this.hasSetFields[1] ? this.key : "";
    }

    public String getValue() {
        return this.hasSetFields[2] ? this.value : "";
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasKey() {
        return hasFieldNumber(1);
    }

    public boolean hasValue() {
        return hasFieldNumber(2);
    }

    public IlinkCustomHttpHeader mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkCustomHttpHeader();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.key;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            String str2 = this.value;
            if (str2 != null && this.hasSetFields[2]) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.key;
            if (str3 != null && this.hasSetFields[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.value;
            return (str4 == null || !this.hasSetFields[2]) ? iJ : iJ + gl5.a.j(2, str4);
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
            this.key = aVar3.k(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.value = aVar3.k(iIntValue);
        this.hasSetFields[2] = true;
        return 0;
    }

    public IlinkCustomHttpHeader setKey(String str) {
        this.key = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkCustomHttpHeader setValue(String str) {
        this.value = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkCustomHttpHeader mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkCustomHttpHeader parseFrom(byte[] bArr) {
        return (IlinkCustomHttpHeader) super.parseFrom(bArr);
    }
}
