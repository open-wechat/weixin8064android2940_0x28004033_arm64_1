package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkStartConfig extends f {
    private static final IlinkStartConfig DEFAULT_INSTANCE = new IlinkStartConfig();
    private int app_version;
    private String debug_ip;
    private int debug_net;
    private String file_dir;
    private final boolean[] hasSetFields = new boolean[8];
    private IlinkRunningMode running_mode;
    private int select_domain;
    private g wechat_devicetype;

    public static IlinkStartConfig create() {
        return new IlinkStartConfig();
    }

    public static IlinkStartConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkStartConfig newBuilder() {
        return new IlinkStartConfig();
    }

    public IlinkStartConfig build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkStartConfig)) {
            return false;
        }
        IlinkStartConfig ilinkStartConfig = (IlinkStartConfig) fVar;
        return oy0.f.a(this.file_dir, ilinkStartConfig.file_dir) && oy0.f.a(Integer.valueOf(this.debug_net), Integer.valueOf(ilinkStartConfig.debug_net)) && oy0.f.a(this.debug_ip, ilinkStartConfig.debug_ip) && oy0.f.a(Integer.valueOf(this.select_domain), Integer.valueOf(ilinkStartConfig.select_domain)) && oy0.f.a(this.running_mode, ilinkStartConfig.running_mode) && oy0.f.a(Integer.valueOf(this.app_version), Integer.valueOf(ilinkStartConfig.app_version)) && oy0.f.a(this.wechat_devicetype, ilinkStartConfig.wechat_devicetype);
    }

    public int getAppVersion() {
        return this.app_version;
    }

    public String getDebugIp() {
        return this.hasSetFields[3] ? this.debug_ip : "";
    }

    public int getDebugNet() {
        return this.debug_net;
    }

    public String getFileDir() {
        return this.hasSetFields[1] ? this.file_dir : "";
    }

    public IlinkRunningMode getRunningMode() {
        return this.hasSetFields[5] ? this.running_mode : IlinkRunningMode.kIlinkDeviceMode;
    }

    public int getSelectDomain() {
        return this.select_domain;
    }

    public g getWechatDevicetype() {
        return this.hasSetFields[7] ? this.wechat_devicetype : g.f181695b;
    }

    public boolean hasAppVersion() {
        return hasFieldNumber(6);
    }

    public boolean hasDebugIp() {
        return hasFieldNumber(3);
    }

    public boolean hasDebugNet() {
        return hasFieldNumber(2);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasFileDir() {
        return hasFieldNumber(1);
    }

    public boolean hasRunningMode() {
        return hasFieldNumber(5);
    }

    public boolean hasSelectDomain() {
        return hasFieldNumber(4);
    }

    public boolean hasWechatDevicetype() {
        return hasFieldNumber(7);
    }

    public IlinkStartConfig mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkStartConfig();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.file_dir;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.debug_net);
            }
            String str2 = this.debug_ip;
            if (str2 != null && this.hasSetFields[3]) {
                aVar.j(3, str2);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.select_domain);
            }
            IlinkRunningMode ilinkRunningMode = this.running_mode;
            if (ilinkRunningMode != null && this.hasSetFields[5]) {
                aVar.e(5, ilinkRunningMode.value);
            }
            if (this.hasSetFields[6]) {
                aVar.e(6, this.app_version);
            }
            g gVar = this.wechat_devicetype;
            if (gVar != null && this.hasSetFields[7]) {
                aVar.b(7, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.file_dir;
            if (str3 != null && this.hasSetFields[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.debug_net);
            }
            String str4 = this.debug_ip;
            if (str4 != null && this.hasSetFields[3]) {
                iE += gl5.a.j(3, str4);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.e(4, this.select_domain);
            }
            IlinkRunningMode ilinkRunningMode2 = this.running_mode;
            if (ilinkRunningMode2 != null && this.hasSetFields[5]) {
                iE += gl5.a.e(5, ilinkRunningMode2.value);
            }
            if (this.hasSetFields[6]) {
                iE += gl5.a.e(6, this.app_version);
            }
            g gVar2 = this.wechat_devicetype;
            return (gVar2 == null || !this.hasSetFields[7]) ? iE : iE + gl5.a.b(7, gVar2);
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
                this.file_dir = aVar3.k(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.debug_net = aVar3.g(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.debug_ip = aVar3.k(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.select_domain = aVar3.g(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.running_mode = IlinkRunningMode.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.app_version = aVar3.g(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.wechat_devicetype = aVar3.d(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkStartConfig setAppVersion(int i16) {
        this.app_version = i16;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkStartConfig setDebugIp(String str) {
        this.debug_ip = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkStartConfig setDebugNet(int i16) {
        this.debug_net = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkStartConfig setFileDir(String str) {
        this.file_dir = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkStartConfig setRunningMode(IlinkRunningMode ilinkRunningMode) {
        this.running_mode = ilinkRunningMode;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkStartConfig setSelectDomain(int i16) {
        this.select_domain = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkStartConfig setWechatDevicetype(g gVar) {
        this.wechat_devicetype = gVar;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkStartConfig mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkStartConfig parseFrom(byte[] bArr) {
        return (IlinkStartConfig) super.parseFrom(bArr);
    }
}
