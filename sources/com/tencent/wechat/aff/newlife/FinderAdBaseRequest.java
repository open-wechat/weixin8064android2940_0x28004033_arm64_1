package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class FinderAdBaseRequest extends f {
    private static final FinderAdBaseRequest DEFAULT_INSTANCE = new FinderAdBaseRequest();
    public String device_info = "";
    public String user_agent = "";
    public int connect_type = 0;
    public int carrier = 0;
    public int support_flag = 0;

    public static FinderAdBaseRequest create() {
        return new FinderAdBaseRequest();
    }

    public static FinderAdBaseRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderAdBaseRequest newBuilder() {
        return new FinderAdBaseRequest();
    }

    public FinderAdBaseRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderAdBaseRequest)) {
            return false;
        }
        FinderAdBaseRequest finderAdBaseRequest = (FinderAdBaseRequest) fVar;
        return oy0.f.a(this.device_info, finderAdBaseRequest.device_info) && oy0.f.a(this.user_agent, finderAdBaseRequest.user_agent) && oy0.f.a(Integer.valueOf(this.connect_type), Integer.valueOf(finderAdBaseRequest.connect_type)) && oy0.f.a(Integer.valueOf(this.carrier), Integer.valueOf(finderAdBaseRequest.carrier)) && oy0.f.a(Integer.valueOf(this.support_flag), Integer.valueOf(finderAdBaseRequest.support_flag));
    }

    public int getCarrier() {
        return this.carrier;
    }

    public int getConnectType() {
        return this.connect_type;
    }

    public int getConnect_type() {
        return this.connect_type;
    }

    public String getDeviceInfo() {
        return this.device_info;
    }

    public String getDevice_info() {
        return this.device_info;
    }

    public int getSupportFlag() {
        return this.support_flag;
    }

    public int getSupport_flag() {
        return this.support_flag;
    }

    public String getUserAgent() {
        return this.user_agent;
    }

    public String getUser_agent() {
        return this.user_agent;
    }

    public FinderAdBaseRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderAdBaseRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.device_info;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.user_agent;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.connect_type);
            aVar.e(4, this.carrier);
            aVar.e(5, this.support_flag);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.device_info;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.user_agent;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.connect_type) + gl5.a.e(4, this.carrier) + gl5.a.e(5, this.support_flag);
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
            this.device_info = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.user_agent = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.connect_type = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.carrier = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.support_flag = aVar3.g(iIntValue);
        return 0;
    }

    public FinderAdBaseRequest setCarrier(int i16) {
        this.carrier = i16;
        return this;
    }

    public FinderAdBaseRequest setConnectType(int i16) {
        this.connect_type = i16;
        return this;
    }

    public FinderAdBaseRequest setConnect_type(int i16) {
        this.connect_type = i16;
        return this;
    }

    public FinderAdBaseRequest setDeviceInfo(String str) {
        this.device_info = str;
        return this;
    }

    public FinderAdBaseRequest setDevice_info(String str) {
        this.device_info = str;
        return this;
    }

    public FinderAdBaseRequest setSupportFlag(int i16) {
        this.support_flag = i16;
        return this;
    }

    public FinderAdBaseRequest setSupport_flag(int i16) {
        this.support_flag = i16;
        return this;
    }

    public FinderAdBaseRequest setUserAgent(String str) {
        this.user_agent = str;
        return this;
    }

    public FinderAdBaseRequest setUser_agent(String str) {
        this.user_agent = str;
        return this;
    }

    public FinderAdBaseRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderAdBaseRequest parseFrom(byte[] bArr) {
        return (FinderAdBaseRequest) super.parseFrom(bArr);
    }
}
