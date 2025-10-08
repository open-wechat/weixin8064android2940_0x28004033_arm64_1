package com.tencent.wechat.aff.finder;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class FinderPrefetchEchoResponse extends f {
    private static final FinderPrefetchEchoResponse DEFAULT_INSTANCE = new FinderPrefetchEchoResponse();
    public String body = "";

    public static FinderPrefetchEchoResponse create() {
        return new FinderPrefetchEchoResponse();
    }

    public static FinderPrefetchEchoResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderPrefetchEchoResponse newBuilder() {
        return new FinderPrefetchEchoResponse();
    }

    public FinderPrefetchEchoResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof FinderPrefetchEchoResponse) && oy0.f.a(this.body, ((FinderPrefetchEchoResponse) fVar).body);
    }

    public String getBody() {
        return this.body;
    }

    public FinderPrefetchEchoResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderPrefetchEchoResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.body;
            if (str != null) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.body;
            if (str2 != null) {
                return 0 + gl5.a.j(1, str2);
            }
            return 0;
        }
        if (i16 == 2) {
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
        if (iIntValue != 1) {
            return -1;
        }
        this.body = aVar3.k(iIntValue);
        return 0;
    }

    public FinderPrefetchEchoResponse setBody(String str) {
        this.body = str;
        return this;
    }

    public FinderPrefetchEchoResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderPrefetchEchoResponse parseFrom(byte[] bArr) {
        return (FinderPrefetchEchoResponse) super.parseFrom(bArr);
    }
}
