package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkSyncCmdList extends f {
    private static final IlinkSyncCmdList DEFAULT_INSTANCE = new IlinkSyncCmdList();
    private LinkedList<IlinkCmdItem> cmdlist = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[2];

    public static IlinkSyncCmdList create() {
        return new IlinkSyncCmdList();
    }

    public static IlinkSyncCmdList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkSyncCmdList newBuilder() {
        return new IlinkSyncCmdList();
    }

    public IlinkSyncCmdList addAllElementCmdlist(Collection<IlinkCmdItem> collection) {
        this.cmdlist.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkSyncCmdList addElementCmdlist(IlinkCmdItem ilinkCmdItem) {
        this.cmdlist.add(ilinkCmdItem);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkSyncCmdList build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkSyncCmdList) && oy0.f.a(this.cmdlist, ((IlinkSyncCmdList) fVar).cmdlist);
    }

    public LinkedList<IlinkCmdItem> getCmdlist() {
        return this.cmdlist;
    }

    public boolean hasCmdlist() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public IlinkSyncCmdList mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkSyncCmdList();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.cmdlist);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.cmdlist) + 0;
        }
        if (i16 == 2) {
            this.cmdlist.clear();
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
            IlinkCmdItem ilinkCmdItem = new IlinkCmdItem();
            if (bArr != null && bArr.length > 0) {
                ilinkCmdItem.parseFrom(bArr);
            }
            this.cmdlist.add(ilinkCmdItem);
        }
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkSyncCmdList setCmdlist(LinkedList<IlinkCmdItem> linkedList) {
        this.cmdlist = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkSyncCmdList mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkSyncCmdList parseFrom(byte[] bArr) {
        return (IlinkSyncCmdList) super.parseFrom(bArr);
    }
}
