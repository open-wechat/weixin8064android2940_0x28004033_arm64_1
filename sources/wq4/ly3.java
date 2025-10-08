package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class ly3 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public long f404509e;

    /* renamed from: f, reason: collision with root package name */
    public int f404510f;

    /* renamed from: g, reason: collision with root package name */
    public String f404511g;

    /* renamed from: h, reason: collision with root package name */
    public String f404512h;

    /* renamed from: i, reason: collision with root package name */
    public pz3 f404513i;

    /* renamed from: m, reason: collision with root package name */
    public String f404514m;

    /* renamed from: o, reason: collision with root package name */
    public long f404516o;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f404508d = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public int f404515n = 1;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ly3)) {
            return false;
        }
        ly3 ly3Var = (ly3) fVar;
        return oy0.f.a(this.f404508d, ly3Var.f404508d) && oy0.f.a(Long.valueOf(this.f404509e), Long.valueOf(ly3Var.f404509e)) && oy0.f.a(Integer.valueOf(this.f404510f), Integer.valueOf(ly3Var.f404510f)) && oy0.f.a(this.f404511g, ly3Var.f404511g) && oy0.f.a(this.f404512h, ly3Var.f404512h) && oy0.f.a(this.f404513i, ly3Var.f404513i) && oy0.f.a(this.f404514m, ly3Var.f404514m) && oy0.f.a(Integer.valueOf(this.f404515n), Integer.valueOf(ly3Var.f404515n)) && oy0.f.a(Long.valueOf(this.f404516o), Long.valueOf(ly3Var.f404516o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404508d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.h(2, this.f404509e);
            aVar.e(3, this.f404510f);
            String str = this.f404511g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f404512h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            pz3 pz3Var = this.f404513i;
            if (pz3Var != null) {
                aVar.i(6, pz3Var.computeSize());
                this.f404513i.writeFields(aVar);
            }
            String str3 = this.f404514m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f404515n);
            aVar.h(100, this.f404516o);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0 + gl5.a.h(2, this.f404509e) + gl5.a.e(3, this.f404510f);
            String str4 = this.f404511g;
            if (str4 != null) {
                iG += gl5.a.j(4, str4);
            }
            String str5 = this.f404512h;
            if (str5 != null) {
                iG += gl5.a.j(5, str5);
            }
            pz3 pz3Var2 = this.f404513i;
            if (pz3Var2 != null) {
                iG += gl5.a.i(6, pz3Var2.computeSize());
            }
            String str6 = this.f404514m;
            if (str6 != null) {
                iG += gl5.a.j(7, str6);
            }
            return iG + gl5.a.e(8, this.f404515n) + gl5.a.h(100, this.f404516o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        ly3 ly3Var = (ly3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            ly3Var.f404516o = aVar3.i(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ky3 ky3Var = new ky3();
                    if (bArr2 != null && bArr2.length > 0) {
                        ky3Var.parseFrom(bArr2);
                    }
                    ly3Var.f404508d.add(ky3Var);
                }
                return 0;
            case 2:
                ly3Var.f404509e = aVar3.i(iIntValue);
                return 0;
            case 3:
                ly3Var.f404510f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ly3Var.f404511g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ly3Var.f404512h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    pz3 pz3Var3 = new pz3();
                    if (bArr3 != null && bArr3.length > 0) {
                        pz3Var3.parseFrom(bArr3);
                    }
                    ly3Var.f404513i = pz3Var3;
                }
                return 0;
            case 7:
                ly3Var.f404514m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ly3Var.f404515n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
