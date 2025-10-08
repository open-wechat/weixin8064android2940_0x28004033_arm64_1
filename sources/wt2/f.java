package wt2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes8.dex */
public class f extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f417191d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f417192e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f417193f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f417194g;

    /* renamed from: h, reason: collision with root package name */
    public int f417195h;

    /* renamed from: i, reason: collision with root package name */
    public String f417196i;

    /* renamed from: m, reason: collision with root package name */
    public int f417197m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(this.BaseResponse, fVar2.BaseResponse) && oy0.f.a(this.f417191d, fVar2.f417191d) && oy0.f.a(this.f417192e, fVar2.f417192e) && oy0.f.a(this.f417193f, fVar2.f417193f) && oy0.f.a(Integer.valueOf(this.f417194g), Integer.valueOf(fVar2.f417194g)) && oy0.f.a(Integer.valueOf(this.f417195h), Integer.valueOf(fVar2.f417195h)) && oy0.f.a(this.f417196i, fVar2.f417196i) && oy0.f.a(Integer.valueOf(this.f417197m), Integer.valueOf(fVar2.f417197m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f417193f;
        LinkedList linkedList2 = this.f417192e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f417191d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, linkedList2);
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f417194g);
            aVar.e(6, this.f417195h);
            String str2 = this.f417196i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f417197m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f417191d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iG = i17 + gl5.a.g(3, 1, linkedList2) + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f417194g) + gl5.a.e(6, this.f417195h);
            String str4 = this.f417196i;
            if (str4 != null) {
                iG += gl5.a.j(7, str4);
            }
            return iG + gl5.a.e(8, this.f417197m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    fVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                fVar.f417191d = aVar3.k(iIntValue);
                return 0;
            case 3:
                fVar.f417192e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    g gVar = new g();
                    if (bArr3 != null && bArr3.length > 0) {
                        gVar.parseFrom(bArr3);
                    }
                    fVar.f417193f.add(gVar);
                }
                return 0;
            case 5:
                fVar.f417194g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fVar.f417195h = aVar3.g(iIntValue);
                return 0;
            case 7:
                fVar.f417196i = aVar3.k(iIntValue);
                return 0;
            case 8:
                fVar.f417197m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
