package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class ya4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415048d;

    /* renamed from: e, reason: collision with root package name */
    public String f415049e;

    /* renamed from: f, reason: collision with root package name */
    public int f415050f;

    /* renamed from: g, reason: collision with root package name */
    public String f415051g;

    /* renamed from: h, reason: collision with root package name */
    public int f415052h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f415053i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ya4)) {
            return false;
        }
        ya4 ya4Var = (ya4) fVar;
        return oy0.f.a(Integer.valueOf(this.f415048d), Integer.valueOf(ya4Var.f415048d)) && oy0.f.a(this.f415049e, ya4Var.f415049e) && oy0.f.a(Integer.valueOf(this.f415050f), Integer.valueOf(ya4Var.f415050f)) && oy0.f.a(this.f415051g, ya4Var.f415051g) && oy0.f.a(Integer.valueOf(this.f415052h), Integer.valueOf(ya4Var.f415052h)) && oy0.f.a(this.f415053i, ya4Var.f415053i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415053i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415048d);
            String str = this.f415049e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f415050f);
            String str2 = this.f415051g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f415052h);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415048d) + 0;
            String str3 = this.f415049e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            int iE2 = iE + gl5.a.e(3, this.f415050f);
            String str4 = this.f415051g;
            if (str4 != null) {
                iE2 += gl5.a.j(4, str4);
            }
            return iE2 + gl5.a.e(5, this.f415052h) + gl5.a.g(6, 8, linkedList);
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
        ya4 ya4Var = (ya4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ya4Var.f415048d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ya4Var.f415049e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ya4Var.f415050f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ya4Var.f415051g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ya4Var.f415052h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    pb4 pb4Var = new pb4();
                    if (bArr2 != null && bArr2.length > 0) {
                        pb4Var.parseFrom(bArr2);
                    }
                    ya4Var.f415053i.add(pb4Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
