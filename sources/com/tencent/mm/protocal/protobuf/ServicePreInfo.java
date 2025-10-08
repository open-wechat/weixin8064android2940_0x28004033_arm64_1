package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.hz4;

/* loaded from: classes2.dex */
public class ServicePreInfo extends f {
    public LinkedList<hz4> media_list = new LinkedList<>();

    public static final ServicePreInfo create() {
        return new ServicePreInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof ServicePreInfo) && oy0.f.a(this.media_list, ((ServicePreInfo) fVar).media_list);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.media_list);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.media_list) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.media_list.clear();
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
        ServicePreInfo servicePreInfo = (ServicePreInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            hz4 hz4Var = new hz4();
            if (bArr2 != null && bArr2.length > 0) {
                hz4Var.parseFrom(bArr2);
            }
            servicePreInfo.media_list.add(hz4Var);
        }
        return 0;
    }

    public ServicePreInfo setMedia_list(LinkedList<hz4> linkedList) {
        this.media_list = linkedList;
        return this;
    }
}
