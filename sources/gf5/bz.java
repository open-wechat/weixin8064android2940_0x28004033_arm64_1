package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public w20 f238711d;

    /* renamed from: e, reason: collision with root package name */
    public String f238712e;

    /* renamed from: f, reason: collision with root package name */
    public az f238713f;

    /* renamed from: g, reason: collision with root package name */
    public String f238714g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f238715h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238716i = new boolean[7];

    static {
        new bz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bz parseFrom(byte[] bArr) {
        return (bz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bz)) {
            return false;
        }
        bz bzVar = (bz) fVar;
        return oy0.f.a(this.f238711d, bzVar.f238711d) && oy0.f.a(this.f238712e, bzVar.f238712e) && oy0.f.a(this.f238713f, bzVar.f238713f) && oy0.f.a(this.f238714g, bzVar.f238714g) && oy0.f.a(this.f238715h, bzVar.f238715h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238715h;
        boolean[] zArr = this.f238716i;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            w20 w20Var = this.f238711d;
            if (w20Var != null && zArr[2]) {
                aVar.i(2, w20Var.computeSize());
                this.f238711d.writeFields(aVar);
            }
            String str = this.f238712e;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            az azVar = this.f238713f;
            if (azVar != null && zArr[4]) {
                aVar.i(4, azVar.computeSize());
                this.f238713f.writeFields(aVar);
            }
            String str2 = this.f238714g;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            aVar.g(6, 2, linkedList);
            return 0;
        }
        if (i16 == 1) {
            w20 w20Var2 = this.f238711d;
            if (w20Var2 != null && zArr[2]) {
                iJ = 0 + gl5.a.i(2, w20Var2.computeSize());
            }
            String str3 = this.f238712e;
            if (str3 != null && zArr[3]) {
                iJ += gl5.a.j(3, str3);
            }
            az azVar2 = this.f238713f;
            if (azVar2 != null && zArr[4]) {
                iJ += gl5.a.i(4, azVar2.computeSize());
            }
            String str4 = this.f238714g;
            if (str4 != null && zArr[5]) {
                iJ += gl5.a.j(5, str4);
            }
            return iJ + gl5.a.g(6, 2, linkedList);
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
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                w20 w20Var3 = new w20();
                if (bArr != null && bArr.length > 0) {
                    w20Var3.parseFrom(bArr);
                }
                this.f238711d = w20Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238712e = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue == 5) {
                this.f238714g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            }
            if (iIntValue != 6) {
                return -1;
            }
            linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
            zArr[6] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            az azVar3 = new az();
            if (bArr2 != null && bArr2.length > 0) {
                azVar3.parseFrom(bArr2);
            }
            this.f238713f = azVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
