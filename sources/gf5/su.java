package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class su extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public tu f244398d;

    /* renamed from: e */
    public long f244399e;

    /* renamed from: f */
    public float f244400f;

    /* renamed from: g */
    public boolean f244401g;

    /* renamed from: h */
    public String f244402h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f244403i;

    /* renamed from: m */
    public ru f244404m;

    /* renamed from: n */
    public LinkedList f244405n = new LinkedList();

    /* renamed from: o */
    public final boolean[] f244406o = new boolean[9];

    static {
        new su();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public su parseFrom(byte[] bArr) {
        return (su) super.parseFrom(bArr);
    }

    public su c(tu tuVar) {
        this.f244398d = tuVar;
        this.f244406o[1] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof su)) {
            return false;
        }
        su suVar = (su) fVar;
        return oy0.f.a(this.f244398d, suVar.f244398d) && oy0.f.a(Long.valueOf(this.f244399e), Long.valueOf(suVar.f244399e)) && oy0.f.a(Float.valueOf(this.f244400f), Float.valueOf(suVar.f244400f)) && oy0.f.a(Boolean.valueOf(this.f244401g), Boolean.valueOf(suVar.f244401g)) && oy0.f.a(this.f244402h, suVar.f244402h) && oy0.f.a(this.f244403i, suVar.f244403i) && oy0.f.a(this.f244404m, suVar.f244404m) && oy0.f.a(this.f244405n, suVar.f244405n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new su();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        tu tuVar;
        int i17 = 0;
        boolean[] zArr = this.f244406o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            tu tuVar2 = this.f244398d;
            if (tuVar2 != null && zArr[1]) {
                aVar.e(1, tuVar2.f244787d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f244399e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f244400f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f244401g);
            }
            String str = this.f244402h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f244403i;
            if (gVar != null && zArr[6]) {
                aVar.b(6, gVar);
            }
            ru ruVar = this.f244404m;
            if (ruVar != null && zArr[7]) {
                aVar.i(7, ruVar.computeSize());
                this.f244404m.writeFields(aVar);
            }
            aVar.g(8, 8, this.f244405n);
            return 0;
        }
        if (i16 == 1) {
            tu tuVar3 = this.f244398d;
            if (tuVar3 != null && zArr[1]) {
                i17 = 0 + gl5.a.e(1, tuVar3.f244787d);
            }
            if (zArr[2]) {
                i17 += gl5.a.h(2, this.f244399e);
            }
            if (zArr[3]) {
                i17 += gl5.a.d(3, this.f244400f);
            }
            if (zArr[4]) {
                i17 += gl5.a.a(4, this.f244401g);
            }
            String str2 = this.f244402h;
            if (str2 != null && zArr[5]) {
                i17 += gl5.a.j(5, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f244403i;
            if (gVar2 != null && zArr[6]) {
                i17 += gl5.a.b(6, gVar2);
            }
            ru ruVar2 = this.f244404m;
            if (ruVar2 != null && zArr[7]) {
                i17 += gl5.a.i(7, ruVar2.computeSize());
            }
            return i17 + gl5.a.g(8, 8, this.f244405n);
        }
        if (i16 == 2) {
            this.f244405n.clear();
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                switch (aVar3.g(iIntValue)) {
                    case 0:
                        tuVar = tu.nullType;
                        break;
                    case 1:
                        tuVar = tu.intType;
                        break;
                    case 2:
                        tuVar = tu.floatType;
                        break;
                    case 3:
                        tuVar = tu.boolType;
                        break;
                    case 4:
                        tuVar = tu.stringType;
                        break;
                    case 5:
                        tuVar = tu.bytesType;
                        break;
                    case 6:
                        tuVar = tu.mapType;
                        break;
                    case 7:
                        tuVar = tu.listType;
                        break;
                    default:
                        tuVar = null;
                        break;
                }
                this.f244398d = tuVar;
                zArr[1] = true;
                return 0;
            case 2:
                this.f244399e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244400f = aVar3.f(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244401g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244402h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244403i = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    ru ruVar3 = new ru();
                    if (bArr != null && bArr.length > 0) {
                        ruVar3.parseFrom(bArr);
                    }
                    this.f244404m = ruVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    su suVar = new su();
                    if (bArr2 != null && bArr2.length > 0) {
                        suVar.parseFrom(bArr2);
                    }
                    this.f244405n.add(suVar);
                }
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
