package vv2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class s0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f386751d;

    /* renamed from: e, reason: collision with root package name */
    public String f386752e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f386753f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f386754g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) fVar;
        return oy0.f.a(this.BaseRequest, s0Var.BaseRequest) && oy0.f.a(this.f386751d, s0Var.f386751d) && oy0.f.a(this.f386752e, s0Var.f386752e) && oy0.f.a(this.f386753f, s0Var.f386753f) && oy0.f.a(this.f386754g, s0Var.f386754g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f386751d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f386752e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f386753f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f386754g;
            if (gVar2 != null) {
                aVar.b(5, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f386751d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f386752e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f386753f;
            if (gVar3 != null) {
                i17 += gl5.a.b(4, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f386754g;
            return gVar4 != null ? i17 + gl5.a.b(5, gVar4) : i17;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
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
        s0 s0Var = (s0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                s0Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            s0Var.f386751d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            s0Var.f386752e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            s0Var.f386753f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        s0Var.f386754g = aVar3.d(iIntValue);
        return 0;
    }
}
