package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkBypassMsgItem extends f {
    private static final IlinkBypassMsgItem DEFAULT_INSTANCE = new IlinkBypassMsgItem();
    private g content;
    private long createtime;
    private String from_username;
    private final boolean[] hasSetFields = new boolean[9];
    private String msg_session_id;
    private int msg_type;
    private long msgid;
    private long seq;
    private String to_username;

    public static IlinkBypassMsgItem create() {
        return new IlinkBypassMsgItem();
    }

    public static IlinkBypassMsgItem getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkBypassMsgItem newBuilder() {
        return new IlinkBypassMsgItem();
    }

    public IlinkBypassMsgItem build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkBypassMsgItem)) {
            return false;
        }
        IlinkBypassMsgItem ilinkBypassMsgItem = (IlinkBypassMsgItem) fVar;
        return oy0.f.a(Long.valueOf(this.msgid), Long.valueOf(ilinkBypassMsgItem.msgid)) && oy0.f.a(this.from_username, ilinkBypassMsgItem.from_username) && oy0.f.a(this.to_username, ilinkBypassMsgItem.to_username) && oy0.f.a(Integer.valueOf(this.msg_type), Integer.valueOf(ilinkBypassMsgItem.msg_type)) && oy0.f.a(this.content, ilinkBypassMsgItem.content) && oy0.f.a(Long.valueOf(this.createtime), Long.valueOf(ilinkBypassMsgItem.createtime)) && oy0.f.a(Long.valueOf(this.seq), Long.valueOf(ilinkBypassMsgItem.seq)) && oy0.f.a(this.msg_session_id, ilinkBypassMsgItem.msg_session_id);
    }

    public g getContent() {
        return this.hasSetFields[5] ? this.content : g.f181695b;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public String getFromUsername() {
        return this.hasSetFields[2] ? this.from_username : "";
    }

    public String getMsgSessionId() {
        return this.hasSetFields[8] ? this.msg_session_id : "";
    }

    public int getMsgType() {
        return this.msg_type;
    }

    public long getMsgid() {
        return this.msgid;
    }

    public long getSeq() {
        return this.seq;
    }

    public String getToUsername() {
        return this.hasSetFields[3] ? this.to_username : "";
    }

    public boolean hasContent() {
        return hasFieldNumber(5);
    }

    public boolean hasCreatetime() {
        return hasFieldNumber(6);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasFromUsername() {
        return hasFieldNumber(2);
    }

    public boolean hasMsgSessionId() {
        return hasFieldNumber(8);
    }

    public boolean hasMsgType() {
        return hasFieldNumber(4);
    }

    public boolean hasMsgid() {
        return hasFieldNumber(1);
    }

    public boolean hasSeq() {
        return hasFieldNumber(7);
    }

    public boolean hasToUsername() {
        return hasFieldNumber(3);
    }

    public IlinkBypassMsgItem mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkBypassMsgItem();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.h(1, this.msgid);
            }
            String str = this.from_username;
            if (str != null && this.hasSetFields[2]) {
                aVar.j(2, str);
            }
            String str2 = this.to_username;
            if (str2 != null && this.hasSetFields[3]) {
                aVar.j(3, str2);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.msg_type);
            }
            g gVar = this.content;
            if (gVar != null && this.hasSetFields[5]) {
                aVar.b(5, gVar);
            }
            if (this.hasSetFields[6]) {
                aVar.h(6, this.createtime);
            }
            if (this.hasSetFields[7]) {
                aVar.h(7, this.seq);
            }
            String str3 = this.msg_session_id;
            if (str3 != null && this.hasSetFields[8]) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = this.hasSetFields[1] ? 0 + gl5.a.h(1, this.msgid) : 0;
            String str4 = this.from_username;
            if (str4 != null && this.hasSetFields[2]) {
                iH += gl5.a.j(2, str4);
            }
            String str5 = this.to_username;
            if (str5 != null && this.hasSetFields[3]) {
                iH += gl5.a.j(3, str5);
            }
            if (this.hasSetFields[4]) {
                iH += gl5.a.e(4, this.msg_type);
            }
            g gVar2 = this.content;
            if (gVar2 != null && this.hasSetFields[5]) {
                iH += gl5.a.b(5, gVar2);
            }
            if (this.hasSetFields[6]) {
                iH += gl5.a.h(6, this.createtime);
            }
            if (this.hasSetFields[7]) {
                iH += gl5.a.h(7, this.seq);
            }
            String str6 = this.msg_session_id;
            return (str6 == null || !this.hasSetFields[8]) ? iH : iH + gl5.a.j(8, str6);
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
                this.msgid = aVar3.i(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.from_username = aVar3.k(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.to_username = aVar3.k(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.msg_type = aVar3.g(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.content = aVar3.d(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.createtime = aVar3.i(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.seq = aVar3.i(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.msg_session_id = aVar3.k(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkBypassMsgItem setContent(g gVar) {
        this.content = gVar;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkBypassMsgItem setCreatetime(long j16) {
        this.createtime = j16;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkBypassMsgItem setFromUsername(String str) {
        this.from_username = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkBypassMsgItem setMsgSessionId(String str) {
        this.msg_session_id = str;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkBypassMsgItem setMsgType(int i16) {
        this.msg_type = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkBypassMsgItem setMsgid(long j16) {
        this.msgid = j16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkBypassMsgItem setSeq(long j16) {
        this.seq = j16;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkBypassMsgItem setToUsername(String str) {
        this.to_username = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkBypassMsgItem mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkBypassMsgItem parseFrom(byte[] bArr) {
        return (IlinkBypassMsgItem) super.parseFrom(bArr);
    }
}
