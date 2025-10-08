package fl5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public LinkedList f231569d = new LinkedList();

    /* renamed from: e */
    public int f231570e;

    /* renamed from: f */
    public String f231571f;

    /* renamed from: g */
    public int f231572g;

    /* renamed from: h */
    public a f231573h;

    /* renamed from: i */
    public String f231574i;

    /* renamed from: m */
    public int f231575m;

    /* renamed from: n */
    public int f231576n;

    /* renamed from: o */
    public f f231577o;

    /* renamed from: p */
    public String f231578p;

    /* renamed from: q */
    public b f231579q;

    /* renamed from: r */
    public d f231580r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f231569d, cVar.f231569d) && oy0.f.a(Integer.valueOf(this.f231570e), Integer.valueOf(cVar.f231570e)) && oy0.f.a(this.f231571f, cVar.f231571f) && oy0.f.a(Integer.valueOf(this.f231572g), Integer.valueOf(cVar.f231572g)) && oy0.f.a(this.f231573h, cVar.f231573h) && oy0.f.a(this.f231574i, cVar.f231574i) && oy0.f.a(Integer.valueOf(this.f231575m), Integer.valueOf(cVar.f231575m)) && oy0.f.a(Integer.valueOf(this.f231576n), Integer.valueOf(cVar.f231576n)) && oy0.f.a(this.f231577o, cVar.f231577o) && oy0.f.a(this.f231578p, cVar.f231578p) && oy0.f.a(this.f231579q, cVar.f231579q) && oy0.f.a(this.f231580r, cVar.f231580r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f231569d);
            aVar.e(2, this.f231570e);
            String str = this.f231571f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f231572g);
            a aVar2 = this.f231573h;
            if (aVar2 != null) {
                aVar.i(5, aVar2.computeSize());
                this.f231573h.writeFields(aVar);
            }
            String str2 = this.f231574i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f231575m);
            aVar.e(8, this.f231576n);
            f fVar = this.f231577o;
            if (fVar != null) {
                aVar.i(9, fVar.computeSize());
                this.f231577o.writeFields(aVar);
            }
            String str3 = this.f231578p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            b bVar = this.f231579q;
            if (bVar != null) {
                aVar.i(11, bVar.computeSize());
                this.f231579q.writeFields(aVar);
            }
            d dVar = this.f231580r;
            if (dVar != null) {
                aVar.i(12, dVar.computeSize());
                this.f231580r.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f231569d) + 0 + gl5.a.e(2, this.f231570e);
            String str4 = this.f231571f;
            if (str4 != null) {
                iG += gl5.a.j(3, str4);
            }
            int iE = iG + gl5.a.e(4, this.f231572g);
            a aVar3 = this.f231573h;
            if (aVar3 != null) {
                iE += gl5.a.i(5, aVar3.computeSize());
            }
            String str5 = this.f231574i;
            if (str5 != null) {
                iE += gl5.a.j(6, str5);
            }
            int iE2 = iE + gl5.a.e(7, this.f231575m) + gl5.a.e(8, this.f231576n);
            f fVar2 = this.f231577o;
            if (fVar2 != null) {
                iE2 += gl5.a.i(9, fVar2.computeSize());
            }
            String str6 = this.f231578p;
            if (str6 != null) {
                iE2 += gl5.a.j(10, str6);
            }
            b bVar2 = this.f231579q;
            if (bVar2 != null) {
                iE2 += gl5.a.i(11, bVar2.computeSize());
            }
            d dVar2 = this.f231580r;
            return dVar2 != null ? iE2 + gl5.a.i(12, dVar2.computeSize()) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f231569d.clear();
            hl5.a aVar4 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    i iVar = new i();
                    if (bArr2 != null && bArr2.length > 0) {
                        iVar.parseFrom(bArr2);
                    }
                    cVar.f231569d.add(iVar);
                }
                return 0;
            case 2:
                cVar.f231570e = aVar5.g(iIntValue);
                return 0;
            case 3:
                cVar.f231571f = aVar5.k(iIntValue);
                return 0;
            case 4:
                cVar.f231572g = aVar5.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    a aVar6 = new a();
                    if (bArr3 != null && bArr3.length > 0) {
                        aVar6.parseFrom(bArr3);
                    }
                    cVar.f231573h = aVar6;
                }
                return 0;
            case 6:
                cVar.f231574i = aVar5.k(iIntValue);
                return 0;
            case 7:
                cVar.f231575m = aVar5.g(iIntValue);
                return 0;
            case 8:
                cVar.f231576n = aVar5.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar5.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    f fVar3 = new f();
                    if (bArr4 != null && bArr4.length > 0) {
                        fVar3.parseFrom(bArr4);
                    }
                    cVar.f231577o = fVar3;
                }
                return 0;
            case 10:
                cVar.f231578p = aVar5.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar5.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    b bVar3 = new b();
                    if (bArr5 != null && bArr5.length > 0) {
                        bVar3.parseFrom(bArr5);
                    }
                    cVar.f231579q = bVar3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar5.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    d dVar3 = new d();
                    if (bArr6 != null && bArr6.length > 0) {
                        dVar3.parseFrom(bArr6);
                    }
                    cVar.f231580r = dVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
