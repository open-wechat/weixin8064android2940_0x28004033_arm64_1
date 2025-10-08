package com.tencent.mm.plugin.report.kvdata;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes11.dex */
public class WeChatSDInfo extends f {
    public int depth_;
    public long dirCount_;
    public long fileCount_;
    public long fileLenInvalidCount_;
    public LinkedList<SubDirInfo> subDirList_ = new LinkedList<>();
    public int subDirResultsSize_;
    public long tempAccDirCount_;
    public int tempAccDirResultsSize_;
    public long tempAccFileCount_;
    public long tempAccFileLenInvalidCount_;
    public long tempAccTotalSize_;
    public long totalSize_;
    public long totalTime_;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof WeChatSDInfo)) {
            return false;
        }
        WeChatSDInfo weChatSDInfo = (WeChatSDInfo) fVar;
        return oy0.f.a(Long.valueOf(this.totalSize_), Long.valueOf(weChatSDInfo.totalSize_)) && oy0.f.a(Long.valueOf(this.dirCount_), Long.valueOf(weChatSDInfo.dirCount_)) && oy0.f.a(Long.valueOf(this.fileCount_), Long.valueOf(weChatSDInfo.fileCount_)) && oy0.f.a(Long.valueOf(this.fileLenInvalidCount_), Long.valueOf(weChatSDInfo.fileLenInvalidCount_)) && oy0.f.a(Integer.valueOf(this.subDirResultsSize_), Integer.valueOf(weChatSDInfo.subDirResultsSize_)) && oy0.f.a(Long.valueOf(this.totalTime_), Long.valueOf(weChatSDInfo.totalTime_)) && oy0.f.a(Integer.valueOf(this.depth_), Integer.valueOf(weChatSDInfo.depth_)) && oy0.f.a(Long.valueOf(this.tempAccTotalSize_), Long.valueOf(weChatSDInfo.tempAccTotalSize_)) && oy0.f.a(Integer.valueOf(this.tempAccDirResultsSize_), Integer.valueOf(weChatSDInfo.tempAccDirResultsSize_)) && oy0.f.a(Long.valueOf(this.tempAccDirCount_), Long.valueOf(weChatSDInfo.tempAccDirCount_)) && oy0.f.a(Long.valueOf(this.tempAccFileCount_), Long.valueOf(weChatSDInfo.tempAccFileCount_)) && oy0.f.a(Long.valueOf(this.tempAccFileLenInvalidCount_), Long.valueOf(weChatSDInfo.tempAccFileLenInvalidCount_)) && oy0.f.a(this.subDirList_, weChatSDInfo.subDirList_);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.h(1, this.totalSize_);
            aVar.h(2, this.dirCount_);
            aVar.h(3, this.fileCount_);
            aVar.h(4, this.fileLenInvalidCount_);
            aVar.e(5, this.subDirResultsSize_);
            aVar.h(6, this.totalTime_);
            aVar.e(7, this.depth_);
            aVar.h(8, this.tempAccTotalSize_);
            aVar.e(9, this.tempAccDirResultsSize_);
            aVar.h(10, this.tempAccDirCount_);
            aVar.h(11, this.tempAccFileCount_);
            aVar.h(12, this.tempAccFileLenInvalidCount_);
            aVar.g(13, 8, this.subDirList_);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.totalSize_) + 0 + gl5.a.h(2, this.dirCount_) + gl5.a.h(3, this.fileCount_) + gl5.a.h(4, this.fileLenInvalidCount_) + gl5.a.e(5, this.subDirResultsSize_) + gl5.a.h(6, this.totalTime_) + gl5.a.e(7, this.depth_) + gl5.a.h(8, this.tempAccTotalSize_) + gl5.a.e(9, this.tempAccDirResultsSize_) + gl5.a.h(10, this.tempAccDirCount_) + gl5.a.h(11, this.tempAccFileCount_) + gl5.a.h(12, this.tempAccFileLenInvalidCount_) + gl5.a.g(13, 8, this.subDirList_);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.subDirList_.clear();
            hl5.a aVar2 = new hl5.a(bArr, f.unknownTagHandler);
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
        WeChatSDInfo weChatSDInfo = (WeChatSDInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                weChatSDInfo.totalSize_ = aVar3.i(iIntValue);
                return 0;
            case 2:
                weChatSDInfo.dirCount_ = aVar3.i(iIntValue);
                return 0;
            case 3:
                weChatSDInfo.fileCount_ = aVar3.i(iIntValue);
                return 0;
            case 4:
                weChatSDInfo.fileLenInvalidCount_ = aVar3.i(iIntValue);
                return 0;
            case 5:
                weChatSDInfo.subDirResultsSize_ = aVar3.g(iIntValue);
                return 0;
            case 6:
                weChatSDInfo.totalTime_ = aVar3.i(iIntValue);
                return 0;
            case 7:
                weChatSDInfo.depth_ = aVar3.g(iIntValue);
                return 0;
            case 8:
                weChatSDInfo.tempAccTotalSize_ = aVar3.i(iIntValue);
                return 0;
            case 9:
                weChatSDInfo.tempAccDirResultsSize_ = aVar3.g(iIntValue);
                return 0;
            case 10:
                weChatSDInfo.tempAccDirCount_ = aVar3.i(iIntValue);
                return 0;
            case 11:
                weChatSDInfo.tempAccFileCount_ = aVar3.i(iIntValue);
                return 0;
            case 12:
                weChatSDInfo.tempAccFileLenInvalidCount_ = aVar3.i(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    SubDirInfo subDirInfo = new SubDirInfo();
                    if (bArr2 != null && bArr2.length > 0) {
                        subDirInfo.parseFrom(bArr2);
                    }
                    weChatSDInfo.subDirList_.add(subDirInfo);
                }
                return 0;
            default:
                return -1;
        }
    }
}
