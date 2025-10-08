package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkBypassMsgList extends f {
    private static final IlinkBypassMsgList DEFAULT_INSTANCE = new IlinkBypassMsgList();
    private LinkedList<IlinkBypassMsgItem> msgitems = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[2];

    public static IlinkBypassMsgList create() {
        return new IlinkBypassMsgList();
    }

    public static IlinkBypassMsgList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkBypassMsgList newBuilder() {
        return new IlinkBypassMsgList();
    }

    public IlinkBypassMsgList addAllElementMsgitems(Collection<IlinkBypassMsgItem> collection) {
        this.msgitems.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkBypassMsgList addElementMsgitems(IlinkBypassMsgItem ilinkBypassMsgItem) {
        this.msgitems.add(ilinkBypassMsgItem);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkBypassMsgList build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkBypassMsgList) && oy0.f.a(this.msgitems, ((IlinkBypassMsgList) fVar).msgitems);
    }

    public LinkedList<IlinkBypassMsgItem> getMsgitems() {
        return this.msgitems;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasMsgitems() {
        return hasFieldNumber(1);
    }

    public IlinkBypassMsgList mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkBypassMsgList();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.msgitems);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.msgitems) + 0;
        }
        if (i16 == 2) {
            this.msgitems.clear();
            hl5.a aVar = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            IlinkBypassMsgItem ilinkBypassMsgItem = new IlinkBypassMsgItem();
            if (bArr != null && bArr.length > 0) {
                ilinkBypassMsgItem.parseFrom(bArr);
            }
            this.msgitems.add(ilinkBypassMsgItem);
        }
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkBypassMsgList setMsgitems(LinkedList<IlinkBypassMsgItem> linkedList) {
        this.msgitems = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkBypassMsgList mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkBypassMsgList parseFrom(byte[] bArr) {
        return (IlinkBypassMsgList) super.parseFrom(bArr);
    }
}
