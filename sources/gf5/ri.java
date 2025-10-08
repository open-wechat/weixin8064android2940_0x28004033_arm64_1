package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ri extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244014d;

    /* renamed from: e, reason: collision with root package name */
    public String f244015e;

    /* renamed from: f, reason: collision with root package name */
    public zt f244016f;

    /* renamed from: g, reason: collision with root package name */
    public String f244017g;

    /* renamed from: h, reason: collision with root package name */
    public qi f244018h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f244019i = new boolean[6];

    static {
        new ri();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ri parseFrom(byte[] bArr) {
        return (ri) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ri)) {
            return false;
        }
        ri riVar = (ri) fVar;
        return oy0.f.a(Integer.valueOf(this.f244014d), Integer.valueOf(riVar.f244014d)) && oy0.f.a(this.f244015e, riVar.f244015e) && oy0.f.a(this.f244016f, riVar.f244016f) && oy0.f.a(this.f244017g, riVar.f244017g) && oy0.f.a(this.f244018h, riVar.f244018h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ri();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244019i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244014d);
            }
            String str = this.f244015e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            zt ztVar = this.f244016f;
            if (ztVar != null && zArr[3]) {
                aVar.i(3, ztVar.computeSize());
                this.f244016f.writeFields(aVar);
            }
            String str2 = this.f244017g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            qi qiVar = this.f244018h;
            if (qiVar != null && zArr[5]) {
                aVar.i(5, qiVar.computeSize());
                this.f244018h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244014d) : 0;
            String str3 = this.f244015e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            zt ztVar2 = this.f244016f;
            if (ztVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, ztVar2.computeSize());
            }
            String str4 = this.f244017g;
            if (str4 != null && zArr[4]) {
                iE += gl5.a.j(4, str4);
            }
            qi qiVar2 = this.f244018h;
            return (qiVar2 == null || !zArr[5]) ? iE : iE + gl5.a.i(5, qiVar2.computeSize());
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
            this.f244014d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244015e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                zt ztVar3 = new zt();
                if (bArr != null && bArr.length > 0) {
                    ztVar3.parseFrom(bArr);
                }
                this.f244016f = ztVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f244017g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            qi qiVar3 = new qi();
            if (bArr2 != null && bArr2.length > 0) {
                qiVar3.parseFrom(bArr2);
            }
            this.f244018h = qiVar3;
        }
        zArr[5] = true;
        return 0;
    }
}
