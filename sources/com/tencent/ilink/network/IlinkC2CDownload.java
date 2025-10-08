package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkC2CDownload extends f {
    private static final IlinkC2CDownload DEFAULT_INSTANCE = new IlinkC2CDownload();
    private g aeskey;
    private int app_type;
    private int bizid;
    private int concurrent_count;
    private String debugip;
    private int download_mode;
    private String file_path;
    private long file_size;
    private int file_type;
    private String file_url;
    private g fileid;
    private boolean need_report;
    private long sns_decrypt_key;
    private String task_ident;
    private LinkedList<IlinkCustomHttpHeader> custom_headers = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[16];

    public static IlinkC2CDownload create() {
        return new IlinkC2CDownload();
    }

    public static IlinkC2CDownload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CDownload newBuilder() {
        return new IlinkC2CDownload();
    }

    public IlinkC2CDownload addAllElementCustomHeaders(Collection<IlinkCustomHttpHeader> collection) {
        this.custom_headers.addAll(collection);
        this.hasSetFields[12] = true;
        return this;
    }

    public IlinkC2CDownload addElementCustomHeaders(IlinkCustomHttpHeader ilinkCustomHttpHeader) {
        this.custom_headers.add(ilinkCustomHttpHeader);
        this.hasSetFields[12] = true;
        return this;
    }

    public IlinkC2CDownload build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CDownload)) {
            return false;
        }
        IlinkC2CDownload ilinkC2CDownload = (IlinkC2CDownload) fVar;
        return oy0.f.a(this.task_ident, ilinkC2CDownload.task_ident) && oy0.f.a(Integer.valueOf(this.file_type), Integer.valueOf(ilinkC2CDownload.file_type)) && oy0.f.a(this.file_path, ilinkC2CDownload.file_path) && oy0.f.a(Long.valueOf(this.file_size), Long.valueOf(ilinkC2CDownload.file_size)) && oy0.f.a(this.file_url, ilinkC2CDownload.file_url) && oy0.f.a(this.aeskey, ilinkC2CDownload.aeskey) && oy0.f.a(this.fileid, ilinkC2CDownload.fileid) && oy0.f.a(Integer.valueOf(this.concurrent_count), Integer.valueOf(ilinkC2CDownload.concurrent_count)) && oy0.f.a(Integer.valueOf(this.bizid), Integer.valueOf(ilinkC2CDownload.bizid)) && oy0.f.a(Integer.valueOf(this.app_type), Integer.valueOf(ilinkC2CDownload.app_type)) && oy0.f.a(Integer.valueOf(this.download_mode), Integer.valueOf(ilinkC2CDownload.download_mode)) && oy0.f.a(this.custom_headers, ilinkC2CDownload.custom_headers) && oy0.f.a(this.debugip, ilinkC2CDownload.debugip) && oy0.f.a(Boolean.valueOf(this.need_report), Boolean.valueOf(ilinkC2CDownload.need_report)) && oy0.f.a(Long.valueOf(this.sns_decrypt_key), Long.valueOf(ilinkC2CDownload.sns_decrypt_key));
    }

    public g getAeskey() {
        return this.hasSetFields[6] ? this.aeskey : g.f181695b;
    }

    public int getAppType() {
        return this.app_type;
    }

    public int getBizid() {
        return this.bizid;
    }

    public int getConcurrentCount() {
        return this.concurrent_count;
    }

    public LinkedList<IlinkCustomHttpHeader> getCustomHeaders() {
        return this.custom_headers;
    }

    public String getDebugip() {
        return this.hasSetFields[13] ? this.debugip : "";
    }

    public int getDownloadMode() {
        return this.download_mode;
    }

    public String getFilePath() {
        return this.hasSetFields[3] ? this.file_path : "";
    }

    public long getFileSize() {
        return this.file_size;
    }

    public int getFileType() {
        return this.file_type;
    }

    public String getFileUrl() {
        return this.hasSetFields[5] ? this.file_url : "";
    }

    public g getFileid() {
        return this.hasSetFields[7] ? this.fileid : g.f181695b;
    }

    public boolean getNeedReport() {
        return this.need_report;
    }

    public long getSnsDecryptKey() {
        return this.sns_decrypt_key;
    }

    public String getTaskIdent() {
        return this.hasSetFields[1] ? this.task_ident : "";
    }

    public boolean hasAeskey() {
        return hasFieldNumber(6);
    }

    public boolean hasAppType() {
        return hasFieldNumber(10);
    }

    public boolean hasBizid() {
        return hasFieldNumber(9);
    }

    public boolean hasConcurrentCount() {
        return hasFieldNumber(8);
    }

    public boolean hasCustomHeaders() {
        return hasFieldNumber(12);
    }

    public boolean hasDebugip() {
        return hasFieldNumber(13);
    }

    public boolean hasDownloadMode() {
        return hasFieldNumber(11);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasFilePath() {
        return hasFieldNumber(3);
    }

    public boolean hasFileSize() {
        return hasFieldNumber(4);
    }

    public boolean hasFileType() {
        return hasFieldNumber(2);
    }

    public boolean hasFileUrl() {
        return hasFieldNumber(5);
    }

    public boolean hasFileid() {
        return hasFieldNumber(7);
    }

    public boolean hasNeedReport() {
        return hasFieldNumber(14);
    }

    public boolean hasSnsDecryptKey() {
        return hasFieldNumber(15);
    }

    public boolean hasTaskIdent() {
        return hasFieldNumber(1);
    }

    public IlinkC2CDownload mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CDownload();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.task_ident;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.file_type);
            }
            String str2 = this.file_path;
            if (str2 != null && this.hasSetFields[3]) {
                aVar.j(3, str2);
            }
            if (this.hasSetFields[4]) {
                aVar.h(4, this.file_size);
            }
            String str3 = this.file_url;
            if (str3 != null && this.hasSetFields[5]) {
                aVar.j(5, str3);
            }
            g gVar = this.aeskey;
            if (gVar != null && this.hasSetFields[6]) {
                aVar.b(6, gVar);
            }
            g gVar2 = this.fileid;
            if (gVar2 != null && this.hasSetFields[7]) {
                aVar.b(7, gVar2);
            }
            if (this.hasSetFields[8]) {
                aVar.e(8, this.concurrent_count);
            }
            if (this.hasSetFields[9]) {
                aVar.e(9, this.bizid);
            }
            if (this.hasSetFields[10]) {
                aVar.e(10, this.app_type);
            }
            if (this.hasSetFields[11]) {
                aVar.e(11, this.download_mode);
            }
            aVar.g(12, 8, this.custom_headers);
            String str4 = this.debugip;
            if (str4 != null && this.hasSetFields[13]) {
                aVar.j(13, str4);
            }
            if (this.hasSetFields[14]) {
                aVar.a(14, this.need_report);
            }
            if (this.hasSetFields[15]) {
                aVar.h(15, this.sns_decrypt_key);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.task_ident;
            if (str5 != null && this.hasSetFields[1]) {
                iE = gl5.a.j(1, str5) + 0;
            }
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.file_type);
            }
            String str6 = this.file_path;
            if (str6 != null && this.hasSetFields[3]) {
                iE += gl5.a.j(3, str6);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.h(4, this.file_size);
            }
            String str7 = this.file_url;
            if (str7 != null && this.hasSetFields[5]) {
                iE += gl5.a.j(5, str7);
            }
            g gVar3 = this.aeskey;
            if (gVar3 != null && this.hasSetFields[6]) {
                iE += gl5.a.b(6, gVar3);
            }
            g gVar4 = this.fileid;
            if (gVar4 != null && this.hasSetFields[7]) {
                iE += gl5.a.b(7, gVar4);
            }
            if (this.hasSetFields[8]) {
                iE += gl5.a.e(8, this.concurrent_count);
            }
            if (this.hasSetFields[9]) {
                iE += gl5.a.e(9, this.bizid);
            }
            if (this.hasSetFields[10]) {
                iE += gl5.a.e(10, this.app_type);
            }
            if (this.hasSetFields[11]) {
                iE += gl5.a.e(11, this.download_mode);
            }
            int iG = iE + gl5.a.g(12, 8, this.custom_headers);
            String str8 = this.debugip;
            if (str8 != null && this.hasSetFields[13]) {
                iG += gl5.a.j(13, str8);
            }
            if (this.hasSetFields[14]) {
                iG += gl5.a.a(14, this.need_report);
            }
            return this.hasSetFields[15] ? iG + gl5.a.h(15, this.sns_decrypt_key) : iG;
        }
        if (i16 == 2) {
            this.custom_headers.clear();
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
                this.task_ident = aVar3.k(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.file_type = aVar3.g(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.file_path = aVar3.k(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.file_size = aVar3.i(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.file_url = aVar3.k(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.aeskey = aVar3.d(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.fileid = aVar3.d(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.concurrent_count = aVar3.g(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.bizid = aVar3.g(iIntValue);
                this.hasSetFields[9] = true;
                return 0;
            case 10:
                this.app_type = aVar3.g(iIntValue);
                this.hasSetFields[10] = true;
                return 0;
            case 11:
                this.download_mode = aVar3.g(iIntValue);
                this.hasSetFields[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    IlinkCustomHttpHeader ilinkCustomHttpHeader = new IlinkCustomHttpHeader();
                    if (bArr != null && bArr.length > 0) {
                        ilinkCustomHttpHeader.parseFrom(bArr);
                    }
                    this.custom_headers.add(ilinkCustomHttpHeader);
                }
                this.hasSetFields[12] = true;
                return 0;
            case 13:
                this.debugip = aVar3.k(iIntValue);
                this.hasSetFields[13] = true;
                return 0;
            case 14:
                this.need_report = aVar3.c(iIntValue);
                this.hasSetFields[14] = true;
                return 0;
            case 15:
                this.sns_decrypt_key = aVar3.i(iIntValue);
                this.hasSetFields[15] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkC2CDownload setAeskey(g gVar) {
        this.aeskey = gVar;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkC2CDownload setAppType(int i16) {
        this.app_type = i16;
        this.hasSetFields[10] = true;
        return this;
    }

    public IlinkC2CDownload setBizid(int i16) {
        this.bizid = i16;
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkC2CDownload setConcurrentCount(int i16) {
        this.concurrent_count = i16;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkC2CDownload setCustomHeaders(LinkedList<IlinkCustomHttpHeader> linkedList) {
        this.custom_headers = linkedList;
        this.hasSetFields[12] = true;
        return this;
    }

    public IlinkC2CDownload setDebugip(String str) {
        this.debugip = str;
        this.hasSetFields[13] = true;
        return this;
    }

    public IlinkC2CDownload setDownloadMode(int i16) {
        this.download_mode = i16;
        this.hasSetFields[11] = true;
        return this;
    }

    public IlinkC2CDownload setFilePath(String str) {
        this.file_path = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CDownload setFileSize(long j16) {
        this.file_size = j16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CDownload setFileType(int i16) {
        this.file_type = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CDownload setFileUrl(String str) {
        this.file_url = str;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CDownload setFileid(g gVar) {
        this.fileid = gVar;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkC2CDownload setNeedReport(boolean z16) {
        this.need_report = z16;
        this.hasSetFields[14] = true;
        return this;
    }

    public IlinkC2CDownload setSnsDecryptKey(long j16) {
        this.sns_decrypt_key = j16;
        this.hasSetFields[15] = true;
        return this;
    }

    public IlinkC2CDownload setTaskIdent(String str) {
        this.task_ident = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CDownload mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CDownload parseFrom(byte[] bArr) {
        return (IlinkC2CDownload) super.parseFrom(bArr);
    }
}
