package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qk extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408340d;

    /* renamed from: e, reason: collision with root package name */
    public String f408341e;

    /* renamed from: f, reason: collision with root package name */
    public int f408342f;

    /* renamed from: g, reason: collision with root package name */
    public int f408343g;

    /* renamed from: h, reason: collision with root package name */
    public uk f408344h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qk)) {
            return false;
        }
        qk qkVar = (qk) fVar;
        return oy0.f.a(this.BaseRequest, qkVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f408340d), Integer.valueOf(qkVar.f408340d)) && oy0.f.a(this.f408341e, qkVar.f408341e) && oy0.f.a(Integer.valueOf(this.f408342f), Integer.valueOf(qkVar.f408342f)) && oy0.f.a(Integer.valueOf(this.f408343g), Integer.valueOf(qkVar.f408343g)) && oy0.f.a(this.f408344h, qkVar.f408344h);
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
            aVar.e(2, this.f408340d);
            String str = this.f408341e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f408342f);
            aVar.e(5, this.f408343g);
            uk ukVar = this.f408344h;
            if (ukVar != null) {
                aVar.i(6, ukVar.computeSize());
                this.f408344h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408340d);
            String str2 = this.f408341e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iE = i17 + gl5.a.e(4, this.f408342f) + gl5.a.e(5, this.f408343g);
            uk ukVar2 = this.f408344h;
            return ukVar2 != null ? iE + gl5.a.i(6, ukVar2.computeSize()) : iE;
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
        qk qkVar = (qk) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    qkVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                qkVar.f408340d = aVar3.g(iIntValue);
                return 0;
            case 3:
                qkVar.f408341e = aVar3.k(iIntValue);
                return 0;
            case 4:
                qkVar.f408342f = aVar3.g(iIntValue);
                return 0;
            case 5:
                qkVar.f408343g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    uk ukVar3 = new uk();
                    if (bArr2 != null && bArr2.length > 0) {
                        ukVar3.parseFrom(bArr2);
                    }
                    qkVar.f408344h = ukVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
