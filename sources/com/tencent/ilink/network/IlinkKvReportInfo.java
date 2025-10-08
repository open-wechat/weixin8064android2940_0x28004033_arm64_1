package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkKvReportInfo extends f {
    private static final IlinkKvReportInfo DEFAULT_INSTANCE = new IlinkKvReportInfo();
    private final boolean[] hasSetFields = new boolean[8];
    private boolean ignore_freq_check;
    private int logid;
    private boolean report_now;
    private boolean report_to_wechat;
    private int report_uin_type;
    private int type;
    private g value;

    public static IlinkKvReportInfo create() {
        return new IlinkKvReportInfo();
    }

    public static IlinkKvReportInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkKvReportInfo newBuilder() {
        return new IlinkKvReportInfo();
    }

    public IlinkKvReportInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkKvReportInfo)) {
            return false;
        }
        IlinkKvReportInfo ilinkKvReportInfo = (IlinkKvReportInfo) fVar;
        return oy0.f.a(Integer.valueOf(this.logid), Integer.valueOf(ilinkKvReportInfo.logid)) && oy0.f.a(Integer.valueOf(this.type), Integer.valueOf(ilinkKvReportInfo.type)) && oy0.f.a(this.value, ilinkKvReportInfo.value) && oy0.f.a(Boolean.valueOf(this.report_now), Boolean.valueOf(ilinkKvReportInfo.report_now)) && oy0.f.a(Boolean.valueOf(this.ignore_freq_check), Boolean.valueOf(ilinkKvReportInfo.ignore_freq_check)) && oy0.f.a(Integer.valueOf(this.report_uin_type), Integer.valueOf(ilinkKvReportInfo.report_uin_type)) && oy0.f.a(Boolean.valueOf(this.report_to_wechat), Boolean.valueOf(ilinkKvReportInfo.report_to_wechat));
    }

    public boolean getIgnoreFreqCheck() {
        return this.ignore_freq_check;
    }

    public int getLogid() {
        return this.logid;
    }

    public boolean getReportNow() {
        return this.report_now;
    }

    public boolean getReportToWechat() {
        return this.report_to_wechat;
    }

    public int getReportUinType() {
        return this.report_uin_type;
    }

    public int getType() {
        return this.type;
    }

    public g getValue() {
        return this.hasSetFields[3] ? this.value : g.f181695b;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIgnoreFreqCheck() {
        return hasFieldNumber(5);
    }

    public boolean hasLogid() {
        return hasFieldNumber(1);
    }

    public boolean hasReportNow() {
        return hasFieldNumber(4);
    }

    public boolean hasReportToWechat() {
        return hasFieldNumber(7);
    }

    public boolean hasReportUinType() {
        return hasFieldNumber(6);
    }

    public boolean hasType() {
        return hasFieldNumber(2);
    }

    public boolean hasValue() {
        return hasFieldNumber(3);
    }

    public IlinkKvReportInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkKvReportInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.logid);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.type);
            }
            g gVar = this.value;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            if (this.hasSetFields[4]) {
                aVar.a(4, this.report_now);
            }
            if (this.hasSetFields[5]) {
                aVar.a(5, this.ignore_freq_check);
            }
            if (this.hasSetFields[6]) {
                aVar.e(6, this.report_uin_type);
            }
            if (this.hasSetFields[7]) {
                aVar.a(7, this.report_to_wechat);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.logid) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.type);
            }
            g gVar2 = this.value;
            if (gVar2 != null && this.hasSetFields[3]) {
                iE += gl5.a.b(3, gVar2);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.a(4, this.report_now);
            }
            if (this.hasSetFields[5]) {
                iE += gl5.a.a(5, this.ignore_freq_check);
            }
            if (this.hasSetFields[6]) {
                iE += gl5.a.e(6, this.report_uin_type);
            }
            return this.hasSetFields[7] ? iE + gl5.a.a(7, this.report_to_wechat) : iE;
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
        switch (iIntValue) {
            case 1:
                this.logid = aVar3.g(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.type = aVar3.g(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.value = aVar3.d(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.report_now = aVar3.c(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.ignore_freq_check = aVar3.c(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.report_uin_type = aVar3.g(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.report_to_wechat = aVar3.c(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkKvReportInfo setIgnoreFreqCheck(boolean z16) {
        this.ignore_freq_check = z16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkKvReportInfo setLogid(int i16) {
        this.logid = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkKvReportInfo setReportNow(boolean z16) {
        this.report_now = z16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkKvReportInfo setReportToWechat(boolean z16) {
        this.report_to_wechat = z16;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkKvReportInfo setReportUinType(int i16) {
        this.report_uin_type = i16;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkKvReportInfo setType(int i16) {
        this.type = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkKvReportInfo setValue(g gVar) {
        this.value = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkKvReportInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkKvReportInfo parseFrom(byte[] bArr) {
        return (IlinkKvReportInfo) super.parseFrom(bArr);
    }
}
