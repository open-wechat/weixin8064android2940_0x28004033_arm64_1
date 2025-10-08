package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkC2CCronetTaskResult extends f {
    private static final IlinkC2CCronetTaskResult DEFAULT_INSTANCE = new IlinkC2CCronetTaskResult();
    private final boolean[] hasSetFields = new boolean[7];
    private IlinkC2CWebPageNeedProfile performance_;
    private boolean socket_reused;
    private int status_code;
    private g status_text;
    private boolean use_http2;
    private boolean use_quic;

    public static IlinkC2CCronetTaskResult create() {
        return new IlinkC2CCronetTaskResult();
    }

    public static IlinkC2CCronetTaskResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CCronetTaskResult newBuilder() {
        return new IlinkC2CCronetTaskResult();
    }

    public IlinkC2CCronetTaskResult build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CCronetTaskResult)) {
            return false;
        }
        IlinkC2CCronetTaskResult ilinkC2CCronetTaskResult = (IlinkC2CCronetTaskResult) fVar;
        return oy0.f.a(Boolean.valueOf(this.use_quic), Boolean.valueOf(ilinkC2CCronetTaskResult.use_quic)) && oy0.f.a(Boolean.valueOf(this.use_http2), Boolean.valueOf(ilinkC2CCronetTaskResult.use_http2)) && oy0.f.a(Boolean.valueOf(this.socket_reused), Boolean.valueOf(ilinkC2CCronetTaskResult.socket_reused)) && oy0.f.a(Integer.valueOf(this.status_code), Integer.valueOf(ilinkC2CCronetTaskResult.status_code)) && oy0.f.a(this.status_text, ilinkC2CCronetTaskResult.status_text) && oy0.f.a(this.performance_, ilinkC2CCronetTaskResult.performance_);
    }

    public IlinkC2CWebPageNeedProfile getPerformance_() {
        return this.hasSetFields[6] ? this.performance_ : IlinkC2CWebPageNeedProfile.create();
    }

    public boolean getSocketReused() {
        return this.socket_reused;
    }

    public int getStatusCode() {
        return this.status_code;
    }

    public g getStatusText() {
        return this.hasSetFields[5] ? this.status_text : g.f181695b;
    }

    public boolean getUseHttp2() {
        return this.use_http2;
    }

    public boolean getUseQuic() {
        return this.use_quic;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasPerformance_() {
        return hasFieldNumber(6);
    }

    public boolean hasSocketReused() {
        return hasFieldNumber(3);
    }

    public boolean hasStatusCode() {
        return hasFieldNumber(4);
    }

    public boolean hasStatusText() {
        return hasFieldNumber(5);
    }

    public boolean hasUseHttp2() {
        return hasFieldNumber(2);
    }

    public boolean hasUseQuic() {
        return hasFieldNumber(1);
    }

    public IlinkC2CCronetTaskResult mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CCronetTaskResult();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.a(1, this.use_quic);
            }
            if (this.hasSetFields[2]) {
                aVar.a(2, this.use_http2);
            }
            if (this.hasSetFields[3]) {
                aVar.a(3, this.socket_reused);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.status_code);
            }
            g gVar = this.status_text;
            if (gVar != null && this.hasSetFields[5]) {
                aVar.b(5, gVar);
            }
            IlinkC2CWebPageNeedProfile ilinkC2CWebPageNeedProfile = this.performance_;
            if (ilinkC2CWebPageNeedProfile != null && this.hasSetFields[6]) {
                aVar.i(6, ilinkC2CWebPageNeedProfile.computeSize());
                this.performance_.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = this.hasSetFields[1] ? 0 + gl5.a.a(1, this.use_quic) : 0;
            if (this.hasSetFields[2]) {
                iA += gl5.a.a(2, this.use_http2);
            }
            if (this.hasSetFields[3]) {
                iA += gl5.a.a(3, this.socket_reused);
            }
            if (this.hasSetFields[4]) {
                iA += gl5.a.e(4, this.status_code);
            }
            g gVar2 = this.status_text;
            if (gVar2 != null && this.hasSetFields[5]) {
                iA += gl5.a.b(5, gVar2);
            }
            IlinkC2CWebPageNeedProfile ilinkC2CWebPageNeedProfile2 = this.performance_;
            return (ilinkC2CWebPageNeedProfile2 == null || !this.hasSetFields[6]) ? iA : iA + gl5.a.i(6, ilinkC2CWebPageNeedProfile2.computeSize());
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
                this.use_quic = aVar3.c(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.use_http2 = aVar3.c(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.socket_reused = aVar3.c(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.status_code = aVar3.g(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.status_text = aVar3.d(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    IlinkC2CWebPageNeedProfile ilinkC2CWebPageNeedProfile3 = new IlinkC2CWebPageNeedProfile();
                    if (bArr != null && bArr.length > 0) {
                        ilinkC2CWebPageNeedProfile3.parseFrom(bArr);
                    }
                    this.performance_ = ilinkC2CWebPageNeedProfile3;
                }
                this.hasSetFields[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkC2CCronetTaskResult setPerformance_(IlinkC2CWebPageNeedProfile ilinkC2CWebPageNeedProfile) {
        this.performance_ = ilinkC2CWebPageNeedProfile;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkC2CCronetTaskResult setSocketReused(boolean z16) {
        this.socket_reused = z16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CCronetTaskResult setStatusCode(int i16) {
        this.status_code = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CCronetTaskResult setStatusText(g gVar) {
        this.status_text = gVar;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CCronetTaskResult setUseHttp2(boolean z16) {
        this.use_http2 = z16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CCronetTaskResult setUseQuic(boolean z16) {
        this.use_quic = z16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CCronetTaskResult mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CCronetTaskResult parseFrom(byte[] bArr) {
        return (IlinkC2CCronetTaskResult) super.parseFrom(bArr);
    }
}
