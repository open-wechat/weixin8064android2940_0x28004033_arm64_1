package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class ExportExternInfo extends f {
    public long sourceid;
    public long ssid;

    public static final ExportExternInfo create() {
        return new ExportExternInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ExportExternInfo)) {
            return false;
        }
        ExportExternInfo exportExternInfo = (ExportExternInfo) fVar;
        return oy0.f.a(Long.valueOf(this.sourceid), Long.valueOf(exportExternInfo.sourceid)) && oy0.f.a(Long.valueOf(this.ssid), Long.valueOf(exportExternInfo.ssid));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.h(1, this.sourceid);
            aVar.h(2, this.ssid);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.sourceid) + 0 + gl5.a.h(2, this.ssid);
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
        ExportExternInfo exportExternInfo = (ExportExternInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            exportExternInfo.sourceid = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        exportExternInfo.ssid = aVar3.i(iIntValue);
        return 0;
    }

    public ExportExternInfo setSourceid(long j16) {
        this.sourceid = j16;
        return this;
    }

    public ExportExternInfo setSsid(long j16) {
        this.ssid = j16;
        return this;
    }
}
