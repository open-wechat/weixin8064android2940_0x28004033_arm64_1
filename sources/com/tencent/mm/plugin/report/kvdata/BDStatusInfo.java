package com.tencent.mm.plugin.report.kvdata;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class BDStatusInfo extends f {
    public long favDBSize_;
    public long mmDBSize_;
    public int mmDBTableCount_;
    public long snsDBSize_;
    public LinkedList<TableInfo> tableList_ = new LinkedList<>();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof BDStatusInfo)) {
            return false;
        }
        BDStatusInfo bDStatusInfo = (BDStatusInfo) fVar;
        return oy0.f.a(Long.valueOf(this.mmDBSize_), Long.valueOf(bDStatusInfo.mmDBSize_)) && oy0.f.a(Long.valueOf(this.snsDBSize_), Long.valueOf(bDStatusInfo.snsDBSize_)) && oy0.f.a(Integer.valueOf(this.mmDBTableCount_), Integer.valueOf(bDStatusInfo.mmDBTableCount_)) && oy0.f.a(this.tableList_, bDStatusInfo.tableList_) && oy0.f.a(Long.valueOf(this.favDBSize_), Long.valueOf(bDStatusInfo.favDBSize_));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.h(1, this.mmDBSize_);
            aVar.h(2, this.snsDBSize_);
            aVar.e(3, this.mmDBTableCount_);
            aVar.g(4, 8, this.tableList_);
            aVar.h(5, this.favDBSize_);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.mmDBSize_) + 0 + gl5.a.h(2, this.snsDBSize_) + gl5.a.e(3, this.mmDBTableCount_) + gl5.a.g(4, 8, this.tableList_) + gl5.a.h(5, this.favDBSize_);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.tableList_.clear();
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
        BDStatusInfo bDStatusInfo = (BDStatusInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bDStatusInfo.mmDBSize_ = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bDStatusInfo.snsDBSize_ = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bDStatusInfo.mmDBTableCount_ = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            bDStatusInfo.favDBSize_ = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            TableInfo tableInfo = new TableInfo();
            if (bArr2 != null && bArr2.length > 0) {
                tableInfo.parseFrom(bArr2);
            }
            bDStatusInfo.tableList_.add(tableInfo);
        }
        return 0;
    }
}
