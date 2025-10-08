package com.tencent.mm.plugin.report.kvdata;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class log_13905 extends f {
    public int clientVersion_;
    public int device_;
    public int ds_;
    public int import_ds_;
    public long time_stamp_;
    public long uin_;
    public VoiceInputBehavior viOp_;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof log_13905)) {
            return false;
        }
        log_13905 log_13905Var = (log_13905) fVar;
        return oy0.f.a(Integer.valueOf(this.import_ds_), Integer.valueOf(log_13905Var.import_ds_)) && oy0.f.a(Integer.valueOf(this.ds_), Integer.valueOf(log_13905Var.ds_)) && oy0.f.a(Long.valueOf(this.uin_), Long.valueOf(log_13905Var.uin_)) && oy0.f.a(Integer.valueOf(this.device_), Integer.valueOf(log_13905Var.device_)) && oy0.f.a(Integer.valueOf(this.clientVersion_), Integer.valueOf(log_13905Var.clientVersion_)) && oy0.f.a(Long.valueOf(this.time_stamp_), Long.valueOf(log_13905Var.time_stamp_)) && oy0.f.a(this.viOp_, log_13905Var.viOp_);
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
            VoiceInputBehavior voiceInputBehavior = this.viOp_;
            if (voiceInputBehavior != null) {
                aVar.i(7, voiceInputBehavior.computeSize());
                this.viOp_.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.import_ds_) + 0 + gl5.a.e(2, this.ds_) + gl5.a.h(3, this.uin_) + gl5.a.e(4, this.device_) + gl5.a.e(5, this.clientVersion_) + gl5.a.h(6, this.time_stamp_);
            VoiceInputBehavior voiceInputBehavior2 = this.viOp_;
            return voiceInputBehavior2 != null ? iE + gl5.a.i(7, voiceInputBehavior2.computeSize()) : iE;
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
        log_13905 log_13905Var = (log_13905) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                log_13905Var.import_ds_ = aVar3.g(iIntValue);
                return 0;
            case 2:
                log_13905Var.ds_ = aVar3.g(iIntValue);
                return 0;
            case 3:
                log_13905Var.uin_ = aVar3.i(iIntValue);
                return 0;
            case 4:
                log_13905Var.device_ = aVar3.g(iIntValue);
                return 0;
            case 5:
                log_13905Var.clientVersion_ = aVar3.g(iIntValue);
                return 0;
            case 6:
                log_13905Var.time_stamp_ = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    VoiceInputBehavior voiceInputBehavior3 = new VoiceInputBehavior();
                    if (bArr != null && bArr.length > 0) {
                        voiceInputBehavior3.parseFrom(bArr);
                    }
                    log_13905Var.viOp_ = voiceInputBehavior3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
