package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class w20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f413084d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f413085e;

    /* renamed from: f, reason: collision with root package name */
    public int f413086f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f413087g;

    /* renamed from: h, reason: collision with root package name */
    public int f413088h;

    /* renamed from: i, reason: collision with root package name */
    public String f413089i;

    /* renamed from: m, reason: collision with root package name */
    public int f413090m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f413091n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f413092o;

    /* renamed from: p, reason: collision with root package name */
    public int f413093p;

    /* renamed from: q, reason: collision with root package name */
    public String f413094q;

    /* renamed from: r, reason: collision with root package name */
    public int f413095r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w20)) {
            return false;
        }
        w20 w20Var = (w20) fVar;
        return oy0.f.a(this.f413084d, w20Var.f413084d) && oy0.f.a(Integer.valueOf(this.f413085e), Integer.valueOf(w20Var.f413085e)) && oy0.f.a(Integer.valueOf(this.f413086f), Integer.valueOf(w20Var.f413086f)) && oy0.f.a(Boolean.valueOf(this.f413087g), Boolean.valueOf(w20Var.f413087g)) && oy0.f.a(Integer.valueOf(this.f413088h), Integer.valueOf(w20Var.f413088h)) && oy0.f.a(this.f413089i, w20Var.f413089i) && oy0.f.a(Integer.valueOf(this.f413090m), Integer.valueOf(w20Var.f413090m)) && oy0.f.a(Boolean.valueOf(this.f413091n), Boolean.valueOf(w20Var.f413091n)) && oy0.f.a(Boolean.valueOf(this.f413092o), Boolean.valueOf(w20Var.f413092o)) && oy0.f.a(Integer.valueOf(this.f413093p), Integer.valueOf(w20Var.f413093p)) && oy0.f.a(this.f413094q, w20Var.f413094q) && oy0.f.a(Integer.valueOf(this.f413095r), Integer.valueOf(w20Var.f413095r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413084d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.e(2, this.f413085e);
            aVar.e(3, this.f413086f);
            aVar.a(4, this.f413087g);
            aVar.e(5, this.f413088h);
            String str = this.f413089i;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.e(7, this.f413090m);
            aVar.a(8, this.f413091n);
            aVar.a(9, this.f413092o);
            aVar.e(10, this.f413093p);
            String str2 = this.f413094q;
            if (str2 != null) {
                aVar.j(11, str2);
            }
            aVar.e(12, this.f413095r);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0 + gl5.a.e(2, this.f413085e) + gl5.a.e(3, this.f413086f) + gl5.a.a(4, this.f413087g) + gl5.a.e(5, this.f413088h);
            String str3 = this.f413089i;
            if (str3 != null) {
                iG += gl5.a.j(6, str3);
            }
            int iE = iG + gl5.a.e(7, this.f413090m) + gl5.a.a(8, this.f413091n) + gl5.a.a(9, this.f413092o) + gl5.a.e(10, this.f413093p);
            String str4 = this.f413094q;
            if (str4 != null) {
                iE += gl5.a.j(11, str4);
            }
            return iE + gl5.a.e(12, this.f413095r);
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
        w20 w20Var = (w20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    db5 db5Var = new db5();
                    if (bArr2 != null && bArr2.length > 0) {
                        db5Var.parseFrom(bArr2);
                    }
                    w20Var.f413084d.add(db5Var);
                }
                return 0;
            case 2:
                w20Var.f413085e = aVar3.g(iIntValue);
                return 0;
            case 3:
                w20Var.f413086f = aVar3.g(iIntValue);
                return 0;
            case 4:
                w20Var.f413087g = aVar3.c(iIntValue);
                return 0;
            case 5:
                w20Var.f413088h = aVar3.g(iIntValue);
                return 0;
            case 6:
                w20Var.f413089i = aVar3.k(iIntValue);
                return 0;
            case 7:
                w20Var.f413090m = aVar3.g(iIntValue);
                return 0;
            case 8:
                w20Var.f413091n = aVar3.c(iIntValue);
                return 0;
            case 9:
                w20Var.f413092o = aVar3.c(iIntValue);
                return 0;
            case 10:
                w20Var.f413093p = aVar3.g(iIntValue);
                return 0;
            case 11:
                w20Var.f413094q = aVar3.k(iIntValue);
                return 0;
            case 12:
                w20Var.f413095r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
