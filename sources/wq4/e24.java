package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class e24 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f397854d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f397855e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public f24 f397856f;

    /* renamed from: g, reason: collision with root package name */
    public int f397857g;

    /* renamed from: h, reason: collision with root package name */
    public int f397858h;

    /* renamed from: i, reason: collision with root package name */
    public long f397859i;

    /* renamed from: m, reason: collision with root package name */
    public String f397860m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e24)) {
            return false;
        }
        e24 e24Var = (e24) fVar;
        return oy0.f.a(this.f397854d, e24Var.f397854d) && oy0.f.a(this.f397855e, e24Var.f397855e) && oy0.f.a(this.f397856f, e24Var.f397856f) && oy0.f.a(Integer.valueOf(this.f397857g), Integer.valueOf(e24Var.f397857g)) && oy0.f.a(Integer.valueOf(this.f397858h), Integer.valueOf(e24Var.f397858h)) && oy0.f.a(Long.valueOf(this.f397859i), Long.valueOf(e24Var.f397859i)) && oy0.f.a(this.f397860m, e24Var.f397860m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397855e;
        LinkedList linkedList2 = this.f397854d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            aVar.g(2, 8, linkedList);
            f24 f24Var = this.f397856f;
            if (f24Var != null) {
                aVar.i(3, f24Var.computeSize());
                this.f397856f.writeFields(aVar);
            }
            aVar.e(4, this.f397857g);
            aVar.e(5, this.f397858h);
            aVar.h(6, this.f397859i);
            String str = this.f397860m;
            if (str != null) {
                aVar.j(7, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList2) + 0 + gl5.a.g(2, 8, linkedList);
            f24 f24Var2 = this.f397856f;
            if (f24Var2 != null) {
                iG += gl5.a.i(3, f24Var2.computeSize());
            }
            int iE = iG + gl5.a.e(4, this.f397857g) + gl5.a.e(5, this.f397858h) + gl5.a.h(6, this.f397859i);
            String str2 = this.f397860m;
            return str2 != null ? iE + gl5.a.j(7, str2) : iE;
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
        e24 e24Var = (e24) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    f24 f24Var3 = new f24();
                    if (bArr2 != null && bArr2.length > 0) {
                        f24Var3.parseFrom(bArr2);
                    }
                    e24Var.f397854d.add(f24Var3);
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    f24 f24Var4 = new f24();
                    if (bArr3 != null && bArr3.length > 0) {
                        f24Var4.parseFrom(bArr3);
                    }
                    e24Var.f397855e.add(f24Var4);
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    f24 f24Var5 = new f24();
                    if (bArr4 != null && bArr4.length > 0) {
                        f24Var5.parseFrom(bArr4);
                    }
                    e24Var.f397856f = f24Var5;
                }
                return 0;
            case 4:
                e24Var.f397857g = aVar3.g(iIntValue);
                return 0;
            case 5:
                e24Var.f397858h = aVar3.g(iIntValue);
                return 0;
            case 6:
                e24Var.f397859i = aVar3.i(iIntValue);
                return 0;
            case 7:
                e24Var.f397860m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
