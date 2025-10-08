package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkC2CTlvMeta extends f {
    private static final IlinkC2CTlvMeta DEFAULT_INSTANCE = new IlinkC2CTlvMeta();
    private int checksum;
    private final boolean[] hasSetFields = new boolean[5];
    private long length;
    private long offset;
    private int type;

    public static IlinkC2CTlvMeta create() {
        return new IlinkC2CTlvMeta();
    }

    public static IlinkC2CTlvMeta getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CTlvMeta newBuilder() {
        return new IlinkC2CTlvMeta();
    }

    public IlinkC2CTlvMeta build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CTlvMeta)) {
            return false;
        }
        IlinkC2CTlvMeta ilinkC2CTlvMeta = (IlinkC2CTlvMeta) fVar;
        return oy0.f.a(Integer.valueOf(this.type), Integer.valueOf(ilinkC2CTlvMeta.type)) && oy0.f.a(Integer.valueOf(this.checksum), Integer.valueOf(ilinkC2CTlvMeta.checksum)) && oy0.f.a(Long.valueOf(this.offset), Long.valueOf(ilinkC2CTlvMeta.offset)) && oy0.f.a(Long.valueOf(this.length), Long.valueOf(ilinkC2CTlvMeta.length));
    }

    public int getChecksum() {
        return this.checksum;
    }

    public long getLength() {
        return this.length;
    }

    public long getOffset() {
        return this.offset;
    }

    public int getType() {
        return this.type;
    }

    public boolean hasChecksum() {
        return hasFieldNumber(2);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasLength() {
        return hasFieldNumber(4);
    }

    public boolean hasOffset() {
        return hasFieldNumber(3);
    }

    public boolean hasType() {
        return hasFieldNumber(1);
    }

    public IlinkC2CTlvMeta mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CTlvMeta();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.type);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.checksum);
            }
            if (this.hasSetFields[3]) {
                aVar.h(3, this.offset);
            }
            if (this.hasSetFields[4]) {
                aVar.h(4, this.length);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.type) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.checksum);
            }
            if (this.hasSetFields[3]) {
                iE += gl5.a.h(3, this.offset);
            }
            return this.hasSetFields[4] ? iE + gl5.a.h(4, this.length) : iE;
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
            this.type = aVar3.g(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.checksum = aVar3.g(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.offset = aVar3.i(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.length = aVar3.i(iIntValue);
        this.hasSetFields[4] = true;
        return 0;
    }

    public IlinkC2CTlvMeta setChecksum(int i16) {
        this.checksum = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CTlvMeta setLength(long j16) {
        this.length = j16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CTlvMeta setOffset(long j16) {
        this.offset = j16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CTlvMeta setType(int i16) {
        this.type = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CTlvMeta mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CTlvMeta parseFrom(byte[] bArr) {
        return (IlinkC2CTlvMeta) super.parseFrom(bArr);
    }
}
