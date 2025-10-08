package o73;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class p extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f317197d;

    /* renamed from: e, reason: collision with root package name */
    public long f317198e;

    /* renamed from: f, reason: collision with root package name */
    public int f317199f;

    /* renamed from: g, reason: collision with root package name */
    public o f317200g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f317201h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(this.BaseRequest, pVar.BaseRequest) && oy0.f.a(Long.valueOf(this.f317197d), Long.valueOf(pVar.f317197d)) && oy0.f.a(Long.valueOf(this.f317198e), Long.valueOf(pVar.f317198e)) && oy0.f.a(Integer.valueOf(this.f317199f), Integer.valueOf(pVar.f317199f)) && oy0.f.a(this.f317200g, pVar.f317200g) && oy0.f.a(this.f317201h, pVar.f317201h);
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
            aVar.h(2, this.f317197d);
            aVar.h(3, this.f317198e);
            aVar.e(4, this.f317199f);
            o oVar = this.f317200g;
            if (oVar != null) {
                aVar.i(5, oVar.computeSize());
                this.f317200g.writeFields(aVar);
            }
            aVar.g(6, 8, this.f317201h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f317197d) + gl5.a.h(3, this.f317198e) + gl5.a.e(4, this.f317199f);
            o oVar2 = this.f317200g;
            if (oVar2 != null) {
                i17 += gl5.a.i(5, oVar2.computeSize());
            }
            return i17 + gl5.a.g(6, 8, this.f317201h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f317201h.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        p pVar = (p) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    pVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                pVar.f317197d = aVar3.i(iIntValue);
                return 0;
            case 3:
                pVar.f317198e = aVar3.i(iIntValue);
                return 0;
            case 4:
                pVar.f317199f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    o oVar3 = new o();
                    if (bArr3 != null && bArr3.length > 0) {
                        oVar3.parseFrom(bArr3);
                    }
                    pVar.f317200g = oVar3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    a aVar4 = new a();
                    if (bArr4 != null && bArr4.length > 0) {
                        aVar4.parseFrom(bArr4);
                    }
                    pVar.f317201h.add(aVar4);
                }
                return 0;
            default:
                return -1;
        }
    }
}
