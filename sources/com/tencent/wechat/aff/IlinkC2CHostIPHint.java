package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkC2CHostIPHint extends f {
    private static final IlinkC2CHostIPHint DEFAULT_INSTANCE = new IlinkC2CHostIPHint();
    private LinkedList<IlinkC2CHostIpMap> host_map = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[2];

    public static IlinkC2CHostIPHint create() {
        return new IlinkC2CHostIPHint();
    }

    public static IlinkC2CHostIPHint getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CHostIPHint newBuilder() {
        return new IlinkC2CHostIPHint();
    }

    public IlinkC2CHostIPHint addAllElementHostMap(Collection<IlinkC2CHostIpMap> collection) {
        this.host_map.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CHostIPHint addElementHostMap(IlinkC2CHostIpMap ilinkC2CHostIpMap) {
        this.host_map.add(ilinkC2CHostIpMap);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CHostIPHint build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkC2CHostIPHint) && oy0.f.a(this.host_map, ((IlinkC2CHostIPHint) fVar).host_map);
    }

    public LinkedList<IlinkC2CHostIpMap> getHostMap() {
        return this.host_map;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasHostMap() {
        return hasFieldNumber(1);
    }

    public IlinkC2CHostIPHint mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CHostIPHint();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.host_map);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.host_map) + 0;
        }
        if (i16 == 2) {
            this.host_map.clear();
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
            IlinkC2CHostIpMap ilinkC2CHostIpMap = new IlinkC2CHostIpMap();
            if (bArr != null && bArr.length > 0) {
                ilinkC2CHostIpMap.parseFrom(bArr);
            }
            this.host_map.add(ilinkC2CHostIpMap);
        }
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkC2CHostIPHint setHostMap(LinkedList<IlinkC2CHostIpMap> linkedList) {
        this.host_map = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CHostIPHint mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CHostIPHint parseFrom(byte[] bArr) {
        return (IlinkC2CHostIPHint) super.parseFrom(bArr);
    }
}
