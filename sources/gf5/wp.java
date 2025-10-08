package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class wp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f245865d;

    /* renamed from: e, reason: collision with root package name */
    public int f245866e;

    /* renamed from: f, reason: collision with root package name */
    public String f245867f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f245868g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f245869h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f245870i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f245871m = new boolean[7];

    static {
        new wp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wp parseFrom(byte[] bArr) {
        return (wp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wp)) {
            return false;
        }
        wp wpVar = (wp) fVar;
        return oy0.f.a(Long.valueOf(this.f245865d), Long.valueOf(wpVar.f245865d)) && oy0.f.a(Integer.valueOf(this.f245866e), Integer.valueOf(wpVar.f245866e)) && oy0.f.a(this.f245867f, wpVar.f245867f) && oy0.f.a(this.f245868g, wpVar.f245868g) && oy0.f.a(this.f245869h, wpVar.f245869h) && oy0.f.a(this.f245870i, wpVar.f245870i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245870i;
        LinkedList linkedList2 = this.f245869h;
        LinkedList linkedList3 = this.f245868g;
        boolean[] zArr = this.f245871m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f245865d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245866e);
            }
            String str = this.f245867f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            aVar.g(4, 1, linkedList3);
            aVar.g(5, 8, linkedList2);
            aVar.g(6, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f245865d) : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f245866e);
            }
            String str2 = this.f245867f;
            if (str2 != null && zArr[3]) {
                iH += gl5.a.j(3, str2);
            }
            return iH + gl5.a.g(4, 1, linkedList3) + gl5.a.g(5, 8, linkedList2) + gl5.a.g(6, 1, linkedList);
        }
        if (i16 == 2) {
            linkedList3.clear();
            linkedList2.clear();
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
                this.f245865d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245866e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245867f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                linkedList3.add(aVar3.k(iIntValue));
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    gp gpVar = new gp();
                    if (bArr != null && bArr.length > 0) {
                        gpVar.parseFrom(bArr);
                    }
                    linkedList2.add(gpVar);
                }
                zArr[5] = true;
                return 0;
            case 6:
                linkedList.add(aVar3.k(iIntValue));
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
