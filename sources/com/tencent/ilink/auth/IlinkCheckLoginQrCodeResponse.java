package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkCheckLoginQrCodeResponse extends f {
    private static final IlinkCheckLoginQrCodeResponse DEFAULT_INSTANCE = new IlinkCheckLoginQrCodeResponse();
    private String avatar_url;
    private g business_confirm_resp_buffer;
    private final boolean[] hasSetFields = new boolean[6];
    private String nickname;
    private IlinkLoginQrCodeStatus status;
    private long uin;

    public static IlinkCheckLoginQrCodeResponse create() {
        return new IlinkCheckLoginQrCodeResponse();
    }

    public static IlinkCheckLoginQrCodeResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkCheckLoginQrCodeResponse newBuilder() {
        return new IlinkCheckLoginQrCodeResponse();
    }

    public IlinkCheckLoginQrCodeResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkCheckLoginQrCodeResponse)) {
            return false;
        }
        IlinkCheckLoginQrCodeResponse ilinkCheckLoginQrCodeResponse = (IlinkCheckLoginQrCodeResponse) fVar;
        return oy0.f.a(this.status, ilinkCheckLoginQrCodeResponse.status) && oy0.f.a(Long.valueOf(this.uin), Long.valueOf(ilinkCheckLoginQrCodeResponse.uin)) && oy0.f.a(this.nickname, ilinkCheckLoginQrCodeResponse.nickname) && oy0.f.a(this.avatar_url, ilinkCheckLoginQrCodeResponse.avatar_url) && oy0.f.a(this.business_confirm_resp_buffer, ilinkCheckLoginQrCodeResponse.business_confirm_resp_buffer);
    }

    public String getAvatarUrl() {
        return this.hasSetFields[4] ? this.avatar_url : "";
    }

    public g getBusinessConfirmRespBuffer() {
        return this.hasSetFields[5] ? this.business_confirm_resp_buffer : g.f181695b;
    }

    public String getNickname() {
        return this.hasSetFields[3] ? this.nickname : "";
    }

    public IlinkLoginQrCodeStatus getStatus() {
        return this.hasSetFields[1] ? this.status : IlinkLoginQrCodeStatus.kLoginQrCodeStatus_NoScan;
    }

    public long getUin() {
        return this.uin;
    }

    public boolean hasAvatarUrl() {
        return hasFieldNumber(4);
    }

    public boolean hasBusinessConfirmRespBuffer() {
        return hasFieldNumber(5);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasNickname() {
        return hasFieldNumber(3);
    }

    public boolean hasStatus() {
        return hasFieldNumber(1);
    }

    public boolean hasUin() {
        return hasFieldNumber(2);
    }

    public IlinkCheckLoginQrCodeResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkCheckLoginQrCodeResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.status.value);
            }
            if (this.hasSetFields[2]) {
                aVar.h(2, this.uin);
            }
            String str = this.nickname;
            if (str != null && this.hasSetFields[3]) {
                aVar.j(3, str);
            }
            String str2 = this.avatar_url;
            if (str2 != null && this.hasSetFields[4]) {
                aVar.j(4, str2);
            }
            g gVar = this.business_confirm_resp_buffer;
            if (gVar != null && this.hasSetFields[5]) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.status.value) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.h(2, this.uin);
            }
            String str3 = this.nickname;
            if (str3 != null && this.hasSetFields[3]) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.avatar_url;
            if (str4 != null && this.hasSetFields[4]) {
                iE += gl5.a.j(4, str4);
            }
            g gVar2 = this.business_confirm_resp_buffer;
            return (gVar2 == null || !this.hasSetFields[5]) ? iE : iE + gl5.a.b(5, gVar2);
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
            this.status = IlinkLoginQrCodeStatus.forNumber(aVar3.g(iIntValue));
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.uin = aVar3.i(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.nickname = aVar3.k(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.avatar_url = aVar3.k(iIntValue);
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.business_confirm_resp_buffer = aVar3.d(iIntValue);
        this.hasSetFields[5] = true;
        return 0;
    }

    public IlinkCheckLoginQrCodeResponse setAvatarUrl(String str) {
        this.avatar_url = str;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkCheckLoginQrCodeResponse setBusinessConfirmRespBuffer(g gVar) {
        this.business_confirm_resp_buffer = gVar;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkCheckLoginQrCodeResponse setNickname(String str) {
        this.nickname = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkCheckLoginQrCodeResponse setStatus(IlinkLoginQrCodeStatus ilinkLoginQrCodeStatus) {
        this.status = ilinkLoginQrCodeStatus;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkCheckLoginQrCodeResponse setUin(long j16) {
        this.uin = j16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkCheckLoginQrCodeResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkCheckLoginQrCodeResponse parseFrom(byte[] bArr) {
        return (IlinkCheckLoginQrCodeResponse) super.parseFrom(bArr);
    }
}
