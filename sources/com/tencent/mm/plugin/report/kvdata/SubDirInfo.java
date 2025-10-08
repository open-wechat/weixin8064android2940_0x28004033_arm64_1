package com.tencent.mm.plugin.report.kvdata;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes11.dex */
public class SubDirInfo extends f {
    public long dirCount_;
    public long fileCount_;
    public long fileLenInvalidCount;
    public int tag_;
    public long totalSize_;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof SubDirInfo)) {
            return false;
        }
        SubDirInfo subDirInfo = (SubDirInfo) fVar;
        return oy0.f.a(Integer.valueOf(this.tag_), Integer.valueOf(subDirInfo.tag_)) && oy0.f.a(Long.valueOf(this.totalSize_), Long.valueOf(subDirInfo.totalSize_)) && oy0.f.a(Long.valueOf(this.dirCount_), Long.valueOf(subDirInfo.dirCount_)) && oy0.f.a(Long.valueOf(this.fileCount_), Long.valueOf(subDirInfo.fileCount_)) && oy0.f.a(Long.valueOf(this.fileLenInvalidCount), Long.valueOf(subDirInfo.fileLenInvalidCount));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.tag_);
            aVar.h(2, this.totalSize_);
            aVar.h(3, this.dirCount_);
            aVar.h(4, this.fileCount_);
            aVar.h(5, this.fileLenInvalidCount);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.tag_) + 0 + gl5.a.h(2, this.totalSize_) + gl5.a.h(3, this.dirCount_) + gl5.a.h(4, this.fileCount_) + gl5.a.h(5, this.fileLenInvalidCount);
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
        SubDirInfo subDirInfo = (SubDirInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            subDirInfo.tag_ = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            subDirInfo.totalSize_ = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            subDirInfo.dirCount_ = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            subDirInfo.fileCount_ = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        subDirInfo.fileLenInvalidCount = aVar3.i(iIntValue);
        return 0;
    }
}
