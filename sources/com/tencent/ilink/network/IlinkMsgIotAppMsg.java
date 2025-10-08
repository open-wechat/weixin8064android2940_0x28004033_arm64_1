package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkMsgIotAppMsg extends f {
    private static final IlinkMsgIotAppMsg DEFAULT_INSTANCE = new IlinkMsgIotAppMsg();
    private g appbody;
    private String appid;
    private final boolean[] hasSetFields = new boolean[4];
    private long uin;

    public static IlinkMsgIotAppMsg create() {
        return new IlinkMsgIotAppMsg();
    }

    public static IlinkMsgIotAppMsg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkMsgIotAppMsg newBuilder() {
        return new IlinkMsgIotAppMsg();
    }

    public IlinkMsgIotAppMsg build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkMsgIotAppMsg)) {
            return false;
        }
        IlinkMsgIotAppMsg ilinkMsgIotAppMsg = (IlinkMsgIotAppMsg) fVar;
        return oy0.f.a(this.appid, ilinkMsgIotAppMsg.appid) && oy0.f.a(Long.valueOf(this.uin), Long.valueOf(ilinkMsgIotAppMsg.uin)) && oy0.f.a(this.appbody, ilinkMsgIotAppMsg.appbody);
    }

    public g getAppbody() {
        return this.hasSetFields[3] ? this.appbody : g.f181695b;
    }

    public String getAppid() {
        return this.hasSetFields[1] ? this.appid : "";
    }

    public long getUin() {
        return this.uin;
    }

    public boolean hasAppbody() {
        return hasFieldNumber(3);
    }

    public boolean hasAppid() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasUin() {
        return hasFieldNumber(2);
    }

    public IlinkMsgIotAppMsg mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkMsgIotAppMsg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.appid;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            if (this.hasSetFields[2]) {
                aVar.h(2, this.uin);
            }
            g gVar = this.appbody;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.appid;
            if (str2 != null && this.hasSetFields[1]) {
                iH = 0 + gl5.a.j(1, str2);
            }
            if (this.hasSetFields[2]) {
                iH += gl5.a.h(2, this.uin);
            }
            g gVar2 = this.appbody;
            return (gVar2 == null || !this.hasSetFields[3]) ? iH : iH + gl5.a.b(3, gVar2);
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
            this.appid = aVar3.k(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.uin = aVar3.i(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.appbody = aVar3.d(iIntValue);
        this.hasSetFields[3] = true;
        return 0;
    }

    public IlinkMsgIotAppMsg setAppbody(g gVar) {
        this.appbody = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkMsgIotAppMsg setAppid(String str) {
        this.appid = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkMsgIotAppMsg setUin(long j16) {
        this.uin = j16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkMsgIotAppMsg mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkMsgIotAppMsg parseFrom(byte[] bArr) {
        return (IlinkMsgIotAppMsg) super.parseFrom(bArr);
    }
}
