package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class bm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public LinkedList f395735d = new LinkedList();

    /* renamed from: e */
    public LinkedList f395736e = new LinkedList();

    /* renamed from: f */
    public LinkedList f395737f = new LinkedList();

    /* renamed from: g */
    public LinkedList f395738g = new LinkedList();

    /* renamed from: h */
    public LinkedList f395739h = new LinkedList();

    /* renamed from: i */
    public LinkedList f395740i = new LinkedList();

    /* renamed from: m */
    public LinkedList f395741m = new LinkedList();

    /* renamed from: n */
    public LinkedList f395742n = new LinkedList();

    /* renamed from: o */
    public String f395743o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bm6)) {
            return false;
        }
        bm6 bm6Var = (bm6) fVar;
        return oy0.f.a(this.f395735d, bm6Var.f395735d) && oy0.f.a(this.f395736e, bm6Var.f395736e) && oy0.f.a(this.f395737f, bm6Var.f395737f) && oy0.f.a(this.f395738g, bm6Var.f395738g) && oy0.f.a(this.f395739h, bm6Var.f395739h) && oy0.f.a(this.f395740i, bm6Var.f395740i) && oy0.f.a(this.f395741m, bm6Var.f395741m) && oy0.f.a(this.f395742n, bm6Var.f395742n) && oy0.f.a(this.f395743o, bm6Var.f395743o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 2, this.f395735d);
            aVar.g(2, 2, this.f395736e);
            aVar.g(3, 5, this.f395737f);
            aVar.g(4, 2, this.f395738g);
            aVar.g(5, 5, this.f395739h);
            aVar.g(6, 5, this.f395740i);
            aVar.g(7, 8, this.f395741m);
            aVar.g(8, 5, this.f395742n);
            String str = this.f395743o;
            if (str != null) {
                aVar.j(9, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 2, this.f395735d) + 0 + gl5.a.g(2, 2, this.f395736e) + gl5.a.g(3, 5, this.f395737f) + gl5.a.g(4, 2, this.f395738g) + gl5.a.g(5, 5, this.f395739h) + gl5.a.g(6, 5, this.f395740i) + gl5.a.g(7, 8, this.f395741m) + gl5.a.g(8, 5, this.f395742n);
            String str2 = this.f395743o;
            return str2 != null ? iG + gl5.a.j(9, str2) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f395735d.clear();
            this.f395736e.clear();
            this.f395737f.clear();
            this.f395738g.clear();
            this.f395739h.clear();
            this.f395740i.clear();
            this.f395741m.clear();
            this.f395742n.clear();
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
        bm6 bm6Var = (bm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bm6Var.f395735d.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 2:
                bm6Var.f395736e.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 3:
                bm6Var.f395737f.add(Float.valueOf(aVar3.f(iIntValue)));
                return 0;
            case 4:
                bm6Var.f395738g.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 5:
                bm6Var.f395739h.add(Float.valueOf(aVar3.f(iIntValue)));
                return 0;
            case 6:
                bm6Var.f395740i.add(Float.valueOf(aVar3.f(iIntValue)));
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ye0 ye0Var = new ye0();
                    if (bArr2 != null && bArr2.length > 0) {
                        ye0Var.parseFrom(bArr2);
                    }
                    bm6Var.f395741m.add(ye0Var);
                }
                return 0;
            case 8:
                bm6Var.f395742n.add(Float.valueOf(aVar3.f(iIntValue)));
                return 0;
            case 9:
                bm6Var.f395743o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
