package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class lq6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f404326d;

    /* renamed from: e, reason: collision with root package name */
    public long f404327e;

    /* renamed from: f, reason: collision with root package name */
    public int f404328f;

    /* renamed from: g, reason: collision with root package name */
    public oh5 f404329g;

    /* renamed from: h, reason: collision with root package name */
    public oh5 f404330h;

    /* renamed from: i, reason: collision with root package name */
    public double f404331i;

    /* renamed from: m, reason: collision with root package name */
    public double f404332m;

    /* renamed from: n, reason: collision with root package name */
    public int f404333n;

    /* renamed from: o, reason: collision with root package name */
    public int f404334o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f404335p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lq6)) {
            return false;
        }
        lq6 lq6Var = (lq6) fVar;
        return oy0.f.a(this.BaseRequest, lq6Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f404326d), Long.valueOf(lq6Var.f404326d)) && oy0.f.a(Long.valueOf(this.f404327e), Long.valueOf(lq6Var.f404327e)) && oy0.f.a(Integer.valueOf(this.f404328f), Integer.valueOf(lq6Var.f404328f)) && oy0.f.a(this.f404329g, lq6Var.f404329g) && oy0.f.a(this.f404330h, lq6Var.f404330h) && oy0.f.a(Double.valueOf(this.f404331i), Double.valueOf(lq6Var.f404331i)) && oy0.f.a(Double.valueOf(this.f404332m), Double.valueOf(lq6Var.f404332m)) && oy0.f.a(Integer.valueOf(this.f404333n), Integer.valueOf(lq6Var.f404333n)) && oy0.f.a(Integer.valueOf(this.f404334o), Integer.valueOf(lq6Var.f404334o)) && oy0.f.a(this.f404335p, lq6Var.f404335p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404335p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.h(2, this.f404326d);
            aVar.h(3, this.f404327e);
            aVar.e(4, this.f404328f);
            oh5 oh5Var = this.f404329g;
            if (oh5Var != null) {
                aVar.i(5, oh5Var.computeSize());
                this.f404329g.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f404330h;
            if (oh5Var2 != null) {
                aVar.i(6, oh5Var2.computeSize());
                this.f404330h.writeFields(aVar);
            }
            aVar.c(7, this.f404331i);
            aVar.c(8, this.f404332m);
            aVar.e(9, this.f404333n);
            aVar.e(10, this.f404334o);
            aVar.g(11, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f404326d) + gl5.a.h(3, this.f404327e) + gl5.a.e(4, this.f404328f);
            oh5 oh5Var3 = this.f404329g;
            if (oh5Var3 != null) {
                i17 += gl5.a.i(5, oh5Var3.computeSize());
            }
            oh5 oh5Var4 = this.f404330h;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(6, oh5Var4.computeSize());
            }
            return i17 + gl5.a.c(7, this.f404331i) + gl5.a.c(8, this.f404332m) + gl5.a.e(9, this.f404333n) + gl5.a.e(10, this.f404334o) + gl5.a.g(11, 8, linkedList);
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
        lq6 lq6Var = (lq6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    lq6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                lq6Var.f404326d = aVar3.i(iIntValue);
                return 0;
            case 3:
                lq6Var.f404327e = aVar3.i(iIntValue);
                return 0;
            case 4:
                lq6Var.f404328f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var5 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var5.b(bArr3);
                    }
                    lq6Var.f404329g = oh5Var5;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var6 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var6.b(bArr4);
                    }
                    lq6Var.f404330h = oh5Var6;
                }
                return 0;
            case 7:
                lq6Var.f404331i = aVar3.e(iIntValue);
                return 0;
            case 8:
                lq6Var.f404332m = aVar3.e(iIntValue);
                return 0;
            case 9:
                lq6Var.f404333n = aVar3.g(iIntValue);
                return 0;
            case 10:
                lq6Var.f404334o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    tz5 tz5Var = new tz5();
                    if (bArr5 != null && bArr5.length > 0) {
                        tz5Var.parseFrom(bArr5);
                    }
                    lq6Var.f404335p.add(tz5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
