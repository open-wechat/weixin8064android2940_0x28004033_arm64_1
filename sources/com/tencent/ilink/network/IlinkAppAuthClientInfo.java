package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkAppAuthClientInfo extends f {
    private static final IlinkAppAuthClientInfo DEFAULT_INSTANCE = new IlinkAppAuthClientInfo();
    private LinkedList<HostInfo> host_list = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[2];

    public static IlinkAppAuthClientInfo create() {
        return new IlinkAppAuthClientInfo();
    }

    public static IlinkAppAuthClientInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkAppAuthClientInfo newBuilder() {
        return new IlinkAppAuthClientInfo();
    }

    public IlinkAppAuthClientInfo addAllElementHostList(Collection<HostInfo> collection) {
        this.host_list.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkAppAuthClientInfo addElementHostList(HostInfo hostInfo) {
        this.host_list.add(hostInfo);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkAppAuthClientInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkAppAuthClientInfo) && oy0.f.a(this.host_list, ((IlinkAppAuthClientInfo) fVar).host_list);
    }

    public LinkedList<HostInfo> getHostList() {
        return this.host_list;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasHostList() {
        return hasFieldNumber(1);
    }

    public IlinkAppAuthClientInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkAppAuthClientInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.host_list);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.host_list) + 0;
        }
        if (i16 == 2) {
            this.host_list.clear();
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
            HostInfo hostInfo = new HostInfo();
            if (bArr != null && bArr.length > 0) {
                hostInfo.parseFrom(bArr);
            }
            this.host_list.add(hostInfo);
        }
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkAppAuthClientInfo setHostList(LinkedList<HostInfo> linkedList) {
        this.host_list = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkAppAuthClientInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkAppAuthClientInfo parseFrom(byte[] bArr) {
        return (IlinkAppAuthClientInfo) super.parseFrom(bArr);
    }
}
