package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkLoginResponse extends f {
    private static final IlinkLoginResponse DEFAULT_INSTANCE = new IlinkLoginResponse();
    private int detail_ret;
    private final boolean[] hasSetFields = new boolean[4];
    private int login_type;
    private g verify_buffer;

    public static IlinkLoginResponse create() {
        return new IlinkLoginResponse();
    }

    public static IlinkLoginResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkLoginResponse newBuilder() {
        return new IlinkLoginResponse();
    }

    public IlinkLoginResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkLoginResponse)) {
            return false;
        }
        IlinkLoginResponse ilinkLoginResponse = (IlinkLoginResponse) fVar;
        return oy0.f.a(Integer.valueOf(this.login_type), Integer.valueOf(ilinkLoginResponse.login_type)) && oy0.f.a(this.verify_buffer, ilinkLoginResponse.verify_buffer) && oy0.f.a(Integer.valueOf(this.detail_ret), Integer.valueOf(ilinkLoginResponse.detail_ret));
    }

    public int getDetailRet() {
        return this.detail_ret;
    }

    public int getLoginType() {
        return this.login_type;
    }

    public g getVerifyBuffer() {
        return this.hasSetFields[2] ? this.verify_buffer : g.f181695b;
    }

    public boolean hasDetailRet() {
        return hasFieldNumber(3);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasLoginType() {
        return hasFieldNumber(1);
    }

    public boolean hasVerifyBuffer() {
        return hasFieldNumber(2);
    }

    public IlinkLoginResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkLoginResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.login_type);
            }
            g gVar = this.verify_buffer;
            if (gVar != null && this.hasSetFields[2]) {
                aVar.b(2, gVar);
            }
            if (this.hasSetFields[3]) {
                aVar.e(3, this.detail_ret);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.login_type) : 0;
            g gVar2 = this.verify_buffer;
            if (gVar2 != null && this.hasSetFields[2]) {
                iE += gl5.a.b(2, gVar2);
            }
            return this.hasSetFields[3] ? iE + gl5.a.e(3, this.detail_ret) : iE;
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
            this.login_type = aVar3.g(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.verify_buffer = aVar3.d(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.detail_ret = aVar3.g(iIntValue);
        this.hasSetFields[3] = true;
        return 0;
    }

    public IlinkLoginResponse setDetailRet(int i16) {
        this.detail_ret = i16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkLoginResponse setLoginType(int i16) {
        this.login_type = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkLoginResponse setVerifyBuffer(g gVar) {
        this.verify_buffer = gVar;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkLoginResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkLoginResponse parseFrom(byte[] bArr) {
        return (IlinkLoginResponse) super.parseFrom(bArr);
    }
}
