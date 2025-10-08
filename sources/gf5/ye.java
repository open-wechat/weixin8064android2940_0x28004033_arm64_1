package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ye extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public xd f246378e;

    /* renamed from: f, reason: collision with root package name */
    public String f246379f;

    /* renamed from: g, reason: collision with root package name */
    public String f246380g;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f246377d = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246381h = new boolean[5];

    static {
        new ye();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ye parseFrom(byte[] bArr) {
        return (ye) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ye)) {
            return false;
        }
        ye yeVar = (ye) fVar;
        return oy0.f.a(this.f246377d, yeVar.f246377d) && oy0.f.a(this.f246378e, yeVar.f246378e) && oy0.f.a(this.f246379f, yeVar.f246379f) && oy0.f.a(this.f246380g, yeVar.f246380g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ye();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246377d;
        boolean[] zArr = this.f246381h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            xd xdVar = this.f246378e;
            if (xdVar != null && zArr[2]) {
                aVar.i(2, xdVar.computeSize());
                this.f246378e.writeFields(aVar);
            }
            String str = this.f246379f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f246380g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            xd xdVar2 = this.f246378e;
            if (xdVar2 != null && zArr[2]) {
                iG += gl5.a.i(2, xdVar2.computeSize());
            }
            String str3 = this.f246379f;
            if (str3 != null && zArr[3]) {
                iG += gl5.a.j(3, str3);
            }
            String str4 = this.f246380g;
            return (str4 == null || !zArr[4]) ? iG : iG + gl5.a.j(4, str4);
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
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ze zeVar = new ze();
                if (bArr != null && bArr.length > 0) {
                    zeVar.parseFrom(bArr);
                }
                linkedList.add(zeVar);
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f246379f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f246380g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            xd xdVar3 = new xd();
            if (bArr2 != null && bArr2.length > 0) {
                xdVar3.parseFrom(bArr2);
            }
            this.f246378e = xdVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
