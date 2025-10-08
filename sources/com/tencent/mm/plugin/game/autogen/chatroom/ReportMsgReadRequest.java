package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.df5;
import wq4.jd;

/* loaded from: classes2.dex */
public class ReportMsgReadRequest extends df5 {
    public String chatroom_name;
    public LinkedList<Long> read_seq_list = new LinkedList<>();

    public static final ReportMsgReadRequest create() {
        return new ReportMsgReadRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ReportMsgReadRequest)) {
            return false;
        }
        ReportMsgReadRequest reportMsgReadRequest = (ReportMsgReadRequest) fVar;
        return oy0.f.a(this.BaseRequest, reportMsgReadRequest.BaseRequest) && oy0.f.a(this.chatroom_name, reportMsgReadRequest.chatroom_name) && oy0.f.a(this.read_seq_list, reportMsgReadRequest.read_seq_list);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.chatroom_name;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 3, this.read_seq_list);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.chatroom_name;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.g(3, 3, this.read_seq_list);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.read_seq_list.clear();
            hl5.a aVar2 = new hl5.a(bArr, f.unknownTagHandler);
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
        ReportMsgReadRequest reportMsgReadRequest = (ReportMsgReadRequest) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                reportMsgReadRequest.chatroom_name = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            reportMsgReadRequest.read_seq_list.add(Long.valueOf(aVar3.i(iIntValue)));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr2 != null && bArr2.length > 0) {
                jdVar3.parseFrom(bArr2);
            }
            reportMsgReadRequest.BaseRequest = jdVar3;
        }
        return 0;
    }

    public ReportMsgReadRequest setChatroom_name(String str) {
        this.chatroom_name = str;
        return this;
    }

    public ReportMsgReadRequest setRead_seq_list(LinkedList<Long> linkedList) {
        this.read_seq_list = linkedList;
        return this;
    }
}
