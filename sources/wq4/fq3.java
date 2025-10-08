package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fq3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f399293d;

    /* renamed from: e */
    public String f399294e;

    /* renamed from: f */
    public String f399295f;

    /* renamed from: g */
    public final LinkedList f399296g = new LinkedList();

    /* renamed from: h */
    public final LinkedList f399297h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fq3)) {
            return false;
        }
        fq3 fq3Var = (fq3) fVar;
        return oy0.f.a(Integer.valueOf(this.f399293d), Integer.valueOf(fq3Var.f399293d)) && oy0.f.a(this.f399294e, fq3Var.f399294e) && oy0.f.a(this.f399295f, fq3Var.f399295f) && oy0.f.a(this.f399296g, fq3Var.f399296g) && oy0.f.a(this.f399297h, fq3Var.f399297h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399297h;
        LinkedList linkedList2 = this.f399296g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399293d);
            String str = this.f399294e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399295f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399293d) + 0;
            String str3 = this.f399294e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f399295f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            return iE + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        fq3 fq3Var = (fq3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fq3Var.f399293d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fq3Var.f399294e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fq3Var.f399295f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                xq3 xq3Var = new xq3();
                if (bArr2 != null && bArr2.length > 0) {
                    xq3Var.parseFrom(bArr2);
                }
                fq3Var.f399296g.add(xq3Var);
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            br3 br3Var = new br3();
            if (bArr3 != null && bArr3.length > 0) {
                br3Var.parseFrom(bArr3);
            }
            fq3Var.f399297h.add(br3Var);
        }
        return 0;
    }
}
