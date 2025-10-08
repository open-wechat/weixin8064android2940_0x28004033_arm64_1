package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class lf extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f241979e;

    /* renamed from: f, reason: collision with root package name */
    public String f241980f;

    /* renamed from: g, reason: collision with root package name */
    public String f241981g;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f241978d = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241982h = new boolean[5];

    static {
        new lf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public lf parseFrom(byte[] bArr) {
        return (lf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lf)) {
            return false;
        }
        lf lfVar = (lf) fVar;
        return oy0.f.a(this.f241978d, lfVar.f241978d) && oy0.f.a(Integer.valueOf(this.f241979e), Integer.valueOf(lfVar.f241979e)) && oy0.f.a(this.f241980f, lfVar.f241980f) && oy0.f.a(this.f241981g, lfVar.f241981g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new lf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241978d;
        boolean[] zArr = this.f241982h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 2, linkedList);
            if (zArr[2]) {
                aVar.e(2, this.f241979e);
            }
            String str = this.f241980f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f241981g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 2, linkedList) + 0;
            if (zArr[2]) {
                iG += gl5.a.e(2, this.f241979e);
            }
            String str3 = this.f241980f;
            if (str3 != null && zArr[3]) {
                iG += gl5.a.j(3, str3);
            }
            String str4 = this.f241981g;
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
            linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241979e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241980f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f241981g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
