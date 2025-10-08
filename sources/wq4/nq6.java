package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class nq6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405930d;

    /* renamed from: e, reason: collision with root package name */
    public int f405931e;

    /* renamed from: f, reason: collision with root package name */
    public int f405932f;

    /* renamed from: g, reason: collision with root package name */
    public int f405933g;

    /* renamed from: h, reason: collision with root package name */
    public int f405934h;

    /* renamed from: i, reason: collision with root package name */
    public int f405935i;

    /* renamed from: m, reason: collision with root package name */
    public int f405936m;

    /* renamed from: o, reason: collision with root package name */
    public int f405938o;

    /* renamed from: p, reason: collision with root package name */
    public int f405939p;

    /* renamed from: r, reason: collision with root package name */
    public int f405941r;

    /* renamed from: s, reason: collision with root package name */
    public int f405942s;

    /* renamed from: n, reason: collision with root package name */
    public LinkedList f405937n = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public LinkedList f405940q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nq6)) {
            return false;
        }
        nq6 nq6Var = (nq6) fVar;
        return oy0.f.a(this.BaseRequest, nq6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f405930d), Integer.valueOf(nq6Var.f405930d)) && oy0.f.a(Integer.valueOf(this.f405931e), Integer.valueOf(nq6Var.f405931e)) && oy0.f.a(Integer.valueOf(this.f405932f), Integer.valueOf(nq6Var.f405932f)) && oy0.f.a(Integer.valueOf(this.f405933g), Integer.valueOf(nq6Var.f405933g)) && oy0.f.a(Integer.valueOf(this.f405934h), Integer.valueOf(nq6Var.f405934h)) && oy0.f.a(Integer.valueOf(this.f405935i), Integer.valueOf(nq6Var.f405935i)) && oy0.f.a(Integer.valueOf(this.f405936m), Integer.valueOf(nq6Var.f405936m)) && oy0.f.a(this.f405937n, nq6Var.f405937n) && oy0.f.a(Integer.valueOf(this.f405938o), Integer.valueOf(nq6Var.f405938o)) && oy0.f.a(Integer.valueOf(this.f405939p), Integer.valueOf(nq6Var.f405939p)) && oy0.f.a(this.f405940q, nq6Var.f405940q) && oy0.f.a(Integer.valueOf(this.f405941r), Integer.valueOf(nq6Var.f405941r)) && oy0.f.a(Integer.valueOf(this.f405942s), Integer.valueOf(nq6Var.f405942s));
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
            aVar.e(2, this.f405930d);
            aVar.e(3, this.f405931e);
            aVar.e(4, this.f405932f);
            aVar.e(5, this.f405933g);
            aVar.e(6, this.f405934h);
            aVar.e(7, this.f405935i);
            aVar.e(8, this.f405936m);
            aVar.k(9, 2, this.f405937n);
            aVar.e(10, this.f405938o);
            aVar.e(11, this.f405939p);
            aVar.k(12, 2, this.f405940q);
            aVar.e(13, this.f405941r);
            aVar.e(14, this.f405942s);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405930d) + gl5.a.e(3, this.f405931e) + gl5.a.e(4, this.f405932f) + gl5.a.e(5, this.f405933g) + gl5.a.e(6, this.f405934h) + gl5.a.e(7, this.f405935i) + gl5.a.e(8, this.f405936m) + gl5.a.k(9, 2, this.f405937n) + gl5.a.e(10, this.f405938o) + gl5.a.e(11, this.f405939p) + gl5.a.k(12, 2, this.f405940q) + gl5.a.e(13, this.f405941r) + gl5.a.e(14, this.f405942s);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405937n.clear();
            this.f405940q.clear();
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
        nq6 nq6Var = (nq6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    nq6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                nq6Var.f405930d = aVar3.g(iIntValue);
                return 0;
            case 3:
                nq6Var.f405931e = aVar3.g(iIntValue);
                return 0;
            case 4:
                nq6Var.f405932f = aVar3.g(iIntValue);
                return 0;
            case 5:
                nq6Var.f405933g = aVar3.g(iIntValue);
                return 0;
            case 6:
                nq6Var.f405934h = aVar3.g(iIntValue);
                return 0;
            case 7:
                nq6Var.f405935i = aVar3.g(iIntValue);
                return 0;
            case 8:
                nq6Var.f405936m = aVar3.g(iIntValue);
                return 0;
            case 9:
                byte[] bArr3 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr3, 0, bArr3.length);
                LinkedList linkedList = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList.add(Integer.valueOf(aVar4.f()));
                }
                nq6Var.f405937n = linkedList;
                return 0;
            case 10:
                nq6Var.f405938o = aVar3.g(iIntValue);
                return 0;
            case 11:
                nq6Var.f405939p = aVar3.g(iIntValue);
                return 0;
            case 12:
                byte[] bArr4 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar5 = new jl5.a(bArr4, 0, bArr4.length);
                LinkedList linkedList2 = new LinkedList();
                while (aVar5.f280927c < aVar5.f280926b) {
                    linkedList2.add(Integer.valueOf(aVar5.f()));
                }
                nq6Var.f405940q = linkedList2;
                return 0;
            case 13:
                nq6Var.f405941r = aVar3.g(iIntValue);
                return 0;
            case 14:
                nq6Var.f405942s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
