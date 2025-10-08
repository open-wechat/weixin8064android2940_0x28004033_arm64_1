package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkAppMessage extends f {
    private static final IlinkAppMessage DEFAULT_INSTANCE = new IlinkAppMessage();
    private g body;
    private long create_time;
    private final boolean[] hasSetFields = new boolean[4];
    private long msgid;

    public static IlinkAppMessage create() {
        return new IlinkAppMessage();
    }

    public static IlinkAppMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkAppMessage newBuilder() {
        return new IlinkAppMessage();
    }

    public IlinkAppMessage build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkAppMessage)) {
            return false;
        }
        IlinkAppMessage ilinkAppMessage = (IlinkAppMessage) fVar;
        return oy0.f.a(Long.valueOf(this.msgid), Long.valueOf(ilinkAppMessage.msgid)) && oy0.f.a(Long.valueOf(this.create_time), Long.valueOf(ilinkAppMessage.create_time)) && oy0.f.a(this.body, ilinkAppMessage.body);
    }

    public g getBody() {
        return this.hasSetFields[3] ? this.body : g.f181695b;
    }

    public long getCreateTime() {
        return this.create_time;
    }

    public long getMsgid() {
        return this.msgid;
    }

    public boolean hasBody() {
        return hasFieldNumber(3);
    }

    public boolean hasCreateTime() {
        return hasFieldNumber(2);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasMsgid() {
        return hasFieldNumber(1);
    }

    public IlinkAppMessage mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkAppMessage();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.h(1, this.msgid);
            }
            if (this.hasSetFields[2]) {
                aVar.h(2, this.create_time);
            }
            g gVar = this.body;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = this.hasSetFields[1] ? 0 + gl5.a.h(1, this.msgid) : 0;
            if (this.hasSetFields[2]) {
                iH += gl5.a.h(2, this.create_time);
            }
            g gVar2 = this.body;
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
            this.msgid = aVar3.i(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.create_time = aVar3.i(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.body = aVar3.d(iIntValue);
        this.hasSetFields[3] = true;
        return 0;
    }

    public IlinkAppMessage setBody(g gVar) {
        this.body = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkAppMessage setCreateTime(long j16) {
        this.create_time = j16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkAppMessage setMsgid(long j16) {
        this.msgid = j16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkAppMessage mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkAppMessage parseFrom(byte[] bArr) {
        return (IlinkAppMessage) super.parseFrom(bArr);
    }
}
