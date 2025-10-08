package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class m43 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404643d;

    /* renamed from: f, reason: collision with root package name */
    public int f404645f;

    /* renamed from: h, reason: collision with root package name */
    public int f404647h;

    /* renamed from: m, reason: collision with root package name */
    public int f404649m;

    /* renamed from: n, reason: collision with root package name */
    public oh5 f404650n;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f404644e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f404646g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f404648i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m43)) {
            return false;
        }
        m43 m43Var = (m43) fVar;
        return oy0.f.a(this.BaseRequest, m43Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f404643d), Integer.valueOf(m43Var.f404643d)) && oy0.f.a(this.f404644e, m43Var.f404644e) && oy0.f.a(Integer.valueOf(this.f404645f), Integer.valueOf(m43Var.f404645f)) && oy0.f.a(this.f404646g, m43Var.f404646g) && oy0.f.a(Integer.valueOf(this.f404647h), Integer.valueOf(m43Var.f404647h)) && oy0.f.a(this.f404648i, m43Var.f404648i) && oy0.f.a(Integer.valueOf(this.f404649m), Integer.valueOf(m43Var.f404649m)) && oy0.f.a(this.f404650n, m43Var.f404650n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404646g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f404643d);
            aVar.g(3, 8, this.f404644e);
            aVar.e(4, this.f404645f);
            aVar.g(5, 8, linkedList);
            aVar.e(6, this.f404647h);
            aVar.g(7, 8, this.f404648i);
            aVar.e(8, this.f404649m);
            oh5 oh5Var = this.f404650n;
            if (oh5Var != null) {
                aVar.i(9, oh5Var.computeSize());
                this.f404650n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404643d) + gl5.a.g(3, 8, this.f404644e) + gl5.a.e(4, this.f404645f) + gl5.a.g(5, 8, linkedList) + gl5.a.e(6, this.f404647h) + gl5.a.g(7, 8, this.f404648i) + gl5.a.e(8, this.f404649m);
            oh5 oh5Var2 = this.f404650n;
            return oh5Var2 != null ? i17 + gl5.a.i(9, oh5Var2.computeSize()) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f404644e.clear();
            linkedList.clear();
            this.f404648i.clear();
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
        m43 m43Var = (m43) objArr[1];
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
                    m43Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                m43Var.f404643d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var3 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var3.b(bArr3);
                    }
                    m43Var.f404644e.add(oh5Var3);
                }
                return 0;
            case 4:
                m43Var.f404645f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var4 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var4.b(bArr4);
                    }
                    m43Var.f404646g.add(oh5Var4);
                }
                return 0;
            case 6:
                m43Var.f404647h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var5 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var5.b(bArr5);
                    }
                    m43Var.f404648i.add(oh5Var5);
                }
                return 0;
            case 8:
                m43Var.f404649m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    oh5 oh5Var6 = new oh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        oh5Var6.b(bArr6);
                    }
                    m43Var.f404650n = oh5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
