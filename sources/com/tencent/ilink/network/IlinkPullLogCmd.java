package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkPullLogCmd extends f {
    private static final IlinkPullLogCmd DEFAULT_INSTANCE = new IlinkPullLogCmd();
    private int end_time;
    private String ext_buffer;
    private String ilink_capath;
    private boolean include_devlog;
    private int start_time;
    private String upload_token;
    private int use_nettype;
    private LinkedList<String> ilink_appids = new LinkedList<>();
    private LinkedList<String> ilink_logs = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[10];

    public static IlinkPullLogCmd create() {
        return new IlinkPullLogCmd();
    }

    public static IlinkPullLogCmd getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkPullLogCmd newBuilder() {
        return new IlinkPullLogCmd();
    }

    public IlinkPullLogCmd addAllElementIlinkAppids(Collection<String> collection) {
        this.ilink_appids.addAll(collection);
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkPullLogCmd addAllElementIlinkLogs(Collection<String> collection) {
        this.ilink_logs.addAll(collection);
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkPullLogCmd addElementIlinkAppids(String str) {
        this.ilink_appids.add(str);
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkPullLogCmd addElementIlinkLogs(String str) {
        this.ilink_logs.add(str);
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkPullLogCmd build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkPullLogCmd)) {
            return false;
        }
        IlinkPullLogCmd ilinkPullLogCmd = (IlinkPullLogCmd) fVar;
        return oy0.f.a(Integer.valueOf(this.start_time), Integer.valueOf(ilinkPullLogCmd.start_time)) && oy0.f.a(Integer.valueOf(this.end_time), Integer.valueOf(ilinkPullLogCmd.end_time)) && oy0.f.a(this.upload_token, ilinkPullLogCmd.upload_token) && oy0.f.a(Integer.valueOf(this.use_nettype), Integer.valueOf(ilinkPullLogCmd.use_nettype)) && oy0.f.a(this.ilink_appids, ilinkPullLogCmd.ilink_appids) && oy0.f.a(Boolean.valueOf(this.include_devlog), Boolean.valueOf(ilinkPullLogCmd.include_devlog)) && oy0.f.a(this.ext_buffer, ilinkPullLogCmd.ext_buffer) && oy0.f.a(this.ilink_capath, ilinkPullLogCmd.ilink_capath) && oy0.f.a(this.ilink_logs, ilinkPullLogCmd.ilink_logs);
    }

    public int getEndTime() {
        return this.end_time;
    }

    public String getExtBuffer() {
        return this.hasSetFields[7] ? this.ext_buffer : "";
    }

    public LinkedList<String> getIlinkAppids() {
        return this.ilink_appids;
    }

    public String getIlinkCapath() {
        return this.hasSetFields[8] ? this.ilink_capath : "";
    }

    public LinkedList<String> getIlinkLogs() {
        return this.ilink_logs;
    }

    public boolean getIncludeDevlog() {
        return this.include_devlog;
    }

    public int getStartTime() {
        return this.start_time;
    }

    public String getUploadToken() {
        return this.hasSetFields[3] ? this.upload_token : "";
    }

    public int getUseNettype() {
        return this.use_nettype;
    }

    public boolean hasEndTime() {
        return hasFieldNumber(2);
    }

    public boolean hasExtBuffer() {
        return hasFieldNumber(7);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIlinkAppids() {
        return hasFieldNumber(5);
    }

    public boolean hasIlinkCapath() {
        return hasFieldNumber(8);
    }

    public boolean hasIlinkLogs() {
        return hasFieldNumber(9);
    }

    public boolean hasIncludeDevlog() {
        return hasFieldNumber(6);
    }

    public boolean hasStartTime() {
        return hasFieldNumber(1);
    }

    public boolean hasUploadToken() {
        return hasFieldNumber(3);
    }

    public boolean hasUseNettype() {
        return hasFieldNumber(4);
    }

    public IlinkPullLogCmd mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkPullLogCmd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.start_time);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.end_time);
            }
            String str = this.upload_token;
            if (str != null && this.hasSetFields[3]) {
                aVar.j(3, str);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.use_nettype);
            }
            aVar.g(5, 1, this.ilink_appids);
            if (this.hasSetFields[6]) {
                aVar.a(6, this.include_devlog);
            }
            String str2 = this.ext_buffer;
            if (str2 != null && this.hasSetFields[7]) {
                aVar.j(7, str2);
            }
            String str3 = this.ilink_capath;
            if (str3 != null && this.hasSetFields[8]) {
                aVar.j(8, str3);
            }
            aVar.g(9, 1, this.ilink_logs);
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.start_time) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.end_time);
            }
            String str4 = this.upload_token;
            if (str4 != null && this.hasSetFields[3]) {
                iE += gl5.a.j(3, str4);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.e(4, this.use_nettype);
            }
            int iG = iE + gl5.a.g(5, 1, this.ilink_appids);
            if (this.hasSetFields[6]) {
                iG += gl5.a.a(6, this.include_devlog);
            }
            String str5 = this.ext_buffer;
            if (str5 != null && this.hasSetFields[7]) {
                iG += gl5.a.j(7, str5);
            }
            String str6 = this.ilink_capath;
            if (str6 != null && this.hasSetFields[8]) {
                iG += gl5.a.j(8, str6);
            }
            return iG + gl5.a.g(9, 1, this.ilink_logs);
        }
        if (i16 == 2) {
            this.ilink_appids.clear();
            this.ilink_logs.clear();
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
                this.start_time = aVar3.g(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.end_time = aVar3.g(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.upload_token = aVar3.k(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.use_nettype = aVar3.g(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.ilink_appids.add(aVar3.k(iIntValue));
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.include_devlog = aVar3.c(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.ext_buffer = aVar3.k(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.ilink_capath = aVar3.k(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.ilink_logs.add(aVar3.k(iIntValue));
                this.hasSetFields[9] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkPullLogCmd setEndTime(int i16) {
        this.end_time = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkPullLogCmd setExtBuffer(String str) {
        this.ext_buffer = str;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkPullLogCmd setIlinkAppids(LinkedList<String> linkedList) {
        this.ilink_appids = linkedList;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkPullLogCmd setIlinkCapath(String str) {
        this.ilink_capath = str;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkPullLogCmd setIlinkLogs(LinkedList<String> linkedList) {
        this.ilink_logs = linkedList;
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkPullLogCmd setIncludeDevlog(boolean z16) {
        this.include_devlog = z16;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkPullLogCmd setStartTime(int i16) {
        this.start_time = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkPullLogCmd setUploadToken(String str) {
        this.upload_token = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkPullLogCmd setUseNettype(int i16) {
        this.use_nettype = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkPullLogCmd mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkPullLogCmd parseFrom(byte[] bArr) {
        return (IlinkPullLogCmd) super.parseFrom(bArr);
    }
}
