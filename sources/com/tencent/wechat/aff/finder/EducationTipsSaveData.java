package com.tencent.wechat.aff.finder;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class EducationTipsSaveData extends f {
    private static final EducationTipsSaveData DEFAULT_INSTANCE = new EducationTipsSaveData();
    public int show_count = 0;
    public long last_show_timestame = 0;

    public static EducationTipsSaveData create() {
        return new EducationTipsSaveData();
    }

    public static EducationTipsSaveData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static EducationTipsSaveData newBuilder() {
        return new EducationTipsSaveData();
    }

    public EducationTipsSaveData build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof EducationTipsSaveData)) {
            return false;
        }
        EducationTipsSaveData educationTipsSaveData = (EducationTipsSaveData) fVar;
        return oy0.f.a(Integer.valueOf(this.show_count), Integer.valueOf(educationTipsSaveData.show_count)) && oy0.f.a(Long.valueOf(this.last_show_timestame), Long.valueOf(educationTipsSaveData.last_show_timestame));
    }

    public long getLastShowTimestame() {
        return this.last_show_timestame;
    }

    public long getLast_show_timestame() {
        return this.last_show_timestame;
    }

    public int getShowCount() {
        return this.show_count;
    }

    public int getShow_count() {
        return this.show_count;
    }

    public EducationTipsSaveData mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new EducationTipsSaveData();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.show_count);
            aVar.h(2, this.last_show_timestame);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.show_count) + 0 + gl5.a.h(2, this.last_show_timestame);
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
            this.show_count = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.last_show_timestame = aVar3.i(iIntValue);
        return 0;
    }

    public EducationTipsSaveData setLastShowTimestame(long j16) {
        this.last_show_timestame = j16;
        return this;
    }

    public EducationTipsSaveData setLast_show_timestame(long j16) {
        this.last_show_timestame = j16;
        return this;
    }

    public EducationTipsSaveData setShowCount(int i16) {
        this.show_count = i16;
        return this;
    }

    public EducationTipsSaveData setShow_count(int i16) {
        this.show_count = i16;
        return this;
    }

    public EducationTipsSaveData mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public EducationTipsSaveData parseFrom(byte[] bArr) {
        return (EducationTipsSaveData) super.parseFrom(bArr);
    }
}
