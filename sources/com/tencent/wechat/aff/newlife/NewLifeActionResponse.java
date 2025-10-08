package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes14.dex */
public class NewLifeActionResponse extends f {
    private static final NewLifeActionResponse DEFAULT_INSTANCE = new NewLifeActionResponse();
    public String cmdId = "";
    public int errCode = 0;
    public String errMsg = "";
    public NewLifeActionPlatformProto proto = NewLifeActionPlatformProto.getDefaultInstance();

    public static NewLifeActionResponse create() {
        return new NewLifeActionResponse();
    }

    public static NewLifeActionResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static NewLifeActionResponse newBuilder() {
        return new NewLifeActionResponse();
    }

    public NewLifeActionResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof NewLifeActionResponse)) {
            return false;
        }
        NewLifeActionResponse newLifeActionResponse = (NewLifeActionResponse) fVar;
        return oy0.f.a(this.cmdId, newLifeActionResponse.cmdId) && oy0.f.a(Integer.valueOf(this.errCode), Integer.valueOf(newLifeActionResponse.errCode)) && oy0.f.a(this.errMsg, newLifeActionResponse.errMsg) && oy0.f.a(this.proto, newLifeActionResponse.proto);
    }

    public String getCmdId() {
        return this.cmdId;
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public NewLifeActionPlatformProto getProto() {
        return this.proto;
    }

    public NewLifeActionResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new NewLifeActionResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.cmdId;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.errCode);
            String str2 = this.errMsg;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            NewLifeActionPlatformProto newLifeActionPlatformProto = this.proto;
            if (newLifeActionPlatformProto != null) {
                aVar.i(4, newLifeActionPlatformProto.computeSize());
                this.proto.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.cmdId;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.errCode);
            String str4 = this.errMsg;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            NewLifeActionPlatformProto newLifeActionPlatformProto2 = this.proto;
            return newLifeActionPlatformProto2 != null ? iJ + gl5.a.i(4, newLifeActionPlatformProto2.computeSize()) : iJ;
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
            this.cmdId = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.errCode = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.errMsg = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            NewLifeActionPlatformProto newLifeActionPlatformProto3 = new NewLifeActionPlatformProto();
            if (bArr != null && bArr.length > 0) {
                newLifeActionPlatformProto3.parseFrom(bArr);
            }
            this.proto = newLifeActionPlatformProto3;
        }
        return 0;
    }

    public NewLifeActionResponse setCmdId(String str) {
        this.cmdId = str;
        return this;
    }

    public NewLifeActionResponse setErrCode(int i16) {
        this.errCode = i16;
        return this;
    }

    public NewLifeActionResponse setErrMsg(String str) {
        this.errMsg = str;
        return this;
    }

    public NewLifeActionResponse setProto(NewLifeActionPlatformProto newLifeActionPlatformProto) {
        this.proto = newLifeActionPlatformProto;
        return this;
    }

    public NewLifeActionResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public NewLifeActionResponse parseFrom(byte[] bArr) {
        return (NewLifeActionResponse) super.parseFrom(bArr);
    }
}
