package com.tencent.mm.plugin.report.kvdata;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes7.dex */
public class log_13835 extends f {
    public int clientVersion_;
    public String currChatName_;
    public int device_;
    public int ds_;
    public int import_ds_;
    public LinkedList<IMBehavior> oplist_ = new LinkedList<>();
    public long time_stamp_;
    public long uin_;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof log_13835)) {
            return false;
        }
        log_13835 log_13835Var = (log_13835) fVar;
        return oy0.f.a(Integer.valueOf(this.import_ds_), Integer.valueOf(log_13835Var.import_ds_)) && oy0.f.a(Integer.valueOf(this.ds_), Integer.valueOf(log_13835Var.ds_)) && oy0.f.a(Long.valueOf(this.uin_), Long.valueOf(log_13835Var.uin_)) && oy0.f.a(Integer.valueOf(this.device_), Integer.valueOf(log_13835Var.device_)) && oy0.f.a(Integer.valueOf(this.clientVersion_), Integer.valueOf(log_13835Var.clientVersion_)) && oy0.f.a(Long.valueOf(this.time_stamp_), Long.valueOf(log_13835Var.time_stamp_)) && oy0.f.a(this.currChatName_, log_13835Var.currChatName_) && oy0.f.a(this.oplist_, log_13835Var.oplist_);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.import_ds_);
            aVar.e(2, this.ds_);
            aVar.h(3, this.uin_);
            aVar.e(4, this.device_);
            aVar.e(5, this.clientVersion_);
            aVar.h(6, this.time_stamp_);
            String str = this.currChatName_;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.g(8, 8, this.oplist_);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.import_ds_) + 0 + gl5.a.e(2, this.ds_) + gl5.a.h(3, this.uin_) + gl5.a.e(4, this.device_) + gl5.a.e(5, this.clientVersion_) + gl5.a.h(6, this.time_stamp_);
            String str2 = this.currChatName_;
            if (str2 != null) {
                iE += gl5.a.j(7, str2);
            }
            return iE + gl5.a.g(8, 8, this.oplist_);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.oplist_.clear();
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
        log_13835 log_13835Var = (log_13835) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                log_13835Var.import_ds_ = aVar3.g(iIntValue);
                return 0;
            case 2:
                log_13835Var.ds_ = aVar3.g(iIntValue);
                return 0;
            case 3:
                log_13835Var.uin_ = aVar3.i(iIntValue);
                return 0;
            case 4:
                log_13835Var.device_ = aVar3.g(iIntValue);
                return 0;
            case 5:
                log_13835Var.clientVersion_ = aVar3.g(iIntValue);
                return 0;
            case 6:
                log_13835Var.time_stamp_ = aVar3.i(iIntValue);
                return 0;
            case 7:
                log_13835Var.currChatName_ = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    IMBehavior iMBehavior = new IMBehavior();
                    if (bArr2 != null && bArr2.length > 0) {
                        iMBehavior.parseFrom(bArr2);
                    }
                    log_13835Var.oplist_.add(iMBehavior);
                }
                return 0;
            default:
                return -1;
        }
    }
}
