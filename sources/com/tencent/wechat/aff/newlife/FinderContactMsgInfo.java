package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class FinderContactMsgInfo extends f {
    private static final FinderContactMsgInfo DEFAULT_INSTANCE = new FinderContactMsgInfo();
    public String msg_username = "";
    public String session_id = "";

    public static FinderContactMsgInfo create() {
        return new FinderContactMsgInfo();
    }

    public static FinderContactMsgInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderContactMsgInfo newBuilder() {
        return new FinderContactMsgInfo();
    }

    public FinderContactMsgInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderContactMsgInfo)) {
            return false;
        }
        FinderContactMsgInfo finderContactMsgInfo = (FinderContactMsgInfo) fVar;
        return oy0.f.a(this.msg_username, finderContactMsgInfo.msg_username) && oy0.f.a(this.session_id, finderContactMsgInfo.session_id);
    }

    public String getMsgUsername() {
        return this.msg_username;
    }

    public String getMsg_username() {
        return this.msg_username;
    }

    public String getSessionId() {
        return this.session_id;
    }

    public String getSession_id() {
        return this.session_id;
    }

    public FinderContactMsgInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderContactMsgInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.msg_username;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.session_id;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.msg_username;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.session_id;
            return str4 != null ? iJ + gl5.a.j(2, str4) : iJ;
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
            this.msg_username = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.session_id = aVar3.k(iIntValue);
        return 0;
    }

    public FinderContactMsgInfo setMsgUsername(String str) {
        this.msg_username = str;
        return this;
    }

    public FinderContactMsgInfo setMsg_username(String str) {
        this.msg_username = str;
        return this;
    }

    public FinderContactMsgInfo setSessionId(String str) {
        this.session_id = str;
        return this;
    }

    public FinderContactMsgInfo setSession_id(String str) {
        this.session_id = str;
        return this;
    }

    public FinderContactMsgInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderContactMsgInfo parseFrom(byte[] bArr) {
        return (FinderContactMsgInfo) super.parseFrom(bArr);
    }
}
