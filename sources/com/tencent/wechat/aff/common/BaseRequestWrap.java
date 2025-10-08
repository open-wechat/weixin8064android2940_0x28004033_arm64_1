package com.tencent.wechat.aff.common;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.jd;

/* loaded from: classes2.dex */
public class BaseRequestWrap extends f {
    private static final BaseRequestWrap DEFAULT_INSTANCE = new BaseRequestWrap();
    public jd BaseRequest = jd.f402282m;

    public static BaseRequestWrap create() {
        return new BaseRequestWrap();
    }

    public static BaseRequestWrap getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static BaseRequestWrap newBuilder() {
        return new BaseRequestWrap();
    }

    public BaseRequestWrap build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof BaseRequestWrap) && oy0.f.a(this.BaseRequest, ((BaseRequestWrap) fVar).BaseRequest);
    }

    public jd getBaseRequest() {
        return this.BaseRequest;
    }

    public BaseRequestWrap mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new BaseRequestWrap();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null) {
                return 0 + gl5.a.i(1, jdVar2.computeSize());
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
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            this.BaseRequest = jdVar3;
        }
        return 0;
    }

    public BaseRequestWrap setBaseRequest(jd jdVar) {
        this.BaseRequest = jdVar;
        return this;
    }

    public BaseRequestWrap mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public BaseRequestWrap parseFrom(byte[] bArr) {
        return (BaseRequestWrap) super.parseFrom(bArr);
    }
}
