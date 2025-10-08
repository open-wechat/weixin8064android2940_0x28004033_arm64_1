package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class fo6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f399259d;

    /* renamed from: e, reason: collision with root package name */
    public int f399260e;

    /* renamed from: f, reason: collision with root package name */
    public String f399261f;

    /* renamed from: g, reason: collision with root package name */
    public int f399262g;

    /* renamed from: h, reason: collision with root package name */
    public int f399263h;

    /* renamed from: i, reason: collision with root package name */
    public int f399264i;

    /* renamed from: m, reason: collision with root package name */
    public int f399265m;

    /* renamed from: n, reason: collision with root package name */
    public LinkedList f399266n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public oh5 f399267o;

    /* renamed from: p, reason: collision with root package name */
    public int f399268p;

    /* renamed from: q, reason: collision with root package name */
    public int f399269q;

    /* renamed from: r, reason: collision with root package name */
    public int f399270r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fo6)) {
            return false;
        }
        fo6 fo6Var = (fo6) fVar;
        return oy0.f.a(this.BaseRequest, fo6Var.BaseRequest) && oy0.f.a(this.f399259d, fo6Var.f399259d) && oy0.f.a(Integer.valueOf(this.f399260e), Integer.valueOf(fo6Var.f399260e)) && oy0.f.a(this.f399261f, fo6Var.f399261f) && oy0.f.a(Integer.valueOf(this.f399262g), Integer.valueOf(fo6Var.f399262g)) && oy0.f.a(Integer.valueOf(this.f399263h), Integer.valueOf(fo6Var.f399263h)) && oy0.f.a(Integer.valueOf(this.f399264i), Integer.valueOf(fo6Var.f399264i)) && oy0.f.a(Integer.valueOf(this.f399265m), Integer.valueOf(fo6Var.f399265m)) && oy0.f.a(this.f399266n, fo6Var.f399266n) && oy0.f.a(this.f399267o, fo6Var.f399267o) && oy0.f.a(Integer.valueOf(this.f399268p), Integer.valueOf(fo6Var.f399268p)) && oy0.f.a(Integer.valueOf(this.f399269q), Integer.valueOf(fo6Var.f399269q)) && oy0.f.a(Integer.valueOf(this.f399270r), Integer.valueOf(fo6Var.f399270r));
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
            nh5 nh5Var = this.f399259d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f399259d.writeFields(aVar);
            }
            aVar.e(3, this.f399260e);
            String str = this.f399261f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f399262g);
            aVar.e(6, this.f399263h);
            aVar.e(7, this.f399264i);
            aVar.e(8, this.f399265m);
            aVar.g(9, 8, this.f399266n);
            oh5 oh5Var = this.f399267o;
            if (oh5Var != null) {
                aVar.i(10, oh5Var.computeSize());
                this.f399267o.writeFields(aVar);
            }
            aVar.e(11, this.f399268p);
            aVar.e(12, this.f399269q);
            aVar.e(16, this.f399270r);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            nh5 nh5Var2 = this.f399259d;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(2, nh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f399260e);
            String str2 = this.f399261f;
            if (str2 != null) {
                iE += gl5.a.j(4, str2);
            }
            int iE2 = iE + gl5.a.e(5, this.f399262g) + gl5.a.e(6, this.f399263h) + gl5.a.e(7, this.f399264i) + gl5.a.e(8, this.f399265m) + gl5.a.g(9, 8, this.f399266n);
            oh5 oh5Var2 = this.f399267o;
            if (oh5Var2 != null) {
                iE2 += gl5.a.i(10, oh5Var2.computeSize());
            }
            return iE2 + gl5.a.e(11, this.f399268p) + gl5.a.e(12, this.f399269q) + gl5.a.e(16, this.f399270r);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f399266n.clear();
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
        fo6 fo6Var = (fo6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 16) {
            fo6Var.f399270r = aVar3.g(iIntValue);
            return 0;
        }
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
                    fo6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var3.b(bArr3);
                    }
                    fo6Var.f399259d = nh5Var3;
                }
                return 0;
            case 3:
                fo6Var.f399260e = aVar3.g(iIntValue);
                return 0;
            case 4:
                fo6Var.f399261f = aVar3.k(iIntValue);
                return 0;
            case 5:
                fo6Var.f399262g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fo6Var.f399263h = aVar3.g(iIntValue);
                return 0;
            case 7:
                fo6Var.f399264i = aVar3.g(iIntValue);
                return 0;
            case 8:
                fo6Var.f399265m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var3 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var3.b(bArr4);
                    }
                    fo6Var.f399266n.add(oh5Var3);
                }
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var4 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var4.b(bArr5);
                    }
                    fo6Var.f399267o = oh5Var4;
                }
                return 0;
            case 11:
                fo6Var.f399268p = aVar3.g(iIntValue);
                return 0;
            case 12:
                fo6Var.f399269q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
