package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s25 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f409542d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f409543e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f409544f;

    /* renamed from: g, reason: collision with root package name */
    public int f409545g;

    /* renamed from: h, reason: collision with root package name */
    public long f409546h;

    /* renamed from: i, reason: collision with root package name */
    public int f409547i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s25)) {
            return false;
        }
        s25 s25Var = (s25) fVar;
        return oy0.f.a(this.BaseRequest, s25Var.BaseRequest) && oy0.f.a(this.f409542d, s25Var.f409542d) && oy0.f.a(this.f409543e, s25Var.f409543e) && oy0.f.a(this.f409544f, s25Var.f409544f) && oy0.f.a(Integer.valueOf(this.f409545g), Integer.valueOf(s25Var.f409545g)) && oy0.f.a(Long.valueOf(this.f409546h), Long.valueOf(s25Var.f409546h)) && oy0.f.a(Integer.valueOf(this.f409547i), Integer.valueOf(s25Var.f409547i));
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
            oh5 oh5Var = this.f409542d;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f409542d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f409543e;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f409543e.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f409544f;
            if (oh5Var3 != null) {
                aVar.i(4, oh5Var3.computeSize());
                this.f409544f.writeFields(aVar);
            }
            aVar.e(5, this.f409545g);
            aVar.h(6, this.f409546h);
            aVar.e(7, this.f409547i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            oh5 oh5Var4 = this.f409542d;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(2, oh5Var4.computeSize());
            }
            oh5 oh5Var5 = this.f409543e;
            if (oh5Var5 != null) {
                i17 += gl5.a.i(3, oh5Var5.computeSize());
            }
            oh5 oh5Var6 = this.f409544f;
            if (oh5Var6 != null) {
                i17 += gl5.a.i(4, oh5Var6.computeSize());
            }
            return i17 + gl5.a.e(5, this.f409545g) + gl5.a.h(6, this.f409546h) + gl5.a.e(7, this.f409547i);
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
        s25 s25Var = (s25) objArr[1];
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
                    s25Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var7 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var7.b(bArr2);
                    }
                    s25Var.f409542d = oh5Var7;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var8 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var8.b(bArr3);
                    }
                    s25Var.f409543e = oh5Var8;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var9 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var9.b(bArr4);
                    }
                    s25Var.f409544f = oh5Var9;
                }
                return 0;
            case 5:
                s25Var.f409545g = aVar3.g(iIntValue);
                return 0;
            case 6:
                s25Var.f409546h = aVar3.i(iIntValue);
                return 0;
            case 7:
                s25Var.f409547i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
