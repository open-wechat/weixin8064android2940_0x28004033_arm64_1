package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class pl3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public j96 f407439d;

    /* renamed from: e */
    public String f407440e;

    /* renamed from: f */
    public w35 f407441f;

    /* renamed from: g */
    public w35 f407442g;

    /* renamed from: h */
    public int f407443h;

    /* renamed from: i */
    public final LinkedList f407444i = new LinkedList();

    /* renamed from: m */
    public boolean f407445m;

    /* renamed from: n */
    public xc f407446n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pl3)) {
            return false;
        }
        pl3 pl3Var = (pl3) fVar;
        return oy0.f.a(this.f407439d, pl3Var.f407439d) && oy0.f.a(this.f407440e, pl3Var.f407440e) && oy0.f.a(this.f407441f, pl3Var.f407441f) && oy0.f.a(this.f407442g, pl3Var.f407442g) && oy0.f.a(Integer.valueOf(this.f407443h), Integer.valueOf(pl3Var.f407443h)) && oy0.f.a(this.f407444i, pl3Var.f407444i) && oy0.f.a(Boolean.valueOf(this.f407445m), Boolean.valueOf(pl3Var.f407445m)) && oy0.f.a(this.f407446n, pl3Var.f407446n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407444i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            j96 j96Var = this.f407439d;
            if (j96Var != null) {
                aVar.i(1, j96Var.computeSize());
                this.f407439d.writeFields(aVar);
            }
            String str = this.f407440e;
            if (str != null) {
                aVar.j(2, str);
            }
            w35 w35Var = this.f407441f;
            if (w35Var != null) {
                aVar.i(3, w35Var.computeSize());
                this.f407441f.writeFields(aVar);
            }
            w35 w35Var2 = this.f407442g;
            if (w35Var2 != null) {
                aVar.i(4, w35Var2.computeSize());
                this.f407442g.writeFields(aVar);
            }
            aVar.e(5, this.f407443h);
            aVar.g(6, 1, linkedList);
            aVar.a(7, this.f407445m);
            xc xcVar = this.f407446n;
            if (xcVar != null) {
                aVar.i(8, xcVar.computeSize());
                this.f407446n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            j96 j96Var2 = this.f407439d;
            int i17 = j96Var2 != null ? 0 + gl5.a.i(1, j96Var2.computeSize()) : 0;
            String str2 = this.f407440e;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            w35 w35Var3 = this.f407441f;
            if (w35Var3 != null) {
                i17 += gl5.a.i(3, w35Var3.computeSize());
            }
            w35 w35Var4 = this.f407442g;
            if (w35Var4 != null) {
                i17 += gl5.a.i(4, w35Var4.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f407443h) + gl5.a.g(6, 1, linkedList) + gl5.a.a(7, this.f407445m);
            xc xcVar2 = this.f407446n;
            return xcVar2 != null ? iE + gl5.a.i(8, xcVar2.computeSize()) : iE;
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
        pl3 pl3Var = (pl3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    j96 j96Var3 = new j96();
                    if (bArr2 != null && bArr2.length > 0) {
                        j96Var3.parseFrom(bArr2);
                    }
                    pl3Var.f407439d = j96Var3;
                }
                return 0;
            case 2:
                pl3Var.f407440e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    w35 w35Var5 = new w35();
                    if (bArr3 != null && bArr3.length > 0) {
                        w35Var5.parseFrom(bArr3);
                    }
                    pl3Var.f407441f = w35Var5;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    w35 w35Var6 = new w35();
                    if (bArr4 != null && bArr4.length > 0) {
                        w35Var6.parseFrom(bArr4);
                    }
                    pl3Var.f407442g = w35Var6;
                }
                return 0;
            case 5:
                pl3Var.f407443h = aVar3.g(iIntValue);
                return 0;
            case 6:
                pl3Var.f407444i.add(aVar3.k(iIntValue));
                return 0;
            case 7:
                pl3Var.f407445m = aVar3.c(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    xc xcVar3 = new xc();
                    if (bArr5 != null && bArr5.length > 0) {
                        xcVar3.parseFrom(bArr5);
                    }
                    pl3Var.f407446n = xcVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
