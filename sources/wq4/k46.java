package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class k46 extends df5 {

    /* renamed from: d */
    public String f402883d;

    /* renamed from: e */
    public k17 f402884e;

    /* renamed from: f */
    public l17 f402885f;

    /* renamed from: g */
    public m17 f402886g;

    /* renamed from: h */
    public s37 f402887h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k46)) {
            return false;
        }
        k46 k46Var = (k46) fVar;
        return oy0.f.a(this.BaseRequest, k46Var.BaseRequest) && oy0.f.a(this.f402883d, k46Var.f402883d) && oy0.f.a(this.f402884e, k46Var.f402884e) && oy0.f.a(this.f402885f, k46Var.f402885f) && oy0.f.a(this.f402886g, k46Var.f402886g) && oy0.f.a(this.f402887h, k46Var.f402887h);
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
            String str = this.f402883d;
            if (str != null) {
                aVar.j(2, str);
            }
            k17 k17Var = this.f402884e;
            if (k17Var != null) {
                aVar.i(3, k17Var.computeSize());
                this.f402884e.writeFields(aVar);
            }
            l17 l17Var = this.f402885f;
            if (l17Var != null) {
                aVar.i(6, l17Var.computeSize());
                this.f402885f.writeFields(aVar);
            }
            m17 m17Var = this.f402886g;
            if (m17Var != null) {
                aVar.i(7, m17Var.computeSize());
                this.f402886g.writeFields(aVar);
            }
            s37 s37Var = this.f402887h;
            if (s37Var != null) {
                aVar.i(8, s37Var.computeSize());
                this.f402887h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f402883d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            k17 k17Var2 = this.f402884e;
            if (k17Var2 != null) {
                i17 += gl5.a.i(3, k17Var2.computeSize());
            }
            l17 l17Var2 = this.f402885f;
            if (l17Var2 != null) {
                i17 += gl5.a.i(6, l17Var2.computeSize());
            }
            m17 m17Var2 = this.f402886g;
            if (m17Var2 != null) {
                i17 += gl5.a.i(7, m17Var2.computeSize());
            }
            s37 s37Var2 = this.f402887h;
            return s37Var2 != null ? i17 + gl5.a.i(8, s37Var2.computeSize()) : i17;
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
        k46 k46Var = (k46) objArr[1];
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
                k46Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            k46Var.f402883d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                k17 k17Var3 = new k17();
                if (bArr2 != null && bArr2.length > 0) {
                    k17Var3.parseFrom(bArr2);
                }
                k46Var.f402884e = k17Var3;
            }
            return 0;
        }
        if (iIntValue == 6) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                l17 l17Var3 = new l17();
                if (bArr3 != null && bArr3.length > 0) {
                    l17Var3.parseFrom(bArr3);
                }
                k46Var.f402885f = l17Var3;
            }
            return 0;
        }
        if (iIntValue == 7) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                m17 m17Var3 = new m17();
                if (bArr4 != null && bArr4.length > 0) {
                    m17Var3.parseFrom(bArr4);
                }
                k46Var.f402886g = m17Var3;
            }
            return 0;
        }
        if (iIntValue != 8) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
            s37 s37Var3 = new s37();
            if (bArr5 != null && bArr5.length > 0) {
                s37Var3.parseFrom(bArr5);
            }
            k46Var.f402887h = s37Var3;
        }
        return 0;
    }
}
