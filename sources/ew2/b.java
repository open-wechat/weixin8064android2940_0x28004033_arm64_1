package ew2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f224362d;

    /* renamed from: e, reason: collision with root package name */
    public String f224363e;

    /* renamed from: f, reason: collision with root package name */
    public String f224364f;

    /* renamed from: g, reason: collision with root package name */
    public int f224365g;

    /* renamed from: h, reason: collision with root package name */
    public String f224366h;

    /* renamed from: i, reason: collision with root package name */
    public l f224367i;

    /* renamed from: m, reason: collision with root package name */
    public int f224368m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f224362d, bVar.f224362d) && oy0.f.a(this.f224363e, bVar.f224363e) && oy0.f.a(this.f224364f, bVar.f224364f) && oy0.f.a(Integer.valueOf(this.f224365g), Integer.valueOf(bVar.f224365g)) && oy0.f.a(this.f224366h, bVar.f224366h) && oy0.f.a(this.f224367i, bVar.f224367i) && oy0.f.a(Integer.valueOf(this.f224368m), Integer.valueOf(bVar.f224368m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f224362d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f224363e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f224364f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f224365g);
            String str4 = this.f224366h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            l lVar = this.f224367i;
            if (lVar != null) {
                aVar.i(6, lVar.computeSize());
                this.f224367i.writeFields(aVar);
            }
            aVar.e(7, this.f224368m);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f224362d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f224363e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f224364f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iE = iJ + gl5.a.e(4, this.f224365g);
            String str8 = this.f224366h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            l lVar2 = this.f224367i;
            if (lVar2 != null) {
                iE += gl5.a.i(6, lVar2.computeSize());
            }
            return iE + gl5.a.e(7, this.f224368m);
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bVar.f224362d = aVar3.k(iIntValue);
                return 0;
            case 2:
                bVar.f224363e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bVar.f224364f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bVar.f224365g = aVar3.g(iIntValue);
                return 0;
            case 5:
                bVar.f224366h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    l lVar3 = new l();
                    if (bArr != null && bArr.length > 0) {
                        lVar3.parseFrom(bArr);
                    }
                    bVar.f224367i = lVar3;
                }
                return 0;
            case 7:
                bVar.f224368m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
