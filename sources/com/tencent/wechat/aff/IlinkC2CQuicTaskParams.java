package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkC2CQuicTaskParams extends f {
    private static final IlinkC2CQuicTaskParams DEFAULT_INSTANCE = new IlinkC2CQuicTaskParams();
    private IlinkC2CHostIPHint host_map_hint;
    private LinkedList<IlinkC2CQuicHostMap> quic_host_map = new LinkedList<>();
    private LinkedList<IlinkC2CQuicForceHost> force_quic_host = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[4];

    public static IlinkC2CQuicTaskParams create() {
        return new IlinkC2CQuicTaskParams();
    }

    public static IlinkC2CQuicTaskParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CQuicTaskParams newBuilder() {
        return new IlinkC2CQuicTaskParams();
    }

    public IlinkC2CQuicTaskParams addAllElementForceQuicHost(Collection<IlinkC2CQuicForceHost> collection) {
        this.force_quic_host.addAll(collection);
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CQuicTaskParams addAllElementQuicHostMap(Collection<IlinkC2CQuicHostMap> collection) {
        this.quic_host_map.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CQuicTaskParams addElementForceQuicHost(IlinkC2CQuicForceHost ilinkC2CQuicForceHost) {
        this.force_quic_host.add(ilinkC2CQuicForceHost);
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CQuicTaskParams addElementQuicHostMap(IlinkC2CQuicHostMap ilinkC2CQuicHostMap) {
        this.quic_host_map.add(ilinkC2CQuicHostMap);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CQuicTaskParams build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CQuicTaskParams)) {
            return false;
        }
        IlinkC2CQuicTaskParams ilinkC2CQuicTaskParams = (IlinkC2CQuicTaskParams) fVar;
        return oy0.f.a(this.quic_host_map, ilinkC2CQuicTaskParams.quic_host_map) && oy0.f.a(this.force_quic_host, ilinkC2CQuicTaskParams.force_quic_host) && oy0.f.a(this.host_map_hint, ilinkC2CQuicTaskParams.host_map_hint);
    }

    public LinkedList<IlinkC2CQuicForceHost> getForceQuicHost() {
        return this.force_quic_host;
    }

    public IlinkC2CHostIPHint getHostMapHint() {
        return this.hasSetFields[3] ? this.host_map_hint : IlinkC2CHostIPHint.create();
    }

    public LinkedList<IlinkC2CQuicHostMap> getQuicHostMap() {
        return this.quic_host_map;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasForceQuicHost() {
        return hasFieldNumber(2);
    }

    public boolean hasHostMapHint() {
        return hasFieldNumber(3);
    }

    public boolean hasQuicHostMap() {
        return hasFieldNumber(1);
    }

    public IlinkC2CQuicTaskParams mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CQuicTaskParams();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 8, this.quic_host_map);
            aVar.g(2, 8, this.force_quic_host);
            IlinkC2CHostIPHint ilinkC2CHostIPHint = this.host_map_hint;
            if (ilinkC2CHostIPHint != null && this.hasSetFields[3]) {
                aVar.i(3, ilinkC2CHostIPHint.computeSize());
                this.host_map_hint.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.quic_host_map) + 0 + gl5.a.g(2, 8, this.force_quic_host);
            IlinkC2CHostIPHint ilinkC2CHostIPHint2 = this.host_map_hint;
            return (ilinkC2CHostIPHint2 == null || !this.hasSetFields[3]) ? iG : iG + gl5.a.i(3, ilinkC2CHostIPHint2.computeSize());
        }
        if (i16 == 2) {
            this.quic_host_map.clear();
            this.force_quic_host.clear();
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                IlinkC2CQuicHostMap ilinkC2CQuicHostMap = new IlinkC2CQuicHostMap();
                if (bArr != null && bArr.length > 0) {
                    ilinkC2CQuicHostMap.parseFrom(bArr);
                }
                this.quic_host_map.add(ilinkC2CQuicHostMap);
            }
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                IlinkC2CQuicForceHost ilinkC2CQuicForceHost = new IlinkC2CQuicForceHost();
                if (bArr2 != null && bArr2.length > 0) {
                    ilinkC2CQuicForceHost.parseFrom(bArr2);
                }
                this.force_quic_host.add(ilinkC2CQuicForceHost);
            }
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            IlinkC2CHostIPHint ilinkC2CHostIPHint3 = new IlinkC2CHostIPHint();
            if (bArr3 != null && bArr3.length > 0) {
                ilinkC2CHostIPHint3.parseFrom(bArr3);
            }
            this.host_map_hint = ilinkC2CHostIPHint3;
        }
        this.hasSetFields[3] = true;
        return 0;
    }

    public IlinkC2CQuicTaskParams setForceQuicHost(LinkedList<IlinkC2CQuicForceHost> linkedList) {
        this.force_quic_host = linkedList;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CQuicTaskParams setHostMapHint(IlinkC2CHostIPHint ilinkC2CHostIPHint) {
        this.host_map_hint = ilinkC2CHostIPHint;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CQuicTaskParams setQuicHostMap(LinkedList<IlinkC2CQuicHostMap> linkedList) {
        this.quic_host_map = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CQuicTaskParams mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CQuicTaskParams parseFrom(byte[] bArr) {
        return (IlinkC2CQuicTaskParams) super.parseFrom(bArr);
    }
}
