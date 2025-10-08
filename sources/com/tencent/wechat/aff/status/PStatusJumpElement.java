package com.tencent.wechat.aff.status;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class PStatusJumpElement extends f {
    private static final PStatusJumpElement DEFAULT_INSTANCE = new PStatusJumpElement();
    public int elementType = 0;
    public String elementKey = "";
    public LinkedList<PStatusJumpInfo> jumpInfos = new LinkedList<>();

    public static PStatusJumpElement create() {
        return new PStatusJumpElement();
    }

    public static PStatusJumpElement getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static PStatusJumpElement newBuilder() {
        return new PStatusJumpElement();
    }

    public PStatusJumpElement addAllElementJumpInfos(Collection<PStatusJumpInfo> collection) {
        this.jumpInfos.addAll(collection);
        return this;
    }

    public PStatusJumpElement addElementJumpInfos(PStatusJumpInfo pStatusJumpInfo) {
        this.jumpInfos.add(pStatusJumpInfo);
        return this;
    }

    public PStatusJumpElement build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof PStatusJumpElement)) {
            return false;
        }
        PStatusJumpElement pStatusJumpElement = (PStatusJumpElement) fVar;
        return oy0.f.a(Integer.valueOf(this.elementType), Integer.valueOf(pStatusJumpElement.elementType)) && oy0.f.a(this.elementKey, pStatusJumpElement.elementKey) && oy0.f.a(this.jumpInfos, pStatusJumpElement.jumpInfos);
    }

    public String getElementKey() {
        return this.elementKey;
    }

    public int getElementType() {
        return this.elementType;
    }

    public LinkedList<PStatusJumpInfo> getJumpInfos() {
        return this.jumpInfos;
    }

    public PStatusJumpElement mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new PStatusJumpElement();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.elementType);
            String str = this.elementKey;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, this.jumpInfos);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.elementType) + 0;
            String str2 = this.elementKey;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.g(3, 8, this.jumpInfos);
        }
        if (i16 == 2) {
            this.jumpInfos.clear();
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
            this.elementType = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.elementKey = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            PStatusJumpInfo pStatusJumpInfo = new PStatusJumpInfo();
            if (bArr != null && bArr.length > 0) {
                pStatusJumpInfo.parseFrom(bArr);
            }
            this.jumpInfos.add(pStatusJumpInfo);
        }
        return 0;
    }

    public PStatusJumpElement setElementKey(String str) {
        this.elementKey = str;
        return this;
    }

    public PStatusJumpElement setElementType(int i16) {
        this.elementType = i16;
        return this;
    }

    public PStatusJumpElement setJumpInfos(LinkedList<PStatusJumpInfo> linkedList) {
        this.jumpInfos = linkedList;
        return this;
    }

    public PStatusJumpElement mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public PStatusJumpElement parseFrom(byte[] bArr) {
        return (PStatusJumpElement) super.parseFrom(bArr);
    }
}
