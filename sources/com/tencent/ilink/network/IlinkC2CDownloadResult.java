package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkC2CDownloadResult extends f {
    private static final IlinkC2CDownloadResult DEFAULT_INSTANCE = new IlinkC2CDownloadResult();
    private long en_queuetime;
    private long end_time;
    private int error_code;
    private long file_size;
    private final boolean[] hasSetFields = new boolean[10];
    private long recved_bytes;
    private long start_time;
    private int svrfallback_count;
    private String task_ident;
    private long trace_id;

    public static IlinkC2CDownloadResult create() {
        return new IlinkC2CDownloadResult();
    }

    public static IlinkC2CDownloadResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CDownloadResult newBuilder() {
        return new IlinkC2CDownloadResult();
    }

    public IlinkC2CDownloadResult build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CDownloadResult)) {
            return false;
        }
        IlinkC2CDownloadResult ilinkC2CDownloadResult = (IlinkC2CDownloadResult) fVar;
        return oy0.f.a(Integer.valueOf(this.error_code), Integer.valueOf(ilinkC2CDownloadResult.error_code)) && oy0.f.a(this.task_ident, ilinkC2CDownloadResult.task_ident) && oy0.f.a(Long.valueOf(this.file_size), Long.valueOf(ilinkC2CDownloadResult.file_size)) && oy0.f.a(Long.valueOf(this.recved_bytes), Long.valueOf(ilinkC2CDownloadResult.recved_bytes)) && oy0.f.a(Long.valueOf(this.en_queuetime), Long.valueOf(ilinkC2CDownloadResult.en_queuetime)) && oy0.f.a(Long.valueOf(this.start_time), Long.valueOf(ilinkC2CDownloadResult.start_time)) && oy0.f.a(Long.valueOf(this.end_time), Long.valueOf(ilinkC2CDownloadResult.end_time)) && oy0.f.a(Integer.valueOf(this.svrfallback_count), Integer.valueOf(ilinkC2CDownloadResult.svrfallback_count)) && oy0.f.a(Long.valueOf(this.trace_id), Long.valueOf(ilinkC2CDownloadResult.trace_id));
    }

    public long getEnQueuetime() {
        return this.en_queuetime;
    }

    public long getEndTime() {
        return this.end_time;
    }

    public int getErrorCode() {
        return this.error_code;
    }

    public long getFileSize() {
        return this.file_size;
    }

    public long getRecvedBytes() {
        return this.recved_bytes;
    }

    public long getStartTime() {
        return this.start_time;
    }

    public int getSvrfallbackCount() {
        return this.svrfallback_count;
    }

    public String getTaskIdent() {
        return this.hasSetFields[2] ? this.task_ident : "";
    }

    public long getTraceId() {
        return this.trace_id;
    }

    public boolean hasEnQueuetime() {
        return hasFieldNumber(5);
    }

    public boolean hasEndTime() {
        return hasFieldNumber(7);
    }

    public boolean hasErrorCode() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasFileSize() {
        return hasFieldNumber(3);
    }

    public boolean hasRecvedBytes() {
        return hasFieldNumber(4);
    }

    public boolean hasStartTime() {
        return hasFieldNumber(6);
    }

    public boolean hasSvrfallbackCount() {
        return hasFieldNumber(8);
    }

    public boolean hasTaskIdent() {
        return hasFieldNumber(2);
    }

    public boolean hasTraceId() {
        return hasFieldNumber(9);
    }

    public IlinkC2CDownloadResult mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CDownloadResult();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.error_code);
            }
            String str = this.task_ident;
            if (str != null && this.hasSetFields[2]) {
                aVar.j(2, str);
            }
            if (this.hasSetFields[3]) {
                aVar.h(3, this.file_size);
            }
            if (this.hasSetFields[4]) {
                aVar.h(4, this.recved_bytes);
            }
            if (this.hasSetFields[5]) {
                aVar.h(5, this.en_queuetime);
            }
            if (this.hasSetFields[6]) {
                aVar.h(6, this.start_time);
            }
            if (this.hasSetFields[7]) {
                aVar.h(7, this.end_time);
            }
            if (this.hasSetFields[8]) {
                aVar.e(8, this.svrfallback_count);
            }
            if (this.hasSetFields[9]) {
                aVar.h(9, this.trace_id);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.error_code) : 0;
            String str2 = this.task_ident;
            if (str2 != null && this.hasSetFields[2]) {
                iE += gl5.a.j(2, str2);
            }
            if (this.hasSetFields[3]) {
                iE += gl5.a.h(3, this.file_size);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.h(4, this.recved_bytes);
            }
            if (this.hasSetFields[5]) {
                iE += gl5.a.h(5, this.en_queuetime);
            }
            if (this.hasSetFields[6]) {
                iE += gl5.a.h(6, this.start_time);
            }
            if (this.hasSetFields[7]) {
                iE += gl5.a.h(7, this.end_time);
            }
            if (this.hasSetFields[8]) {
                iE += gl5.a.e(8, this.svrfallback_count);
            }
            return this.hasSetFields[9] ? iE + gl5.a.h(9, this.trace_id) : iE;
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
                this.error_code = aVar3.g(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.task_ident = aVar3.k(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.file_size = aVar3.i(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.recved_bytes = aVar3.i(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.en_queuetime = aVar3.i(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.start_time = aVar3.i(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.end_time = aVar3.i(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.svrfallback_count = aVar3.g(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.trace_id = aVar3.i(iIntValue);
                this.hasSetFields[9] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkC2CDownloadResult setEnQueuetime(long j16) {
        this.en_queuetime = j16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CDownloadResult setEndTime(long j16) {
        this.end_time = j16;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkC2CDownloadResult setErrorCode(int i16) {
        this.error_code = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CDownloadResult setFileSize(long j16) {
        this.file_size = j16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CDownloadResult setRecvedBytes(long j16) {
        this.recved_bytes = j16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CDownloadResult setStartTime(long j16) {
        this.start_time = j16;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkC2CDownloadResult setSvrfallbackCount(int i16) {
        this.svrfallback_count = i16;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkC2CDownloadResult setTaskIdent(String str) {
        this.task_ident = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CDownloadResult setTraceId(long j16) {
        this.trace_id = j16;
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkC2CDownloadResult mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CDownloadResult parseFrom(byte[] bArr) {
        return (IlinkC2CDownloadResult) super.parseFrom(bArr);
    }
}
