package com.tencent.mm.plugin.report.kvdata;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class log_13913 extends f {
    public int clientVersion_;
    public int device_;
    public int ds_;
    public String error_;
    public int import_ds_;
    public int scene_;
    public long time_stamp_;
    public long uin_;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof log_13913)) {
            return false;
        }
        log_13913 log_13913Var = (log_13913) fVar;
        return oy0.f.a(Integer.valueOf(this.import_ds_), Integer.valueOf(log_13913Var.import_ds_)) && oy0.f.a(Integer.valueOf(this.ds_), Integer.valueOf(log_13913Var.ds_)) && oy0.f.a(Long.valueOf(this.uin_), Long.valueOf(log_13913Var.uin_)) && oy0.f.a(Integer.valueOf(this.device_), Integer.valueOf(log_13913Var.device_)) && oy0.f.a(Integer.valueOf(this.clientVersion_), Integer.valueOf(log_13913Var.clientVersion_)) && oy0.f.a(Long.valueOf(this.time_stamp_), Long.valueOf(log_13913Var.time_stamp_)) && oy0.f.a(Integer.valueOf(this.scene_), Integer.valueOf(log_13913Var.scene_)) && oy0.f.a(this.error_, log_13913Var.error_);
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
            aVar.e(7, this.scene_);
            String str = this.error_;
            if (str != null) {
                aVar.j(8, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.import_ds_) + 0 + gl5.a.e(2, this.ds_) + gl5.a.h(3, this.uin_) + gl5.a.e(4, this.device_) + gl5.a.e(5, this.clientVersion_) + gl5.a.h(6, this.time_stamp_) + gl5.a.e(7, this.scene_);
            String str2 = this.error_;
            return str2 != null ? iE + gl5.a.j(8, str2) : iE;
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
        log_13913 log_13913Var = (log_13913) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                log_13913Var.import_ds_ = aVar3.g(iIntValue);
                return 0;
            case 2:
                log_13913Var.ds_ = aVar3.g(iIntValue);
                return 0;
            case 3:
                log_13913Var.uin_ = aVar3.i(iIntValue);
                return 0;
            case 4:
                log_13913Var.device_ = aVar3.g(iIntValue);
                return 0;
            case 5:
                log_13913Var.clientVersion_ = aVar3.g(iIntValue);
                return 0;
            case 6:
                log_13913Var.time_stamp_ = aVar3.i(iIntValue);
                return 0;
            case 7:
                log_13913Var.scene_ = aVar3.g(iIntValue);
                return 0;
            case 8:
                log_13913Var.error_ = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
