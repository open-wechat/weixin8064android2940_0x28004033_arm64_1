package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class m83 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404756d;

    /* renamed from: e, reason: collision with root package name */
    public int f404757e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f404758f;

    /* renamed from: g, reason: collision with root package name */
    public rv3 f404759g;

    /* renamed from: h, reason: collision with root package name */
    public String f404760h;

    /* renamed from: i, reason: collision with root package name */
    public int f404761i;

    /* renamed from: m, reason: collision with root package name */
    public int f404762m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f404763n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public int f404764o;

    /* renamed from: p, reason: collision with root package name */
    public int f404765p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m83)) {
            return false;
        }
        m83 m83Var = (m83) fVar;
        return oy0.f.a(this.BaseRequest, m83Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f404756d), Integer.valueOf(m83Var.f404756d)) && oy0.f.a(Integer.valueOf(this.f404757e), Integer.valueOf(m83Var.f404757e)) && oy0.f.a(this.f404758f, m83Var.f404758f) && oy0.f.a(this.f404759g, m83Var.f404759g) && oy0.f.a(this.f404760h, m83Var.f404760h) && oy0.f.a(Integer.valueOf(this.f404761i), Integer.valueOf(m83Var.f404761i)) && oy0.f.a(Integer.valueOf(this.f404762m), Integer.valueOf(m83Var.f404762m)) && oy0.f.a(this.f404763n, m83Var.f404763n) && oy0.f.a(Integer.valueOf(this.f404764o), Integer.valueOf(m83Var.f404764o)) && oy0.f.a(Integer.valueOf(this.f404765p), Integer.valueOf(m83Var.f404765p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404763n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f404756d);
            aVar.e(3, this.f404757e);
            nh5 nh5Var = this.f404758f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f404758f.writeFields(aVar);
            }
            rv3 rv3Var = this.f404759g;
            if (rv3Var != null) {
                aVar.i(5, rv3Var.computeSize());
                this.f404759g.writeFields(aVar);
            }
            String str = this.f404760h;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.e(7, this.f404761i);
            aVar.e(8, this.f404762m);
            aVar.g(11, 8, linkedList);
            aVar.e(12, this.f404764o);
            aVar.e(14, this.f404765p);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404756d) + gl5.a.e(3, this.f404757e);
            nh5 nh5Var2 = this.f404758f;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(4, nh5Var2.computeSize());
            }
            rv3 rv3Var2 = this.f404759g;
            if (rv3Var2 != null) {
                i17 += gl5.a.i(5, rv3Var2.computeSize());
            }
            String str2 = this.f404760h;
            if (str2 != null) {
                i17 += gl5.a.j(6, str2);
            }
            return i17 + gl5.a.e(7, this.f404761i) + gl5.a.e(8, this.f404762m) + gl5.a.g(11, 8, linkedList) + gl5.a.e(12, this.f404764o) + gl5.a.e(14, this.f404765p);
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
        m83 m83Var = (m83) objArr[1];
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
                    m83Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                m83Var.f404756d = aVar3.g(iIntValue);
                return 0;
            case 3:
                m83Var.f404757e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var3.b(bArr3);
                    }
                    m83Var.f404758f = nh5Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    rv3 rv3Var3 = new rv3();
                    if (bArr4 != null && bArr4.length > 0) {
                        rv3Var3.parseFrom(bArr4);
                    }
                    m83Var.f404759g = rv3Var3;
                }
                return 0;
            case 6:
                m83Var.f404760h = aVar3.k(iIntValue);
                return 0;
            case 7:
                m83Var.f404761i = aVar3.g(iIntValue);
                return 0;
            case 8:
                m83Var.f404762m = aVar3.g(iIntValue);
                return 0;
            case 9:
            case 10:
            case 13:
            default:
                return -1;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    ew4 ew4Var = new ew4();
                    if (bArr5 != null && bArr5.length > 0) {
                        ew4Var.parseFrom(bArr5);
                    }
                    m83Var.f404763n.add(ew4Var);
                }
                return 0;
            case 12:
                m83Var.f404764o = aVar3.g(iIntValue);
                return 0;
            case 14:
                m83Var.f404765p = aVar3.g(iIntValue);
                return 0;
        }
    }
}
