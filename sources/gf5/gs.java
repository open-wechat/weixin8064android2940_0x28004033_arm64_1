package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public class gs extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240434d;

    /* renamed from: e, reason: collision with root package name */
    public long f240435e;

    /* renamed from: f, reason: collision with root package name */
    public long f240436f;

    /* renamed from: h, reason: collision with root package name */
    public int f240438h;

    /* renamed from: i, reason: collision with root package name */
    public int f240439i;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f240437g = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f240440m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayMap f240441n = new ArrayMap();

    static {
        new gs();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gs parseFrom(byte[] bArr) {
        return (gs) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gs)) {
            return false;
        }
        gs gsVar = (gs) fVar;
        return oy0.f.a(this.f240434d, gsVar.f240434d) && oy0.f.a(Long.valueOf(this.f240435e), Long.valueOf(gsVar.f240435e)) && oy0.f.a(Long.valueOf(this.f240436f), Long.valueOf(gsVar.f240436f)) && oy0.f.a(this.f240437g, gsVar.f240437g) && oy0.f.a(Integer.valueOf(this.f240438h), Integer.valueOf(gsVar.f240438h)) && oy0.f.a(Integer.valueOf(this.f240439i), Integer.valueOf(gsVar.f240439i)) && oy0.f.a(this.f240440m, gsVar.f240440m);
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f240441n.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gs();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240440m;
        LinkedList linkedList2 = this.f240437g;
        int iH = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.f240434d != null && hasFieldNumber(1)) {
                aVar.j(1, this.f240434d);
            }
            if (hasFieldNumber(2)) {
                aVar.h(2, this.f240435e);
            }
            if (hasFieldNumber(3)) {
                aVar.h(3, this.f240436f);
            }
            aVar.g(4, 8, linkedList2);
            if (hasFieldNumber(5)) {
                aVar.e(5, this.f240438h);
            }
            if (hasFieldNumber(6)) {
                aVar.e(6, this.f240439i);
            }
            aVar.g(100, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            if (this.f240434d != null && hasFieldNumber(1)) {
                iH = 0 + gl5.a.j(1, this.f240434d);
            }
            if (hasFieldNumber(2)) {
                iH += gl5.a.h(2, this.f240435e);
            }
            if (hasFieldNumber(3)) {
                iH += gl5.a.h(3, this.f240436f);
            }
            int iG = iH + gl5.a.g(4, 8, linkedList2);
            if (hasFieldNumber(5)) {
                iG += gl5.a.e(5, this.f240438h);
            }
            if (hasFieldNumber(6)) {
                iG += gl5.a.e(6, this.f240439i);
            }
            return iG + gl5.a.g(100, 8, linkedList);
        }
        if (i16 == 2) {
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
        ArrayMap arrayMap = this.f240441n;
        if (iIntValue == 100) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                is isVar = new is();
                if (bArr != null && bArr.length > 0) {
                    isVar.parseFrom(bArr);
                }
                linkedList.add(isVar);
            }
            arrayMap.put(100, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f240434d = aVar3.k(iIntValue);
                arrayMap.put(1, Boolean.TRUE);
                return 0;
            case 2:
                this.f240435e = aVar3.i(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                this.f240436f = aVar3.i(iIntValue);
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ks ksVar = new ks();
                    if (bArr2 != null && bArr2.length > 0) {
                        ksVar.parseFrom(bArr2);
                    }
                    linkedList2.add(ksVar);
                }
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                this.f240438h = aVar3.g(iIntValue);
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                this.f240439i = aVar3.g(iIntValue);
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            default:
                return -1;
        }
    }
}
