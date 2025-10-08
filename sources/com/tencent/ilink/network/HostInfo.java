package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class HostInfo extends f {
    private static final HostInfo DEFAULT_INSTANCE = new HostInfo();
    private String origin;
    private String substitute;
    private LinkedList<IPInfo> ip_list = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[4];

    public static HostInfo create() {
        return new HostInfo();
    }

    public static HostInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static HostInfo newBuilder() {
        return new HostInfo();
    }

    public HostInfo addAllElementIpList(Collection<IPInfo> collection) {
        this.ip_list.addAll(collection);
        this.hasSetFields[3] = true;
        return this;
    }

    public HostInfo addElementIpList(IPInfo iPInfo) {
        this.ip_list.add(iPInfo);
        this.hasSetFields[3] = true;
        return this;
    }

    public HostInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof HostInfo)) {
            return false;
        }
        HostInfo hostInfo = (HostInfo) fVar;
        return oy0.f.a(this.origin, hostInfo.origin) && oy0.f.a(this.substitute, hostInfo.substitute) && oy0.f.a(this.ip_list, hostInfo.ip_list);
    }

    public LinkedList<IPInfo> getIpList() {
        return this.ip_list;
    }

    public String getOrigin() {
        return this.hasSetFields[1] ? this.origin : "";
    }

    public String getSubstitute() {
        return this.hasSetFields[2] ? this.substitute : "";
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIpList() {
        return hasFieldNumber(3);
    }

    public boolean hasOrigin() {
        return hasFieldNumber(1);
    }

    public boolean hasSubstitute() {
        return hasFieldNumber(2);
    }

    public HostInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new HostInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.origin;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            String str2 = this.substitute;
            if (str2 != null && this.hasSetFields[2]) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, this.ip_list);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.origin;
            if (str3 != null && this.hasSetFields[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.substitute;
            if (str4 != null && this.hasSetFields[2]) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 8, this.ip_list);
        }
        if (i16 == 2) {
            this.ip_list.clear();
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
            this.origin = aVar3.k(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.substitute = aVar3.k(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            IPInfo iPInfo = new IPInfo();
            if (bArr != null && bArr.length > 0) {
                iPInfo.parseFrom(bArr);
            }
            this.ip_list.add(iPInfo);
        }
        this.hasSetFields[3] = true;
        return 0;
    }

    public HostInfo setIpList(LinkedList<IPInfo> linkedList) {
        this.ip_list = linkedList;
        this.hasSetFields[3] = true;
        return this;
    }

    public HostInfo setOrigin(String str) {
        this.origin = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public HostInfo setSubstitute(String str) {
        this.substitute = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public HostInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public HostInfo parseFrom(byte[] bArr) {
        return (HostInfo) super.parseFrom(bArr);
    }
}
