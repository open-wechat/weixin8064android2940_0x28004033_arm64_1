package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkC2CBatchSnsReqImageData extends f {
    private static final IlinkC2CBatchSnsReqImageData DEFAULT_INSTANCE = new IlinkC2CBatchSnsReqImageData();
    private long decryptKey;
    private g fileKey;
    private final boolean[] hasSetFields = new boolean[8];
    private g imageCachePath;
    private int picIndex;
    private boolean retry;
    private long totalFileSize;
    private g url;

    public static IlinkC2CBatchSnsReqImageData create() {
        return new IlinkC2CBatchSnsReqImageData();
    }

    public static IlinkC2CBatchSnsReqImageData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CBatchSnsReqImageData newBuilder() {
        return new IlinkC2CBatchSnsReqImageData();
    }

    public IlinkC2CBatchSnsReqImageData build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CBatchSnsReqImageData)) {
            return false;
        }
        IlinkC2CBatchSnsReqImageData ilinkC2CBatchSnsReqImageData = (IlinkC2CBatchSnsReqImageData) fVar;
        return oy0.f.a(this.url, ilinkC2CBatchSnsReqImageData.url) && oy0.f.a(Integer.valueOf(this.picIndex), Integer.valueOf(ilinkC2CBatchSnsReqImageData.picIndex)) && oy0.f.a(this.imageCachePath, ilinkC2CBatchSnsReqImageData.imageCachePath) && oy0.f.a(Long.valueOf(this.decryptKey), Long.valueOf(ilinkC2CBatchSnsReqImageData.decryptKey)) && oy0.f.a(Long.valueOf(this.totalFileSize), Long.valueOf(ilinkC2CBatchSnsReqImageData.totalFileSize)) && oy0.f.a(this.fileKey, ilinkC2CBatchSnsReqImageData.fileKey) && oy0.f.a(Boolean.valueOf(this.retry), Boolean.valueOf(ilinkC2CBatchSnsReqImageData.retry));
    }

    public long getDecryptKey() {
        return this.decryptKey;
    }

    public g getFileKey() {
        return this.hasSetFields[6] ? this.fileKey : g.f181695b;
    }

    public g getImageCachePath() {
        return this.hasSetFields[3] ? this.imageCachePath : g.f181695b;
    }

    public int getPicIndex() {
        return this.picIndex;
    }

    public boolean getRetry() {
        return this.retry;
    }

    public long getTotalFileSize() {
        return this.totalFileSize;
    }

    public g getUrl() {
        return this.hasSetFields[1] ? this.url : g.f181695b;
    }

    public boolean hasDecryptKey() {
        return hasFieldNumber(4);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasFileKey() {
        return hasFieldNumber(6);
    }

    public boolean hasImageCachePath() {
        return hasFieldNumber(3);
    }

    public boolean hasPicIndex() {
        return hasFieldNumber(2);
    }

    public boolean hasRetry() {
        return hasFieldNumber(7);
    }

    public boolean hasTotalFileSize() {
        return hasFieldNumber(5);
    }

    public boolean hasUrl() {
        return hasFieldNumber(1);
    }

    public IlinkC2CBatchSnsReqImageData mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CBatchSnsReqImageData();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iB = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.url;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.picIndex);
            }
            g gVar2 = this.imageCachePath;
            if (gVar2 != null && this.hasSetFields[3]) {
                aVar.b(3, gVar2);
            }
            if (this.hasSetFields[4]) {
                aVar.h(4, this.decryptKey);
            }
            if (this.hasSetFields[5]) {
                aVar.h(5, this.totalFileSize);
            }
            g gVar3 = this.fileKey;
            if (gVar3 != null && this.hasSetFields[6]) {
                aVar.b(6, gVar3);
            }
            if (this.hasSetFields[7]) {
                aVar.a(7, this.retry);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar4 = this.url;
            if (gVar4 != null && this.hasSetFields[1]) {
                iB = 0 + gl5.a.b(1, gVar4);
            }
            if (this.hasSetFields[2]) {
                iB += gl5.a.e(2, this.picIndex);
            }
            g gVar5 = this.imageCachePath;
            if (gVar5 != null && this.hasSetFields[3]) {
                iB += gl5.a.b(3, gVar5);
            }
            if (this.hasSetFields[4]) {
                iB += gl5.a.h(4, this.decryptKey);
            }
            if (this.hasSetFields[5]) {
                iB += gl5.a.h(5, this.totalFileSize);
            }
            g gVar6 = this.fileKey;
            if (gVar6 != null && this.hasSetFields[6]) {
                iB += gl5.a.b(6, gVar6);
            }
            return this.hasSetFields[7] ? iB + gl5.a.a(7, this.retry) : iB;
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
                this.url = aVar3.d(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.picIndex = aVar3.g(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.imageCachePath = aVar3.d(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.decryptKey = aVar3.i(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.totalFileSize = aVar3.i(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.fileKey = aVar3.d(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.retry = aVar3.c(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkC2CBatchSnsReqImageData setDecryptKey(long j16) {
        this.decryptKey = j16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CBatchSnsReqImageData setFileKey(g gVar) {
        this.fileKey = gVar;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkC2CBatchSnsReqImageData setImageCachePath(g gVar) {
        this.imageCachePath = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CBatchSnsReqImageData setPicIndex(int i16) {
        this.picIndex = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CBatchSnsReqImageData setRetry(boolean z16) {
        this.retry = z16;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkC2CBatchSnsReqImageData setTotalFileSize(long j16) {
        this.totalFileSize = j16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CBatchSnsReqImageData setUrl(g gVar) {
        this.url = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CBatchSnsReqImageData mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CBatchSnsReqImageData parseFrom(byte[] bArr) {
        return (IlinkC2CBatchSnsReqImageData) super.parseFrom(bArr);
    }
}
