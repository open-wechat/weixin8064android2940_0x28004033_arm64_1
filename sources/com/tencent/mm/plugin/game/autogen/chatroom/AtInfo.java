package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class AtInfo extends f {
    public LinkedList<Long> seq_list = new LinkedList<>();

    public static final AtInfo create() {
        return new AtInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof AtInfo) && oy0.f.a(this.seq_list, ((AtInfo) fVar).seq_list);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 3, this.seq_list);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 3, this.seq_list) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.seq_list.clear();
            hl5.a aVar = new hl5.a(bArr, f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        AtInfo atInfo = (AtInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        atInfo.seq_list.add(Long.valueOf(aVar2.i(iIntValue)));
        return 0;
    }

    public AtInfo setSeq_list(LinkedList<Long> linkedList) {
        this.seq_list = linkedList;
        return this;
    }
}
