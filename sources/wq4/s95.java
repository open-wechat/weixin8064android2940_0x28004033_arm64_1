package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class s95 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f409733d;

    /* renamed from: e */
    public String f409734e;

    /* renamed from: f */
    public final LinkedList f409735f = new LinkedList();

    /* renamed from: g */
    public String f409736g;

    /* renamed from: h */
    public ll0 f409737h;

    /* renamed from: i */
    public long f409738i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s95)) {
            return false;
        }
        s95 s95Var = (s95) fVar;
        return oy0.f.a(this.f409733d, s95Var.f409733d) && oy0.f.a(this.f409734e, s95Var.f409734e) && oy0.f.a(this.f409735f, s95Var.f409735f) && oy0.f.a(this.f409736g, s95Var.f409736g) && oy0.f.a(this.f409737h, s95Var.f409737h) && oy0.f.a(Long.valueOf(this.f409738i), Long.valueOf(s95Var.f409738i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409735f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409733d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409734e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            String str3 = this.f409736g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            ll0 ll0Var = this.f409737h;
            if (ll0Var != null) {
                aVar.i(5, ll0Var.computeSize());
                this.f409737h.writeFields(aVar);
            }
            aVar.h(6, this.f409738i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f409733d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f409734e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList);
            String str6 = this.f409736g;
            if (str6 != null) {
                iG += gl5.a.j(4, str6);
            }
            ll0 ll0Var2 = this.f409737h;
            if (ll0Var2 != null) {
                iG += gl5.a.i(5, ll0Var2.computeSize());
            }
            return iG + gl5.a.h(6, this.f409738i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        s95 s95Var = (s95) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                s95Var.f409733d = aVar3.k(iIntValue);
                return 0;
            case 2:
                s95Var.f409734e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    zk0 zk0Var = new zk0();
                    if (bArr2 != null && bArr2.length > 0) {
                        zk0Var.parseFrom(bArr2);
                    }
                    s95Var.f409735f.add(zk0Var);
                }
                return 0;
            case 4:
                s95Var.f409736g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ll0 ll0Var3 = new ll0();
                    if (bArr3 != null && bArr3.length > 0) {
                        ll0Var3.parseFrom(bArr3);
                    }
                    s95Var.f409737h = ll0Var3;
                }
                return 0;
            case 6:
                s95Var.f409738i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
