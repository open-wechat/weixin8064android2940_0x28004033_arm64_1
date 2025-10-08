package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gg extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public String f240342e;

    /* renamed from: f, reason: collision with root package name */
    public String f240343f;

    /* renamed from: g, reason: collision with root package name */
    public String f240344g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f240345h;

    /* renamed from: i, reason: collision with root package name */
    public String f240346i;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f240341d = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f240347m = new boolean[7];

    static {
        new gg();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gg parseFrom(byte[] bArr) {
        return (gg) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gg)) {
            return false;
        }
        gg ggVar = (gg) fVar;
        return oy0.f.a(this.f240341d, ggVar.f240341d) && oy0.f.a(this.f240342e, ggVar.f240342e) && oy0.f.a(this.f240343f, ggVar.f240343f) && oy0.f.a(this.f240344g, ggVar.f240344g) && oy0.f.a(Boolean.valueOf(this.f240345h), Boolean.valueOf(ggVar.f240345h)) && oy0.f.a(this.f240346i, ggVar.f240346i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240341d;
        boolean[] zArr = this.f240347m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f240342e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f240343f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f240344g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.a(5, this.f240345h);
            }
            String str4 = this.f240346i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str5 = this.f240342e;
            if (str5 != null && zArr[2]) {
                iG += gl5.a.j(2, str5);
            }
            String str6 = this.f240343f;
            if (str6 != null && zArr[3]) {
                iG += gl5.a.j(3, str6);
            }
            String str7 = this.f240344g;
            if (str7 != null && zArr[4]) {
                iG += gl5.a.j(4, str7);
            }
            if (zArr[5]) {
                iG += gl5.a.a(5, this.f240345h);
            }
            String str8 = this.f240346i;
            return (str8 == null || !zArr[6]) ? iG : iG + gl5.a.j(6, str8);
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    hg hgVar = new hg();
                    if (bArr != null && bArr.length > 0) {
                        hgVar.parseFrom(bArr);
                    }
                    linkedList.add(hgVar);
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f240342e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240343f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240344g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240345h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240346i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
