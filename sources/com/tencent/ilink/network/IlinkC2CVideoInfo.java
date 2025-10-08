package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkC2CVideoInfo extends f {
    private static final IlinkC2CVideoInfo DEFAULT_INSTANCE = new IlinkC2CVideoInfo();
    private final boolean[] hasSetFields = new boolean[6];
    private int ori_videoformat;
    private g requestflag;
    private g svrflag;
    private int videoformat;
    private g videopath;

    public static IlinkC2CVideoInfo create() {
        return new IlinkC2CVideoInfo();
    }

    public static IlinkC2CVideoInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CVideoInfo newBuilder() {
        return new IlinkC2CVideoInfo();
    }

    public IlinkC2CVideoInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CVideoInfo)) {
            return false;
        }
        IlinkC2CVideoInfo ilinkC2CVideoInfo = (IlinkC2CVideoInfo) fVar;
        return oy0.f.a(this.svrflag, ilinkC2CVideoInfo.svrflag) && oy0.f.a(Integer.valueOf(this.videoformat), Integer.valueOf(ilinkC2CVideoInfo.videoformat)) && oy0.f.a(Integer.valueOf(this.ori_videoformat), Integer.valueOf(ilinkC2CVideoInfo.ori_videoformat)) && oy0.f.a(this.videopath, ilinkC2CVideoInfo.videopath) && oy0.f.a(this.requestflag, ilinkC2CVideoInfo.requestflag);
    }

    public int getOriVideoformat() {
        return this.ori_videoformat;
    }

    public g getRequestflag() {
        return this.hasSetFields[5] ? this.requestflag : g.f181695b;
    }

    public g getSvrflag() {
        return this.hasSetFields[1] ? this.svrflag : g.f181695b;
    }

    public int getVideoformat() {
        return this.videoformat;
    }

    public g getVideopath() {
        return this.hasSetFields[4] ? this.videopath : g.f181695b;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasOriVideoformat() {
        return hasFieldNumber(3);
    }

    public boolean hasRequestflag() {
        return hasFieldNumber(5);
    }

    public boolean hasSvrflag() {
        return hasFieldNumber(1);
    }

    public boolean hasVideoformat() {
        return hasFieldNumber(2);
    }

    public boolean hasVideopath() {
        return hasFieldNumber(4);
    }

    public IlinkC2CVideoInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CVideoInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iB = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.svrflag;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.videoformat);
            }
            if (this.hasSetFields[3]) {
                aVar.e(3, this.ori_videoformat);
            }
            g gVar2 = this.videopath;
            if (gVar2 != null && this.hasSetFields[4]) {
                aVar.b(4, gVar2);
            }
            g gVar3 = this.requestflag;
            if (gVar3 != null && this.hasSetFields[5]) {
                aVar.b(5, gVar3);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar4 = this.svrflag;
            if (gVar4 != null && this.hasSetFields[1]) {
                iB = 0 + gl5.a.b(1, gVar4);
            }
            if (this.hasSetFields[2]) {
                iB += gl5.a.e(2, this.videoformat);
            }
            if (this.hasSetFields[3]) {
                iB += gl5.a.e(3, this.ori_videoformat);
            }
            g gVar5 = this.videopath;
            if (gVar5 != null && this.hasSetFields[4]) {
                iB += gl5.a.b(4, gVar5);
            }
            g gVar6 = this.requestflag;
            return (gVar6 == null || !this.hasSetFields[5]) ? iB : iB + gl5.a.b(5, gVar6);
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
        if (iIntValue == 1) {
            this.svrflag = aVar3.d(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.videoformat = aVar3.g(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.ori_videoformat = aVar3.g(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.videopath = aVar3.d(iIntValue);
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.requestflag = aVar3.d(iIntValue);
        this.hasSetFields[5] = true;
        return 0;
    }

    public IlinkC2CVideoInfo setOriVideoformat(int i16) {
        this.ori_videoformat = i16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CVideoInfo setRequestflag(g gVar) {
        this.requestflag = gVar;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CVideoInfo setSvrflag(g gVar) {
        this.svrflag = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CVideoInfo setVideoformat(int i16) {
        this.videoformat = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CVideoInfo setVideopath(g gVar) {
        this.videopath = gVar;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CVideoInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CVideoInfo parseFrom(byte[] bArr) {
        return (IlinkC2CVideoInfo) super.parseFrom(bArr);
    }
}
