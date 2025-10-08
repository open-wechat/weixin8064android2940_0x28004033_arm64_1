package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkCmdItem extends f {
    private static final IlinkCmdItem DEFAULT_INSTANCE = new IlinkCmdItem();
    private g cmdbuf;
    private int cmdid;
    private final boolean[] hasSetFields = new boolean[3];

    public static IlinkCmdItem create() {
        return new IlinkCmdItem();
    }

    public static IlinkCmdItem getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkCmdItem newBuilder() {
        return new IlinkCmdItem();
    }

    public IlinkCmdItem build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkCmdItem)) {
            return false;
        }
        IlinkCmdItem ilinkCmdItem = (IlinkCmdItem) fVar;
        return oy0.f.a(Integer.valueOf(this.cmdid), Integer.valueOf(ilinkCmdItem.cmdid)) && oy0.f.a(this.cmdbuf, ilinkCmdItem.cmdbuf);
    }

    public g getCmdbuf() {
        return this.hasSetFields[2] ? this.cmdbuf : g.f181695b;
    }

    public int getCmdid() {
        return this.cmdid;
    }

    public boolean hasCmdbuf() {
        return hasFieldNumber(2);
    }

    public boolean hasCmdid() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public IlinkCmdItem mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkCmdItem();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.cmdid);
            }
            g gVar = this.cmdbuf;
            if (gVar != null && this.hasSetFields[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.cmdid) : 0;
            g gVar2 = this.cmdbuf;
            return (gVar2 == null || !this.hasSetFields[2]) ? iE : iE + gl5.a.b(2, gVar2);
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
            this.cmdid = aVar3.g(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.cmdbuf = aVar3.d(iIntValue);
        this.hasSetFields[2] = true;
        return 0;
    }

    public IlinkCmdItem setCmdbuf(g gVar) {
        this.cmdbuf = gVar;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkCmdItem setCmdid(int i16) {
        this.cmdid = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkCmdItem mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkCmdItem parseFrom(byte[] bArr) {
        return (IlinkCmdItem) super.parseFrom(bArr);
    }
}
