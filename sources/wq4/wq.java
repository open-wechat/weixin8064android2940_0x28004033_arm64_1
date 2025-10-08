package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class wq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f413625d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public om6 f413626e;

    /* renamed from: f, reason: collision with root package name */
    public int f413627f;

    /* renamed from: g, reason: collision with root package name */
    public int f413628g;

    /* renamed from: h, reason: collision with root package name */
    public String f413629h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wq)) {
            return false;
        }
        wq wqVar = (wq) fVar;
        return oy0.f.a(this.f413625d, wqVar.f413625d) && oy0.f.a(this.f413626e, wqVar.f413626e) && oy0.f.a(Integer.valueOf(this.f413627f), Integer.valueOf(wqVar.f413627f)) && oy0.f.a(Integer.valueOf(this.f413628g), Integer.valueOf(wqVar.f413628g)) && oy0.f.a(this.f413629h, wqVar.f413629h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413625d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            om6 om6Var = this.f413626e;
            if (om6Var != null) {
                aVar.i(2, om6Var.computeSize());
                this.f413626e.writeFields(aVar);
            }
            aVar.e(3, this.f413627f);
            aVar.e(4, this.f413628g);
            String str = this.f413629h;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            om6 om6Var2 = this.f413626e;
            if (om6Var2 != null) {
                iG += gl5.a.i(2, om6Var2.computeSize());
            }
            int iE = iG + gl5.a.e(3, this.f413627f) + gl5.a.e(4, this.f413628g);
            String str2 = this.f413629h;
            return str2 != null ? iE + gl5.a.j(5, str2) : iE;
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
        wq wqVar = (wq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                vp vpVar = new vp();
                if (bArr2 != null && bArr2.length > 0) {
                    vpVar.parseFrom(bArr2);
                }
                wqVar.f413625d.add(vpVar);
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                wqVar.f413627f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                wqVar.f413628g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            wqVar.f413629h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            om6 om6Var3 = new om6();
            if (bArr3 != null && bArr3.length > 0) {
                om6Var3.parseFrom(bArr3);
            }
            wqVar.f413626e = om6Var3;
        }
        return 0;
    }
}
