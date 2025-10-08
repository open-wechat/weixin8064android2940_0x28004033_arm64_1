package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkUserInfo extends f {
    private static final IlinkUserInfo DEFAULT_INSTANCE = new IlinkUserInfo();
    private final boolean[] hasSetFields = new boolean[6];
    private IlinkLoginScene login_scene;
    private IlinkLoginStatus login_status;
    private int login_type;
    private long uin;
    private String username;

    public static IlinkUserInfo create() {
        return new IlinkUserInfo();
    }

    public static IlinkUserInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkUserInfo newBuilder() {
        return new IlinkUserInfo();
    }

    public IlinkUserInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkUserInfo)) {
            return false;
        }
        IlinkUserInfo ilinkUserInfo = (IlinkUserInfo) fVar;
        return oy0.f.a(this.login_status, ilinkUserInfo.login_status) && oy0.f.a(Integer.valueOf(this.login_type), Integer.valueOf(ilinkUserInfo.login_type)) && oy0.f.a(Long.valueOf(this.uin), Long.valueOf(ilinkUserInfo.uin)) && oy0.f.a(this.username, ilinkUserInfo.username) && oy0.f.a(this.login_scene, ilinkUserInfo.login_scene);
    }

    public IlinkLoginScene getLoginScene() {
        return this.hasSetFields[5] ? this.login_scene : IlinkLoginScene.kIlinkLoginSceneNone;
    }

    public IlinkLoginStatus getLoginStatus() {
        return this.hasSetFields[1] ? this.login_status : IlinkLoginStatus.kIlinkLoginUnknown;
    }

    public int getLoginType() {
        return this.login_type;
    }

    public long getUin() {
        return this.uin;
    }

    public String getUsername() {
        return this.hasSetFields[4] ? this.username : "";
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasLoginScene() {
        return hasFieldNumber(5);
    }

    public boolean hasLoginStatus() {
        return hasFieldNumber(1);
    }

    public boolean hasLoginType() {
        return hasFieldNumber(2);
    }

    public boolean hasUin() {
        return hasFieldNumber(3);
    }

    public boolean hasUsername() {
        return hasFieldNumber(4);
    }

    public IlinkUserInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkUserInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.login_status.value);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.login_type);
            }
            if (this.hasSetFields[3]) {
                aVar.h(3, this.uin);
            }
            String str = this.username;
            if (str != null && this.hasSetFields[4]) {
                aVar.j(4, str);
            }
            if (this.hasSetFields[5]) {
                aVar.e(5, this.login_scene.value);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.login_status.value) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.login_type);
            }
            if (this.hasSetFields[3]) {
                iE += gl5.a.h(3, this.uin);
            }
            String str2 = this.username;
            if (str2 != null && this.hasSetFields[4]) {
                iE += gl5.a.j(4, str2);
            }
            return this.hasSetFields[5] ? iE + gl5.a.e(5, this.login_scene.value) : iE;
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
            this.login_status = IlinkLoginStatus.forNumber(aVar3.g(iIntValue));
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.login_type = aVar3.g(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.uin = aVar3.i(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.username = aVar3.k(iIntValue);
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.login_scene = IlinkLoginScene.forNumber(aVar3.g(iIntValue));
        this.hasSetFields[5] = true;
        return 0;
    }

    public IlinkUserInfo setLoginScene(IlinkLoginScene ilinkLoginScene) {
        this.login_scene = ilinkLoginScene;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkUserInfo setLoginStatus(IlinkLoginStatus ilinkLoginStatus) {
        this.login_status = ilinkLoginStatus;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkUserInfo setLoginType(int i16) {
        this.login_type = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkUserInfo setUin(long j16) {
        this.uin = j16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkUserInfo setUsername(String str) {
        this.username = str;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkUserInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkUserInfo parseFrom(byte[] bArr) {
        return (IlinkUserInfo) super.parseFrom(bArr);
    }
}
