package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f398943d;

    /* renamed from: e, reason: collision with root package name */
    public sv1 f398944e;

    /* renamed from: f, reason: collision with root package name */
    public String f398945f;

    /* renamed from: g, reason: collision with root package name */
    public int f398946g;

    /* renamed from: h, reason: collision with root package name */
    public int f398947h;

    /* renamed from: i, reason: collision with root package name */
    public int f398948i;

    /* renamed from: m, reason: collision with root package name */
    public int f398949m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fb)) {
            return false;
        }
        fb fbVar = (fb) fVar;
        return oy0.f.a(Long.valueOf(this.f398943d), Long.valueOf(fbVar.f398943d)) && oy0.f.a(this.f398944e, fbVar.f398944e) && oy0.f.a(this.f398945f, fbVar.f398945f) && oy0.f.a(Integer.valueOf(this.f398946g), Integer.valueOf(fbVar.f398946g)) && oy0.f.a(Integer.valueOf(this.f398947h), Integer.valueOf(fbVar.f398947h)) && oy0.f.a(Integer.valueOf(this.f398948i), Integer.valueOf(fbVar.f398948i)) && oy0.f.a(Integer.valueOf(this.f398949m), Integer.valueOf(fbVar.f398949m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f398943d);
            sv1 sv1Var = this.f398944e;
            if (sv1Var != null) {
                aVar.i(2, sv1Var.computeSize());
                this.f398944e.writeFields(aVar);
            }
            String str = this.f398945f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f398946g);
            aVar.e(5, this.f398947h);
            aVar.e(6, this.f398948i);
            aVar.e(7, this.f398949m);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f398943d) + 0;
            sv1 sv1Var2 = this.f398944e;
            if (sv1Var2 != null) {
                iH += gl5.a.i(2, sv1Var2.computeSize());
            }
            String str2 = this.f398945f;
            if (str2 != null) {
                iH += gl5.a.j(3, str2);
            }
            return iH + gl5.a.e(4, this.f398946g) + gl5.a.e(5, this.f398947h) + gl5.a.e(6, this.f398948i) + gl5.a.e(7, this.f398949m);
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
        fb fbVar = (fb) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fbVar.f398943d = aVar3.i(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sv1 sv1Var3 = new sv1();
                    if (bArr != null && bArr.length > 0) {
                        sv1Var3.parseFrom(bArr);
                    }
                    fbVar.f398944e = sv1Var3;
                }
                return 0;
            case 3:
                fbVar.f398945f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fbVar.f398946g = aVar3.g(iIntValue);
                return 0;
            case 5:
                fbVar.f398947h = aVar3.g(iIntValue);
                return 0;
            case 6:
                fbVar.f398948i = aVar3.g(iIntValue);
                return 0;
            case 7:
                fbVar.f398949m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
