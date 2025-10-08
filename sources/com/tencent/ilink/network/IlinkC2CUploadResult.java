package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkC2CUploadResult extends f {
    private static final IlinkC2CUploadResult DEFAULT_INSTANCE = new IlinkC2CUploadResult();
    private g aeskey;
    private int error_code;
    private long file_size;
    private String file_url;
    private g fileid;
    private final boolean[] hasSetFields = new boolean[8];
    private String task_ident;
    private String thumb_url;

    public static IlinkC2CUploadResult create() {
        return new IlinkC2CUploadResult();
    }

    public static IlinkC2CUploadResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CUploadResult newBuilder() {
        return new IlinkC2CUploadResult();
    }

    public IlinkC2CUploadResult build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CUploadResult)) {
            return false;
        }
        IlinkC2CUploadResult ilinkC2CUploadResult = (IlinkC2CUploadResult) fVar;
        return oy0.f.a(Integer.valueOf(this.error_code), Integer.valueOf(ilinkC2CUploadResult.error_code)) && oy0.f.a(this.task_ident, ilinkC2CUploadResult.task_ident) && oy0.f.a(Long.valueOf(this.file_size), Long.valueOf(ilinkC2CUploadResult.file_size)) && oy0.f.a(this.file_url, ilinkC2CUploadResult.file_url) && oy0.f.a(this.thumb_url, ilinkC2CUploadResult.thumb_url) && oy0.f.a(this.fileid, ilinkC2CUploadResult.fileid) && oy0.f.a(this.aeskey, ilinkC2CUploadResult.aeskey);
    }

    public g getAeskey() {
        return this.hasSetFields[7] ? this.aeskey : g.f181695b;
    }

    public int getErrorCode() {
        return this.error_code;
    }

    public long getFileSize() {
        return this.file_size;
    }

    public String getFileUrl() {
        return this.hasSetFields[4] ? this.file_url : "";
    }

    public g getFileid() {
        return this.hasSetFields[6] ? this.fileid : g.f181695b;
    }

    public String getTaskIdent() {
        return this.hasSetFields[2] ? this.task_ident : "";
    }

    public String getThumbUrl() {
        return this.hasSetFields[5] ? this.thumb_url : "";
    }

    public boolean hasAeskey() {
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

    public boolean hasFileUrl() {
        return hasFieldNumber(4);
    }

    public boolean hasFileid() {
        return hasFieldNumber(6);
    }

    public boolean hasTaskIdent() {
        return hasFieldNumber(2);
    }

    public boolean hasThumbUrl() {
        return hasFieldNumber(5);
    }

    public IlinkC2CUploadResult mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CUploadResult();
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
            String str2 = this.file_url;
            if (str2 != null && this.hasSetFields[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.thumb_url;
            if (str3 != null && this.hasSetFields[5]) {
                aVar.j(5, str3);
            }
            g gVar = this.fileid;
            if (gVar != null && this.hasSetFields[6]) {
                aVar.b(6, gVar);
            }
            g gVar2 = this.aeskey;
            if (gVar2 != null && this.hasSetFields[7]) {
                aVar.b(7, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.error_code) : 0;
            String str4 = this.task_ident;
            if (str4 != null && this.hasSetFields[2]) {
                iE += gl5.a.j(2, str4);
            }
            if (this.hasSetFields[3]) {
                iE += gl5.a.h(3, this.file_size);
            }
            String str5 = this.file_url;
            if (str5 != null && this.hasSetFields[4]) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.thumb_url;
            if (str6 != null && this.hasSetFields[5]) {
                iE += gl5.a.j(5, str6);
            }
            g gVar3 = this.fileid;
            if (gVar3 != null && this.hasSetFields[6]) {
                iE += gl5.a.b(6, gVar3);
            }
            g gVar4 = this.aeskey;
            return (gVar4 == null || !this.hasSetFields[7]) ? iE : iE + gl5.a.b(7, gVar4);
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
                this.file_url = aVar3.k(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.thumb_url = aVar3.k(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.fileid = aVar3.d(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.aeskey = aVar3.d(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkC2CUploadResult setAeskey(g gVar) {
        this.aeskey = gVar;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkC2CUploadResult setErrorCode(int i16) {
        this.error_code = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CUploadResult setFileSize(long j16) {
        this.file_size = j16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CUploadResult setFileUrl(String str) {
        this.file_url = str;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CUploadResult setFileid(g gVar) {
        this.fileid = gVar;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkC2CUploadResult setTaskIdent(String str) {
        this.task_ident = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CUploadResult setThumbUrl(String str) {
        this.thumb_url = str;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CUploadResult mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CUploadResult parseFrom(byte[] bArr) {
        return (IlinkC2CUploadResult) super.parseFrom(bArr);
    }
}
