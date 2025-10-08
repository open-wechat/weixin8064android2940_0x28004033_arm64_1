package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class uf extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public tf f245036d;

    /* renamed from: e, reason: collision with root package name */
    public String f245037e;

    /* renamed from: f, reason: collision with root package name */
    public int f245038f;

    /* renamed from: g, reason: collision with root package name */
    public String f245039g;

    /* renamed from: h, reason: collision with root package name */
    public String f245040h;

    /* renamed from: i, reason: collision with root package name */
    public String f245041i;

    /* renamed from: m, reason: collision with root package name */
    public String f245042m;

    /* renamed from: n, reason: collision with root package name */
    public fi f245043n;

    /* renamed from: p, reason: collision with root package name */
    public int f245045p;

    /* renamed from: q, reason: collision with root package name */
    public int f245046q;

    /* renamed from: r, reason: collision with root package name */
    public qf f245047r;

    /* renamed from: s, reason: collision with root package name */
    public he f245048s;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f245044o = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f245049t = new boolean[14];

    static {
        new uf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public uf parseFrom(byte[] bArr) {
        return (uf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uf)) {
            return false;
        }
        uf ufVar = (uf) fVar;
        return oy0.f.a(this.f245036d, ufVar.f245036d) && oy0.f.a(this.f245037e, ufVar.f245037e) && oy0.f.a(Integer.valueOf(this.f245038f), Integer.valueOf(ufVar.f245038f)) && oy0.f.a(this.f245039g, ufVar.f245039g) && oy0.f.a(this.f245040h, ufVar.f245040h) && oy0.f.a(this.f245041i, ufVar.f245041i) && oy0.f.a(this.f245042m, ufVar.f245042m) && oy0.f.a(this.f245043n, ufVar.f245043n) && oy0.f.a(this.f245044o, ufVar.f245044o) && oy0.f.a(Integer.valueOf(this.f245045p), Integer.valueOf(ufVar.f245045p)) && oy0.f.a(Integer.valueOf(this.f245046q), Integer.valueOf(ufVar.f245046q)) && oy0.f.a(this.f245047r, ufVar.f245047r) && oy0.f.a(this.f245048s, ufVar.f245048s);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245044o;
        boolean[] zArr = this.f245049t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            tf tfVar = this.f245036d;
            if (tfVar != null && zArr[1]) {
                aVar.e(1, tfVar.f244678d);
            }
            String str = this.f245037e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245038f);
            }
            String str2 = this.f245039g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f245040h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f245041i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            String str5 = this.f245042m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            fi fiVar = this.f245043n;
            if (fiVar != null && zArr[8]) {
                aVar.i(8, fiVar.computeSize());
                this.f245043n.writeFields(aVar);
            }
            aVar.g(9, 8, linkedList);
            if (zArr[10]) {
                aVar.e(10, this.f245045p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f245046q);
            }
            qf qfVar = this.f245047r;
            if (qfVar != null && zArr[12]) {
                aVar.i(12, qfVar.computeSize());
                this.f245047r.writeFields(aVar);
            }
            he heVar = this.f245048s;
            if (heVar == null || !zArr[13]) {
                return 0;
            }
            aVar.i(13, heVar.computeSize());
            this.f245048s.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            tf tfVar2 = this.f245036d;
            int iE = (tfVar2 == null || !zArr[1]) ? 0 : 0 + gl5.a.e(1, tfVar2.f244678d);
            String str6 = this.f245037e;
            if (str6 != null && zArr[2]) {
                iE += gl5.a.j(2, str6);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f245038f);
            }
            String str7 = this.f245039g;
            if (str7 != null && zArr[4]) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f245040h;
            if (str8 != null && zArr[5]) {
                iE += gl5.a.j(5, str8);
            }
            String str9 = this.f245041i;
            if (str9 != null && zArr[6]) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f245042m;
            if (str10 != null && zArr[7]) {
                iE += gl5.a.j(7, str10);
            }
            fi fiVar2 = this.f245043n;
            if (fiVar2 != null && zArr[8]) {
                iE += gl5.a.i(8, fiVar2.computeSize());
            }
            int iG = iE + gl5.a.g(9, 8, linkedList);
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f245045p);
            }
            if (zArr[11]) {
                iG += gl5.a.e(11, this.f245046q);
            }
            qf qfVar2 = this.f245047r;
            if (qfVar2 != null && zArr[12]) {
                iG += gl5.a.i(12, qfVar2.computeSize());
            }
            he heVar2 = this.f245048s;
            return (heVar2 == null || !zArr[13]) ? iG : iG + gl5.a.i(13, heVar2.computeSize());
        }
        if (i16 == 2) {
            linkedList.clear();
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
                int iG2 = aVar3.g(iIntValue);
                this.f245036d = iG2 != 0 ? iG2 != 1 ? iG2 != 2 ? iG2 != 3 ? iG2 != 4 ? iG2 != 5 ? null : tf.NET_5G : tf.NET_4G : tf.NET_3G : tf.NET_2G : tf.NET_WIFI : tf.NET_NULL;
                zArr[1] = true;
                return 0;
            case 2:
                this.f245037e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245038f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245039g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245040h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245041i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245042m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    fi fiVar3 = new fi();
                    if (bArr != null && bArr.length > 0) {
                        fiVar3.parseFrom(bArr);
                    }
                    this.f245043n = fiVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    fi fiVar4 = new fi();
                    if (bArr2 != null && bArr2.length > 0) {
                        fiVar4.parseFrom(bArr2);
                    }
                    linkedList.add(fiVar4);
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f245045p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f245046q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    qf qfVar3 = new qf();
                    if (bArr3 != null && bArr3.length > 0) {
                        qfVar3.parseFrom(bArr3);
                    }
                    this.f245047r = qfVar3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    he heVar3 = new he();
                    if (bArr4 != null && bArr4.length > 0) {
                        heVar3.parseFrom(bArr4);
                    }
                    this.f245048s = heVar3;
                }
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
