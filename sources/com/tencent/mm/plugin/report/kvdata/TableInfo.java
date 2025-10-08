package com.tencent.mm.plugin.report.kvdata;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class TableInfo extends f {
    public long count_;
    public String name_;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof TableInfo)) {
            return false;
        }
        TableInfo tableInfo = (TableInfo) fVar;
        return oy0.f.a(this.name_, tableInfo.name_) && oy0.f.a(Long.valueOf(this.count_), Long.valueOf(tableInfo.count_));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.name_;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.count_);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.name_;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.count_);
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
        TableInfo tableInfo = (TableInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tableInfo.name_ = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        tableInfo.count_ = aVar3.i(iIntValue);
        return 0;
    }
}
