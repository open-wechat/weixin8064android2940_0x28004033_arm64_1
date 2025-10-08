package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class TwoDConfig extends f {
    private static final TwoDConfig DEFAULT_INSTANCE = new TwoDConfig();
    private EncryptInfo encrypt;
    private final boolean[] hasSetFields = new boolean[2];

    public static TwoDConfig create() {
        return new TwoDConfig();
    }

    public static TwoDConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static TwoDConfig newBuilder() {
        return new TwoDConfig();
    }

    public TwoDConfig build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof TwoDConfig) && oy0.f.a(this.encrypt, ((TwoDConfig) fVar).encrypt);
    }

    public EncryptInfo getEncrypt() {
        return this.hasSetFields[1] ? this.encrypt : EncryptInfo.create();
    }

    public boolean hasEncrypt() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public TwoDConfig mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new TwoDConfig();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            EncryptInfo encryptInfo = this.encrypt;
            if (encryptInfo != null && this.hasSetFields[1]) {
                aVar.i(1, encryptInfo.computeSize());
                this.encrypt.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            EncryptInfo encryptInfo2 = this.encrypt;
            if (encryptInfo2 == null || !this.hasSetFields[1]) {
                return 0;
            }
            return 0 + gl5.a.i(1, encryptInfo2.computeSize());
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
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            EncryptInfo encryptInfo3 = new EncryptInfo();
            if (bArr != null && bArr.length > 0) {
                encryptInfo3.parseFrom(bArr);
            }
            this.encrypt = encryptInfo3;
        }
        this.hasSetFields[1] = true;
        return 0;
    }

    public TwoDConfig setEncrypt(EncryptInfo encryptInfo) {
        this.encrypt = encryptInfo;
        this.hasSetFields[1] = true;
        return this;
    }

    public TwoDConfig mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public TwoDConfig parseFrom(byte[] bArr) {
        return (TwoDConfig) super.parseFrom(bArr);
    }
}
