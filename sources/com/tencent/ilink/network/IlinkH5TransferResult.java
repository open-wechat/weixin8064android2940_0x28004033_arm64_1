package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkH5TransferResult extends f {
    private static final IlinkH5TransferResult DEFAULT_INSTANCE = new IlinkH5TransferResult();
    private String resp_data;
    private LinkedList<HttpHeader> header = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[3];

    public static IlinkH5TransferResult create() {
        return new IlinkH5TransferResult();
    }

    public static IlinkH5TransferResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkH5TransferResult newBuilder() {
        return new IlinkH5TransferResult();
    }

    public IlinkH5TransferResult addAllElementHeader(Collection<HttpHeader> collection) {
        this.header.addAll(collection);
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkH5TransferResult addElementHeader(HttpHeader httpHeader) {
        this.header.add(httpHeader);
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkH5TransferResult build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkH5TransferResult)) {
            return false;
        }
        IlinkH5TransferResult ilinkH5TransferResult = (IlinkH5TransferResult) fVar;
        return oy0.f.a(this.resp_data, ilinkH5TransferResult.resp_data) && oy0.f.a(this.header, ilinkH5TransferResult.header);
    }

    public LinkedList<HttpHeader> getHeader() {
        return this.header;
    }

    public String getRespData() {
        return this.hasSetFields[1] ? this.resp_data : "";
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasHeader() {
        return hasFieldNumber(2);
    }

    public boolean hasRespData() {
        return hasFieldNumber(1);
    }

    public IlinkH5TransferResult mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkH5TransferResult();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.resp_data;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.header);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.resp_data;
            if (str2 != null && this.hasSetFields[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            return iJ + gl5.a.g(2, 8, this.header);
        }
        if (i16 == 2) {
            this.header.clear();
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
            this.resp_data = aVar3.k(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            HttpHeader httpHeader = new HttpHeader();
            if (bArr != null && bArr.length > 0) {
                httpHeader.parseFrom(bArr);
            }
            this.header.add(httpHeader);
        }
        this.hasSetFields[2] = true;
        return 0;
    }

    public IlinkH5TransferResult setHeader(LinkedList<HttpHeader> linkedList) {
        this.header = linkedList;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkH5TransferResult setRespData(String str) {
        this.resp_data = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkH5TransferResult mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkH5TransferResult parseFrom(byte[] bArr) {
        return (IlinkH5TransferResult) super.parseFrom(bArr);
    }
}
