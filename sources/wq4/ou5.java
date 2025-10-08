package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ou5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f406815d;

    /* renamed from: e, reason: collision with root package name */
    public int f406816e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f406817f;

    /* renamed from: g, reason: collision with root package name */
    public int f406818g;

    /* renamed from: h, reason: collision with root package name */
    public int f406819h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f406820i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ou5)) {
            return false;
        }
        ou5 ou5Var = (ou5) fVar;
        return oy0.f.a(this.f406815d, ou5Var.f406815d) && oy0.f.a(Integer.valueOf(this.f406816e), Integer.valueOf(ou5Var.f406816e)) && oy0.f.a(this.f406817f, ou5Var.f406817f) && oy0.f.a(Integer.valueOf(this.f406818g), Integer.valueOf(ou5Var.f406818g)) && oy0.f.a(Integer.valueOf(this.f406819h), Integer.valueOf(ou5Var.f406819h)) && oy0.f.a(this.f406820i, ou5Var.f406820i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f406815d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f406815d.writeFields(aVar);
            }
            aVar.e(2, this.f406816e);
            oh5 oh5Var2 = this.f406817f;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f406817f.writeFields(aVar);
            }
            aVar.e(4, this.f406818g);
            aVar.e(5, this.f406819h);
            aVar.k(6, 2, this.f406820i);
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var3 = this.f406815d;
            int i17 = (oh5Var3 != null ? 0 + gl5.a.i(1, oh5Var3.computeSize()) : 0) + gl5.a.e(2, this.f406816e);
            oh5 oh5Var4 = this.f406817f;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(3, oh5Var4.computeSize());
            }
            return i17 + gl5.a.e(4, this.f406818g) + gl5.a.e(5, this.f406819h) + gl5.a.k(6, 2, this.f406820i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f406820i.clear();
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
        ou5 ou5Var = (ou5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    oh5 oh5Var5 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var5.b(bArr2);
                    }
                    ou5Var.f406815d = oh5Var5;
                }
                return 0;
            case 2:
                ou5Var.f406816e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var6 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var6.b(bArr3);
                    }
                    ou5Var.f406817f = oh5Var6;
                }
                return 0;
            case 4:
                ou5Var.f406818g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ou5Var.f406819h = aVar3.g(iIntValue);
                return 0;
            case 6:
                byte[] bArr4 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr4, 0, bArr4.length);
                LinkedList linkedList = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList.add(Integer.valueOf(aVar4.f()));
                }
                ou5Var.f406820i = linkedList;
                return 0;
            default:
                return -1;
        }
    }
}
