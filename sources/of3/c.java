package of3;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f319313d;

    /* renamed from: f */
    public int f319315f;

    /* renamed from: g */
    public int f319316g;

    /* renamed from: h */
    public int f319317h;

    /* renamed from: m */
    public String f319319m;

    /* renamed from: n */
    public String f319320n;

    /* renamed from: r */
    public int f319324r;

    /* renamed from: s */
    public int f319325s;

    /* renamed from: u */
    public int f319327u;

    /* renamed from: w */
    public String f319329w;

    /* renamed from: x */
    public k f319330x;

    /* renamed from: e */
    public final LinkedList f319314e = new LinkedList();

    /* renamed from: i */
    public LinkedList f319318i = new LinkedList();

    /* renamed from: o */
    public final LinkedList f319321o = new LinkedList();

    /* renamed from: p */
    public final LinkedList f319322p = new LinkedList();

    /* renamed from: q */
    public final LinkedList f319323q = new LinkedList();

    /* renamed from: t */
    public LinkedList f319326t = new LinkedList();

    /* renamed from: v */
    public LinkedList f319328v = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f319313d, cVar.f319313d) && oy0.f.a(this.f319314e, cVar.f319314e) && oy0.f.a(Integer.valueOf(this.f319315f), Integer.valueOf(cVar.f319315f)) && oy0.f.a(Integer.valueOf(this.f319316g), Integer.valueOf(cVar.f319316g)) && oy0.f.a(Integer.valueOf(this.f319317h), Integer.valueOf(cVar.f319317h)) && oy0.f.a(this.f319318i, cVar.f319318i) && oy0.f.a(this.f319319m, cVar.f319319m) && oy0.f.a(this.f319320n, cVar.f319320n) && oy0.f.a(this.f319321o, cVar.f319321o) && oy0.f.a(this.f319322p, cVar.f319322p) && oy0.f.a(this.f319323q, cVar.f319323q) && oy0.f.a(Integer.valueOf(this.f319324r), Integer.valueOf(cVar.f319324r)) && oy0.f.a(Integer.valueOf(this.f319325s), Integer.valueOf(cVar.f319325s)) && oy0.f.a(this.f319326t, cVar.f319326t) && oy0.f.a(Integer.valueOf(this.f319327u), Integer.valueOf(cVar.f319327u)) && oy0.f.a(this.f319328v, cVar.f319328v) && oy0.f.a(this.f319329w, cVar.f319329w) && oy0.f.a(this.f319330x, cVar.f319330x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f319323q;
        LinkedList linkedList2 = this.f319322p;
        LinkedList linkedList3 = this.f319321o;
        LinkedList linkedList4 = this.f319314e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f319313d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList4);
            aVar.e(3, this.f319315f);
            aVar.e(4, this.f319316g);
            aVar.e(5, this.f319317h);
            aVar.g(6, 1, this.f319318i);
            String str2 = this.f319319m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f319320n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.g(9, 1, linkedList3);
            aVar.g(10, 8, linkedList2);
            aVar.g(11, 1, linkedList);
            aVar.e(12, this.f319324r);
            aVar.e(13, this.f319325s);
            aVar.g(14, 8, this.f319326t);
            aVar.e(15, this.f319327u);
            aVar.g(16, 8, this.f319328v);
            String str4 = this.f319329w;
            if (str4 != null) {
                aVar.j(17, str4);
            }
            k kVar = this.f319330x;
            if (kVar != null) {
                aVar.i(18, kVar.computeSize());
                this.f319330x.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f319313d;
            int iJ = (str5 != null ? gl5.a.j(1, str5) + 0 : 0) + gl5.a.g(2, 8, linkedList4) + gl5.a.e(3, this.f319315f) + gl5.a.e(4, this.f319316g) + gl5.a.e(5, this.f319317h) + gl5.a.g(6, 1, this.f319318i);
            String str6 = this.f319319m;
            if (str6 != null) {
                iJ += gl5.a.j(7, str6);
            }
            String str7 = this.f319320n;
            if (str7 != null) {
                iJ += gl5.a.j(8, str7);
            }
            int iG = iJ + gl5.a.g(9, 1, linkedList3) + gl5.a.g(10, 8, linkedList2) + gl5.a.g(11, 1, linkedList) + gl5.a.e(12, this.f319324r) + gl5.a.e(13, this.f319325s) + gl5.a.g(14, 8, this.f319326t) + gl5.a.e(15, this.f319327u) + gl5.a.g(16, 8, this.f319328v);
            String str8 = this.f319329w;
            if (str8 != null) {
                iG += gl5.a.j(17, str8);
            }
            k kVar2 = this.f319330x;
            return kVar2 != null ? iG + gl5.a.i(18, kVar2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList4.clear();
            this.f319318i.clear();
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
            this.f319326t.clear();
            this.f319328v.clear();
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cVar.f319313d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    d dVar = new d();
                    if (bArr2 != null && bArr2.length > 0) {
                        dVar.parseFrom(bArr2);
                    }
                    cVar.f319314e.add(dVar);
                }
                return 0;
            case 3:
                cVar.f319315f = aVar3.g(iIntValue);
                return 0;
            case 4:
                cVar.f319316g = aVar3.g(iIntValue);
                return 0;
            case 5:
                cVar.f319317h = aVar3.g(iIntValue);
                return 0;
            case 6:
                cVar.f319318i.add(aVar3.k(iIntValue));
                return 0;
            case 7:
                cVar.f319319m = aVar3.k(iIntValue);
                return 0;
            case 8:
                cVar.f319320n = aVar3.k(iIntValue);
                return 0;
            case 9:
                cVar.f319321o.add(aVar3.k(iIntValue));
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    b bVar = new b();
                    if (bArr3 != null && bArr3.length > 0) {
                        bVar.parseFrom(bArr3);
                    }
                    cVar.f319322p.add(bVar);
                }
                return 0;
            case 11:
                cVar.f319323q.add(aVar3.k(iIntValue));
                return 0;
            case 12:
                cVar.f319324r = aVar3.g(iIntValue);
                return 0;
            case 13:
                cVar.f319325s = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    m mVar = new m();
                    if (bArr4 != null && bArr4.length > 0) {
                        mVar.parseFrom(bArr4);
                    }
                    cVar.f319326t.add(mVar);
                }
                return 0;
            case 15:
                cVar.f319327u = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    a aVar4 = new a();
                    if (bArr5 != null && bArr5.length > 0) {
                        aVar4.parseFrom(bArr5);
                    }
                    cVar.f319328v.add(aVar4);
                }
                return 0;
            case 17:
                cVar.f319329w = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    k kVar3 = new k();
                    if (bArr6 != null && bArr6.length > 0) {
                        kVar3.parseFrom(bArr6);
                    }
                    cVar.f319330x = kVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
