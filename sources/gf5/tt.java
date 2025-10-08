package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tt extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244773d;

    /* renamed from: e, reason: collision with root package name */
    public String f244774e;

    /* renamed from: f, reason: collision with root package name */
    public int f244775f;

    /* renamed from: g, reason: collision with root package name */
    public gt f244776g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244777h = new boolean[5];

    static {
        new tt();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tt parseFrom(byte[] bArr) {
        return (tt) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tt)) {
            return false;
        }
        tt ttVar = (tt) fVar;
        return oy0.f.a(this.f244773d, ttVar.f244773d) && oy0.f.a(this.f244774e, ttVar.f244774e) && oy0.f.a(Integer.valueOf(this.f244775f), Integer.valueOf(ttVar.f244775f)) && oy0.f.a(this.f244776g, ttVar.f244776g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tt();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f244777h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244773d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244774e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244775f);
            }
            gt gtVar = this.f244776g;
            if (gtVar != null && zArr[4]) {
                aVar.i(4, gtVar.computeSize());
                this.f244776g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f244773d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f244774e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f244775f);
            }
            gt gtVar2 = this.f244776g;
            return (gtVar2 == null || !zArr[4]) ? iE : iE + gl5.a.i(4, gtVar2.computeSize());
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
        if (iIntValue == 1) {
            this.f244773d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244774e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244775f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            gt gtVar3 = new gt();
            if (bArr != null && bArr.length > 0) {
                gtVar3.parseFrom(bArr);
            }
            this.f244776g = gtVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
