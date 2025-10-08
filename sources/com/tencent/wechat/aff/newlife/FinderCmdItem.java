package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes9.dex */
public class FinderCmdItem extends f {
    private static final FinderCmdItem DEFAULT_INSTANCE = new FinderCmdItem();
    public int cmdId = 0;
    public g cmdBuf = g.f181695b;
    public String finderUsername = "";

    public static FinderCmdItem create() {
        return new FinderCmdItem();
    }

    public static FinderCmdItem getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderCmdItem newBuilder() {
        return new FinderCmdItem();
    }

    public FinderCmdItem build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderCmdItem)) {
            return false;
        }
        FinderCmdItem finderCmdItem = (FinderCmdItem) fVar;
        return oy0.f.a(Integer.valueOf(this.cmdId), Integer.valueOf(finderCmdItem.cmdId)) && oy0.f.a(this.cmdBuf, finderCmdItem.cmdBuf) && oy0.f.a(this.finderUsername, finderCmdItem.finderUsername);
    }

    public g getCmdBuf() {
        return this.cmdBuf;
    }

    public int getCmdId() {
        return this.cmdId;
    }

    public String getFinderUsername() {
        return this.finderUsername;
    }

    public FinderCmdItem mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderCmdItem();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.cmdId);
            g gVar = this.cmdBuf;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            String str = this.finderUsername;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.cmdId) + 0;
            g gVar2 = this.cmdBuf;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            String str2 = this.finderUsername;
            return str2 != null ? iE + gl5.a.j(3, str2) : iE;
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
            this.cmdId = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.cmdBuf = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.finderUsername = aVar3.k(iIntValue);
        return 0;
    }

    public FinderCmdItem setCmdBuf(g gVar) {
        this.cmdBuf = gVar;
        return this;
    }

    public FinderCmdItem setCmdId(int i16) {
        this.cmdId = i16;
        return this;
    }

    public FinderCmdItem setFinderUsername(String str) {
        this.finderUsername = str;
        return this;
    }

    public FinderCmdItem mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderCmdItem parseFrom(byte[] bArr) {
        return (FinderCmdItem) super.parseFrom(bArr);
    }
}
