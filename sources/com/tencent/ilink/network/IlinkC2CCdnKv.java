package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkC2CCdnKv extends f {
    private static final IlinkC2CCdnKv DEFAULT_INSTANCE = new IlinkC2CCdnKv();
    private final boolean[] hasSetFields = new boolean[3];
    private g key_data;
    private g value_data;

    public static IlinkC2CCdnKv create() {
        return new IlinkC2CCdnKv();
    }

    public static IlinkC2CCdnKv getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CCdnKv newBuilder() {
        return new IlinkC2CCdnKv();
    }

    public IlinkC2CCdnKv build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CCdnKv)) {
            return false;
        }
        IlinkC2CCdnKv ilinkC2CCdnKv = (IlinkC2CCdnKv) fVar;
        return oy0.f.a(this.key_data, ilinkC2CCdnKv.key_data) && oy0.f.a(this.value_data, ilinkC2CCdnKv.value_data);
    }

    public g getKeyData() {
        return this.hasSetFields[1] ? this.key_data : g.f181695b;
    }

    public g getValueData() {
        return this.hasSetFields[2] ? this.value_data : g.f181695b;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasKeyData() {
        return hasFieldNumber(1);
    }

    public boolean hasValueData() {
        return hasFieldNumber(2);
    }

    public IlinkC2CCdnKv mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CCdnKv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iB = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.key_data;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            g gVar2 = this.value_data;
            if (gVar2 != null && this.hasSetFields[2]) {
                aVar.b(2, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar3 = this.key_data;
            if (gVar3 != null && this.hasSetFields[1]) {
                iB = 0 + gl5.a.b(1, gVar3);
            }
            g gVar4 = this.value_data;
            return (gVar4 == null || !this.hasSetFields[2]) ? iB : iB + gl5.a.b(2, gVar4);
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
            this.key_data = aVar3.d(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.value_data = aVar3.d(iIntValue);
        this.hasSetFields[2] = true;
        return 0;
    }

    public IlinkC2CCdnKv setKeyData(g gVar) {
        this.key_data = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CCdnKv setValueData(g gVar) {
        this.value_data = gVar;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CCdnKv mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CCdnKv parseFrom(byte[] bArr) {
        return (IlinkC2CCdnKv) super.parseFrom(bArr);
    }
}
