package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public yy6 f398034d;

    /* renamed from: e */
    public long f398035e;

    /* renamed from: f */
    public long f398036f;

    /* renamed from: g */
    public String f398037g;

    /* renamed from: h */
    public long f398038h;

    /* renamed from: i */
    public long f398039i;

    /* renamed from: m */
    public long f398040m;

    /* renamed from: n */
    public long f398041n;

    /* renamed from: o */
    public final LinkedList f398042o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e86)) {
            return false;
        }
        e86 e86Var = (e86) fVar;
        return oy0.f.a(this.f398034d, e86Var.f398034d) && oy0.f.a(Long.valueOf(this.f398035e), Long.valueOf(e86Var.f398035e)) && oy0.f.a(Long.valueOf(this.f398036f), Long.valueOf(e86Var.f398036f)) && oy0.f.a(this.f398037g, e86Var.f398037g) && oy0.f.a(Long.valueOf(this.f398038h), Long.valueOf(e86Var.f398038h)) && oy0.f.a(Long.valueOf(this.f398039i), Long.valueOf(e86Var.f398039i)) && oy0.f.a(Long.valueOf(this.f398040m), Long.valueOf(e86Var.f398040m)) && oy0.f.a(Long.valueOf(this.f398041n), Long.valueOf(e86Var.f398041n)) && oy0.f.a(this.f398042o, e86Var.f398042o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398042o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            yy6 yy6Var = this.f398034d;
            if (yy6Var != null) {
                aVar.i(1, yy6Var.computeSize());
                this.f398034d.writeFields(aVar);
            }
            aVar.h(2, this.f398035e);
            aVar.h(3, this.f398036f);
            String str = this.f398037g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.h(5, this.f398038h);
            aVar.h(6, this.f398039i);
            aVar.h(7, this.f398040m);
            aVar.h(8, this.f398041n);
            aVar.g(9, 6, linkedList);
            return 0;
        }
        if (i16 == 1) {
            yy6 yy6Var2 = this.f398034d;
            int i17 = (yy6Var2 != null ? 0 + gl5.a.i(1, yy6Var2.computeSize()) : 0) + gl5.a.h(2, this.f398035e) + gl5.a.h(3, this.f398036f);
            String str2 = this.f398037g;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.h(5, this.f398038h) + gl5.a.h(6, this.f398039i) + gl5.a.h(7, this.f398040m) + gl5.a.h(8, this.f398041n) + gl5.a.g(9, 6, linkedList);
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
        e86 e86Var = (e86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    yy6 yy6Var3 = new yy6();
                    if (bArr2 != null && bArr2.length > 0) {
                        yy6Var3.parseFrom(bArr2);
                    }
                    e86Var.f398034d = yy6Var3;
                }
                return 0;
            case 2:
                e86Var.f398035e = aVar3.i(iIntValue);
                return 0;
            case 3:
                e86Var.f398036f = aVar3.i(iIntValue);
                return 0;
            case 4:
                e86Var.f398037g = aVar3.k(iIntValue);
                return 0;
            case 5:
                e86Var.f398038h = aVar3.i(iIntValue);
                return 0;
            case 6:
                e86Var.f398039i = aVar3.i(iIntValue);
                return 0;
            case 7:
                e86Var.f398040m = aVar3.i(iIntValue);
                return 0;
            case 8:
                e86Var.f398041n = aVar3.i(iIntValue);
                return 0;
            case 9:
                e86Var.f398042o.add(aVar3.d(iIntValue));
                return 0;
            default:
                return -1;
        }
    }
}
