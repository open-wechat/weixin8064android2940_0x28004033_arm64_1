package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkServerIplist extends f {
    private static final IlinkServerIplist DEFAULT_INSTANCE = new IlinkServerIplist();
    private LinkedList<String> svr_iplist = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[2];

    public static IlinkServerIplist create() {
        return new IlinkServerIplist();
    }

    public static IlinkServerIplist getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkServerIplist newBuilder() {
        return new IlinkServerIplist();
    }

    public IlinkServerIplist addAllElementSvrIplist(Collection<String> collection) {
        this.svr_iplist.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkServerIplist addElementSvrIplist(String str) {
        this.svr_iplist.add(str);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkServerIplist build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkServerIplist) && oy0.f.a(this.svr_iplist, ((IlinkServerIplist) fVar).svr_iplist);
    }

    public LinkedList<String> getSvrIplist() {
        return this.svr_iplist;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasSvrIplist() {
        return hasFieldNumber(1);
    }

    public IlinkServerIplist mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkServerIplist();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 1, this.svr_iplist);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, this.svr_iplist) + 0;
        }
        if (i16 == 2) {
            this.svr_iplist.clear();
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
        this.svr_iplist.add(aVar2.k(iIntValue));
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkServerIplist setSvrIplist(LinkedList<String> linkedList) {
        this.svr_iplist = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkServerIplist mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkServerIplist parseFrom(byte[] bArr) {
        return (IlinkServerIplist) super.parseFrom(bArr);
    }
}
