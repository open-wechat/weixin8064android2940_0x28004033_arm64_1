package com.tencent.wechat.aff.ext_device;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d extends f {

    /* renamed from: s */
    public static final d f202755s = new d();

    /* renamed from: d */
    public int f202756d;

    /* renamed from: e */
    public g f202757e;

    /* renamed from: f */
    public String f202758f;

    /* renamed from: g */
    public e f202759g;

    /* renamed from: h */
    public int f202760h;

    /* renamed from: i */
    public int f202761i;

    /* renamed from: m */
    public int f202762m;

    /* renamed from: n */
    public int f202763n;

    /* renamed from: o */
    public int f202764o;

    /* renamed from: p */
    public String f202765p;

    /* renamed from: q */
    public int f202766q;

    /* renamed from: r */
    public final boolean[] f202767r = new boolean[12];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof d)) {
            return false;
        }
        d dVar = (d) fVar;
        return oy0.f.a(Integer.valueOf(this.f202756d), Integer.valueOf(dVar.f202756d)) && oy0.f.a(this.f202757e, dVar.f202757e) && oy0.f.a(this.f202758f, dVar.f202758f) && oy0.f.a(this.f202759g, dVar.f202759g) && oy0.f.a(Integer.valueOf(this.f202760h), Integer.valueOf(dVar.f202760h)) && oy0.f.a(Integer.valueOf(this.f202761i), Integer.valueOf(dVar.f202761i)) && oy0.f.a(Integer.valueOf(this.f202762m), Integer.valueOf(dVar.f202762m)) && oy0.f.a(Integer.valueOf(this.f202763n), Integer.valueOf(dVar.f202763n)) && oy0.f.a(Integer.valueOf(this.f202764o), Integer.valueOf(dVar.f202764o)) && oy0.f.a(this.f202765p, dVar.f202765p) && oy0.f.a(Integer.valueOf(this.f202766q), Integer.valueOf(dVar.f202766q));
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new d();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f202767r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f202756d);
            }
            g gVar = this.f202757e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            String str = this.f202758f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            e eVar = this.f202759g;
            if (eVar != null && zArr[4]) {
                aVar.i(4, eVar.computeSize());
                this.f202759g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f202760h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f202761i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f202762m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f202763n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f202764o);
            }
            String str2 = this.f202765p;
            if (str2 != null && zArr[10]) {
                aVar.j(10, str2);
            }
            if (zArr[11]) {
                aVar.e(11, this.f202766q);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f202756d) : 0;
            g gVar2 = this.f202757e;
            if (gVar2 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar2);
            }
            String str3 = this.f202758f;
            if (str3 != null && zArr[3]) {
                iE += gl5.a.j(3, str3);
            }
            e eVar2 = this.f202759g;
            if (eVar2 != null && zArr[4]) {
                iE += gl5.a.i(4, eVar2.computeSize());
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f202760h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f202761i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f202762m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f202763n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f202764o);
            }
            String str4 = this.f202765p;
            if (str4 != null && zArr[10]) {
                iE += gl5.a.j(10, str4);
            }
            return zArr[11] ? iE + gl5.a.e(11, this.f202766q) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f202756d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f202757e = aVar3.d(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f202758f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e eVar3 = new e();
                    if (bArr != null && bArr.length > 0) {
                        eVar3.parseFrom(bArr);
                    }
                    this.f202759g = eVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f202760h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f202761i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f202762m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f202763n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f202764o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f202765p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f202766q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public f parseFrom(byte[] bArr) {
        return (d) super.parseFrom(bArr);
    }
}
