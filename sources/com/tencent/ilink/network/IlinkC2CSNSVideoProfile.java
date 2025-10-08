package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkC2CSNSVideoProfile extends f {
    private static final IlinkC2CSNSVideoProfile DEFAULT_INSTANCE = new IlinkC2CSNSVideoProfile();
    private int experimental_group_id;
    private final boolean[] hasSetFields = new boolean[6];
    private int mode;
    private g strategy;
    private boolean used_coldrule;
    private int used_province;

    public static IlinkC2CSNSVideoProfile create() {
        return new IlinkC2CSNSVideoProfile();
    }

    public static IlinkC2CSNSVideoProfile getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CSNSVideoProfile newBuilder() {
        return new IlinkC2CSNSVideoProfile();
    }

    public IlinkC2CSNSVideoProfile build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CSNSVideoProfile)) {
            return false;
        }
        IlinkC2CSNSVideoProfile ilinkC2CSNSVideoProfile = (IlinkC2CSNSVideoProfile) fVar;
        return oy0.f.a(Integer.valueOf(this.mode), Integer.valueOf(ilinkC2CSNSVideoProfile.mode)) && oy0.f.a(Boolean.valueOf(this.used_coldrule), Boolean.valueOf(ilinkC2CSNSVideoProfile.used_coldrule)) && oy0.f.a(Integer.valueOf(this.used_province), Integer.valueOf(ilinkC2CSNSVideoProfile.used_province)) && oy0.f.a(Integer.valueOf(this.experimental_group_id), Integer.valueOf(ilinkC2CSNSVideoProfile.experimental_group_id)) && oy0.f.a(this.strategy, ilinkC2CSNSVideoProfile.strategy);
    }

    public int getExperimentalGroupId() {
        return this.experimental_group_id;
    }

    public int getMode() {
        return this.mode;
    }

    public g getStrategy() {
        return this.hasSetFields[5] ? this.strategy : g.f181695b;
    }

    public boolean getUsedColdrule() {
        return this.used_coldrule;
    }

    public int getUsedProvince() {
        return this.used_province;
    }

    public boolean hasExperimentalGroupId() {
        return hasFieldNumber(4);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasMode() {
        return hasFieldNumber(1);
    }

    public boolean hasStrategy() {
        return hasFieldNumber(5);
    }

    public boolean hasUsedColdrule() {
        return hasFieldNumber(2);
    }

    public boolean hasUsedProvince() {
        return hasFieldNumber(3);
    }

    public IlinkC2CSNSVideoProfile mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CSNSVideoProfile();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.mode);
            }
            if (this.hasSetFields[2]) {
                aVar.a(2, this.used_coldrule);
            }
            if (this.hasSetFields[3]) {
                aVar.e(3, this.used_province);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.experimental_group_id);
            }
            g gVar = this.strategy;
            if (gVar != null && this.hasSetFields[5]) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.mode) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.a(2, this.used_coldrule);
            }
            if (this.hasSetFields[3]) {
                iE += gl5.a.e(3, this.used_province);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.e(4, this.experimental_group_id);
            }
            g gVar2 = this.strategy;
            return (gVar2 == null || !this.hasSetFields[5]) ? iE : iE + gl5.a.b(5, gVar2);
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
            this.mode = aVar3.g(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.used_coldrule = aVar3.c(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.used_province = aVar3.g(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.experimental_group_id = aVar3.g(iIntValue);
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.strategy = aVar3.d(iIntValue);
        this.hasSetFields[5] = true;
        return 0;
    }

    public IlinkC2CSNSVideoProfile setExperimentalGroupId(int i16) {
        this.experimental_group_id = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CSNSVideoProfile setMode(int i16) {
        this.mode = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CSNSVideoProfile setStrategy(g gVar) {
        this.strategy = gVar;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CSNSVideoProfile setUsedColdrule(boolean z16) {
        this.used_coldrule = z16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CSNSVideoProfile setUsedProvince(int i16) {
        this.used_province = i16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CSNSVideoProfile mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CSNSVideoProfile parseFrom(byte[] bArr) {
        return (IlinkC2CSNSVideoProfile) super.parseFrom(bArr);
    }
}
