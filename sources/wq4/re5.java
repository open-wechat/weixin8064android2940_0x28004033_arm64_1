package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class re5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408994d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f408995e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public oh5 f408996f;

    /* renamed from: g, reason: collision with root package name */
    public oh5 f408997g;

    /* renamed from: h, reason: collision with root package name */
    public int f408998h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof re5)) {
            return false;
        }
        re5 re5Var = (re5) fVar;
        return oy0.f.a(this.BaseRequest, re5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f408994d), Integer.valueOf(re5Var.f408994d)) && oy0.f.a(this.f408995e, re5Var.f408995e) && oy0.f.a(this.f408996f, re5Var.f408996f) && oy0.f.a(this.f408997g, re5Var.f408997g) && oy0.f.a(Integer.valueOf(this.f408998h), Integer.valueOf(re5Var.f408998h));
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
            aVar.e(2, this.f408994d);
            aVar.g(3, 8, this.f408995e);
            oh5 oh5Var = this.f408996f;
            if (oh5Var != null) {
                aVar.i(4, oh5Var.computeSize());
                this.f408996f.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f408997g;
            if (oh5Var2 != null) {
                aVar.i(5, oh5Var2.computeSize());
                this.f408997g.writeFields(aVar);
            }
            aVar.e(6, this.f408998h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408994d) + gl5.a.g(3, 8, this.f408995e);
            oh5 oh5Var3 = this.f408996f;
            if (oh5Var3 != null) {
                i17 += gl5.a.i(4, oh5Var3.computeSize());
            }
            oh5 oh5Var4 = this.f408997g;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(5, oh5Var4.computeSize());
            }
            return i17 + gl5.a.e(6, this.f408998h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408995e.clear();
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
        re5 re5Var = (re5) objArr[1];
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
                    re5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                re5Var.f408994d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var5 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var5.b(bArr3);
                    }
                    re5Var.f408995e.add(oh5Var5);
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var6 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var6.b(bArr4);
                    }
                    re5Var.f408996f = oh5Var6;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var7 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var7.b(bArr5);
                    }
                    re5Var.f408997g = oh5Var7;
                }
                return 0;
            case 6:
                re5Var.f408998h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
