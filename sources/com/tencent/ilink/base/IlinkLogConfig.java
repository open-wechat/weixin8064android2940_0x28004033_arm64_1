package com.tencent.ilink.base;

import com.tencent.ilink.network.IlinkLogLevel;
import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkLogConfig extends f {
    private static final IlinkLogConfig DEFAULT_INSTANCE = new IlinkLogConfig();
    private boolean config_xlog;
    private boolean custom_log;
    private boolean enable_console;
    private boolean enable_filter;
    private boolean enable_xlog;
    private final boolean[] hasSetFields = new boolean[9];
    private IlinkLogLevel level;
    private IlinkLogMode log_mode;
    private String xlog_so_name;

    public static IlinkLogConfig create() {
        return new IlinkLogConfig();
    }

    public static IlinkLogConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkLogConfig newBuilder() {
        return new IlinkLogConfig();
    }

    public IlinkLogConfig build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkLogConfig)) {
            return false;
        }
        IlinkLogConfig ilinkLogConfig = (IlinkLogConfig) fVar;
        return oy0.f.a(this.level, ilinkLogConfig.level) && oy0.f.a(Boolean.valueOf(this.custom_log), Boolean.valueOf(ilinkLogConfig.custom_log)) && oy0.f.a(Boolean.valueOf(this.enable_console), Boolean.valueOf(ilinkLogConfig.enable_console)) && oy0.f.a(Boolean.valueOf(this.enable_filter), Boolean.valueOf(ilinkLogConfig.enable_filter)) && oy0.f.a(Boolean.valueOf(this.enable_xlog), Boolean.valueOf(ilinkLogConfig.enable_xlog)) && oy0.f.a(this.xlog_so_name, ilinkLogConfig.xlog_so_name) && oy0.f.a(Boolean.valueOf(this.config_xlog), Boolean.valueOf(ilinkLogConfig.config_xlog)) && oy0.f.a(this.log_mode, ilinkLogConfig.log_mode);
    }

    public boolean getConfigXlog() {
        return this.config_xlog;
    }

    public boolean getCustomLog() {
        return this.custom_log;
    }

    public boolean getEnableConsole() {
        return this.enable_console;
    }

    public boolean getEnableFilter() {
        return this.enable_filter;
    }

    public boolean getEnableXlog() {
        return this.enable_xlog;
    }

    public IlinkLogLevel getLevel() {
        return this.hasSetFields[1] ? this.level : IlinkLogLevel.kIlinkLogLevelVerbose;
    }

    public IlinkLogMode getLogMode() {
        return this.hasSetFields[8] ? this.log_mode : IlinkLogMode.kIlinkLogModeSync;
    }

    public String getXlogSoName() {
        return this.hasSetFields[6] ? this.xlog_so_name : "";
    }

    public boolean hasConfigXlog() {
        return hasFieldNumber(7);
    }

    public boolean hasCustomLog() {
        return hasFieldNumber(2);
    }

    public boolean hasEnableConsole() {
        return hasFieldNumber(3);
    }

    public boolean hasEnableFilter() {
        return hasFieldNumber(4);
    }

    public boolean hasEnableXlog() {
        return hasFieldNumber(5);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasLevel() {
        return hasFieldNumber(1);
    }

    public boolean hasLogMode() {
        return hasFieldNumber(8);
    }

    public boolean hasXlogSoName() {
        return hasFieldNumber(6);
    }

    public IlinkLogConfig mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkLogConfig();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.level.value);
            }
            if (this.hasSetFields[2]) {
                aVar.a(2, this.custom_log);
            }
            if (this.hasSetFields[3]) {
                aVar.a(3, this.enable_console);
            }
            if (this.hasSetFields[4]) {
                aVar.a(4, this.enable_filter);
            }
            if (this.hasSetFields[5]) {
                aVar.a(5, this.enable_xlog);
            }
            String str = this.xlog_so_name;
            if (str != null && this.hasSetFields[6]) {
                aVar.j(6, str);
            }
            if (this.hasSetFields[7]) {
                aVar.a(7, this.config_xlog);
            }
            if (this.hasSetFields[8]) {
                aVar.e(8, this.log_mode.value);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.level.value) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.a(2, this.custom_log);
            }
            if (this.hasSetFields[3]) {
                iE += gl5.a.a(3, this.enable_console);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.a(4, this.enable_filter);
            }
            if (this.hasSetFields[5]) {
                iE += gl5.a.a(5, this.enable_xlog);
            }
            String str2 = this.xlog_so_name;
            if (str2 != null && this.hasSetFields[6]) {
                iE += gl5.a.j(6, str2);
            }
            if (this.hasSetFields[7]) {
                iE += gl5.a.a(7, this.config_xlog);
            }
            return this.hasSetFields[8] ? iE + gl5.a.e(8, this.log_mode.value) : iE;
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
                this.level = IlinkLogLevel.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.custom_log = aVar3.c(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.enable_console = aVar3.c(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.enable_filter = aVar3.c(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.enable_xlog = aVar3.c(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.xlog_so_name = aVar3.k(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.config_xlog = aVar3.c(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.log_mode = IlinkLogMode.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkLogConfig setConfigXlog(boolean z16) {
        this.config_xlog = z16;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkLogConfig setCustomLog(boolean z16) {
        this.custom_log = z16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkLogConfig setEnableConsole(boolean z16) {
        this.enable_console = z16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkLogConfig setEnableFilter(boolean z16) {
        this.enable_filter = z16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkLogConfig setEnableXlog(boolean z16) {
        this.enable_xlog = z16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkLogConfig setLevel(IlinkLogLevel ilinkLogLevel) {
        this.level = ilinkLogLevel;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkLogConfig setLogMode(IlinkLogMode ilinkLogMode) {
        this.log_mode = ilinkLogMode;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkLogConfig setXlogSoName(String str) {
        this.xlog_so_name = str;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkLogConfig mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkLogConfig parseFrom(byte[] bArr) {
        return (IlinkLogConfig) super.parseFrom(bArr);
    }
}
