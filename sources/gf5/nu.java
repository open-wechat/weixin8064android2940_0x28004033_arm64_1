package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nu extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242827d;

    /* renamed from: e, reason: collision with root package name */
    public String f242828e;

    /* renamed from: f, reason: collision with root package name */
    public e f242829f;

    /* renamed from: g, reason: collision with root package name */
    public mt f242830g;

    /* renamed from: h, reason: collision with root package name */
    public lt f242831h;

    /* renamed from: i, reason: collision with root package name */
    public lt f242832i;

    /* renamed from: m, reason: collision with root package name */
    public int f242833m;

    /* renamed from: n, reason: collision with root package name */
    public cd f242834n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f242835o = new boolean[22];

    static {
        new nu();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public nu parseFrom(byte[] bArr) {
        return (nu) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nu)) {
            return false;
        }
        nu nuVar = (nu) fVar;
        return oy0.f.a(Integer.valueOf(this.f242827d), Integer.valueOf(nuVar.f242827d)) && oy0.f.a(this.f242828e, nuVar.f242828e) && oy0.f.a(this.f242829f, nuVar.f242829f) && oy0.f.a(this.f242830g, nuVar.f242830g) && oy0.f.a(this.f242831h, nuVar.f242831h) && oy0.f.a(this.f242832i, nuVar.f242832i) && oy0.f.a(Integer.valueOf(this.f242833m), Integer.valueOf(nuVar.f242833m)) && oy0.f.a(this.f242834n, nuVar.f242834n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new nu();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242835o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242827d);
            }
            String str = this.f242828e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            e eVar = this.f242829f;
            if (eVar != null && zArr[3]) {
                aVar.e(3, eVar.f239455d);
            }
            mt mtVar = this.f242830g;
            if (mtVar != null && zArr[4]) {
                aVar.e(4, mtVar.f242528d);
            }
            lt ltVar = this.f242831h;
            if (ltVar != null && zArr[5]) {
                aVar.i(5, ltVar.computeSize());
                this.f242831h.writeFields(aVar);
            }
            lt ltVar2 = this.f242832i;
            if (ltVar2 != null && zArr[6]) {
                aVar.i(6, ltVar2.computeSize());
                this.f242832i.writeFields(aVar);
            }
            if (zArr[20]) {
                aVar.e(20, this.f242833m);
            }
            cd cdVar = this.f242834n;
            if (cdVar != null && zArr[21]) {
                aVar.i(21, cdVar.computeSize());
                this.f242834n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242827d) : 0;
            String str2 = this.f242828e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            e eVar2 = this.f242829f;
            if (eVar2 != null && zArr[3]) {
                iE += gl5.a.e(3, eVar2.f239455d);
            }
            mt mtVar2 = this.f242830g;
            if (mtVar2 != null && zArr[4]) {
                iE += gl5.a.e(4, mtVar2.f242528d);
            }
            lt ltVar3 = this.f242831h;
            if (ltVar3 != null && zArr[5]) {
                iE += gl5.a.i(5, ltVar3.computeSize());
            }
            lt ltVar4 = this.f242832i;
            if (ltVar4 != null && zArr[6]) {
                iE += gl5.a.i(6, ltVar4.computeSize());
            }
            if (zArr[20]) {
                iE += gl5.a.e(20, this.f242833m);
            }
            cd cdVar2 = this.f242834n;
            return (cdVar2 == null || !zArr[21]) ? iE : iE + gl5.a.i(21, cdVar2.computeSize());
        }
        if (i16 == 2) {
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
        if (iIntValue == 20) {
            this.f242833m = aVar3.g(iIntValue);
            zArr[20] = true;
            return 0;
        }
        if (iIntValue == 21) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                cd cdVar3 = new cd();
                if (bArr != null && bArr.length > 0) {
                    cdVar3.parseFrom(bArr);
                }
                this.f242834n = cdVar3;
            }
            zArr[21] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f242827d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242828e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                int iG = aVar3.g(iIntValue);
                this.f242829f = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? null : e.ADD_PRODUCT_SHOP_BAG_TYPE_SALE_OUT : e.ADD_PRODUCT_SHOP_BAG_TYPE_SELECT_SKU_PAGE : e.ADD_PRODUCT_SHOP_BAG_TYPE_DIRECT : e.ADD_PRODUCT_SHOP_BAG_TYPE_DISABLE;
                zArr[3] = true;
                return 0;
            case 4:
                this.f242830g = mt.a(aVar3.g(iIntValue));
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    lt ltVar5 = new lt();
                    if (bArr2 != null && bArr2.length > 0) {
                        ltVar5.parseFrom(bArr2);
                    }
                    this.f242831h = ltVar5;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    lt ltVar6 = new lt();
                    if (bArr3 != null && bArr3.length > 0) {
                        ltVar6.parseFrom(bArr3);
                    }
                    this.f242832i = ltVar6;
                }
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
