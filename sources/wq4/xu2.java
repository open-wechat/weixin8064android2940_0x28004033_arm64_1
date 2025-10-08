package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xu2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f414640d;

    /* renamed from: e */
    public String f414641e;

    /* renamed from: f */
    public long f414642f;

    /* renamed from: g */
    public boolean f414643g;

    /* renamed from: h */
    public float f414644h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f414645i;

    /* renamed from: m */
    public LinkedList f414646m = new LinkedList();

    /* renamed from: n */
    public yu2 f414647n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xu2)) {
            return false;
        }
        xu2 xu2Var = (xu2) fVar;
        return oy0.f.a(Integer.valueOf(this.f414640d), Integer.valueOf(xu2Var.f414640d)) && oy0.f.a(this.f414641e, xu2Var.f414641e) && oy0.f.a(Long.valueOf(this.f414642f), Long.valueOf(xu2Var.f414642f)) && oy0.f.a(Boolean.valueOf(this.f414643g), Boolean.valueOf(xu2Var.f414643g)) && oy0.f.a(Float.valueOf(this.f414644h), Float.valueOf(xu2Var.f414644h)) && oy0.f.a(this.f414645i, xu2Var.f414645i) && oy0.f.a(this.f414646m, xu2Var.f414646m) && oy0.f.a(this.f414647n, xu2Var.f414647n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414640d);
            String str = this.f414641e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f414642f);
            aVar.a(4, this.f414643g);
            aVar.d(5, this.f414644h);
            com.tencent.mm.protobuf.g gVar = this.f414645i;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            aVar.g(7, 8, this.f414646m);
            yu2 yu2Var = this.f414647n;
            if (yu2Var != null) {
                aVar.i(8, yu2Var.computeSize());
                this.f414647n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414640d) + 0;
            String str2 = this.f414641e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            int iH = iE + gl5.a.h(3, this.f414642f) + gl5.a.a(4, this.f414643g) + gl5.a.d(5, this.f414644h);
            com.tencent.mm.protobuf.g gVar2 = this.f414645i;
            if (gVar2 != null) {
                iH += gl5.a.b(6, gVar2);
            }
            int iG = iH + gl5.a.g(7, 8, this.f414646m);
            yu2 yu2Var2 = this.f414647n;
            return yu2Var2 != null ? iG + gl5.a.i(8, yu2Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f414646m.clear();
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
        xu2 xu2Var = (xu2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xu2Var.f414640d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xu2Var.f414641e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xu2Var.f414642f = aVar3.i(iIntValue);
                return 0;
            case 4:
                xu2Var.f414643g = aVar3.c(iIntValue);
                return 0;
            case 5:
                xu2Var.f414644h = aVar3.f(iIntValue);
                return 0;
            case 6:
                xu2Var.f414645i = aVar3.d(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    xu2 xu2Var2 = new xu2();
                    if (bArr2 != null && bArr2.length > 0) {
                        xu2Var2.parseFrom(bArr2);
                    }
                    xu2Var.f414646m.add(xu2Var2);
                }
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    yu2 yu2Var3 = new yu2();
                    if (bArr3 != null && bArr3.length > 0) {
                        yu2Var3.parseFrom(bArr3);
                    }
                    xu2Var.f414647n = yu2Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
