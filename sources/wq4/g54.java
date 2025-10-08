package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f399632d;

    /* renamed from: e */
    public final LinkedList f399633e = new LinkedList();

    /* renamed from: f */
    public int f399634f;

    /* renamed from: g */
    public String f399635g;

    /* renamed from: h */
    public String f399636h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g54)) {
            return false;
        }
        g54 g54Var = (g54) fVar;
        return oy0.f.a(Integer.valueOf(this.f399632d), Integer.valueOf(g54Var.f399632d)) && oy0.f.a(this.f399633e, g54Var.f399633e) && oy0.f.a(Integer.valueOf(this.f399634f), Integer.valueOf(g54Var.f399634f)) && oy0.f.a(this.f399635g, g54Var.f399635g) && oy0.f.a(this.f399636h, g54Var.f399636h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399633e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399632d);
            aVar.g(2, 1, linkedList);
            aVar.e(3, this.f399634f);
            String str = this.f399635g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f399636h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399632d) + 0 + gl5.a.g(2, 1, linkedList) + gl5.a.e(3, this.f399634f);
            String str3 = this.f399635g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            String str4 = this.f399636h;
            return str4 != null ? iE + gl5.a.j(5, str4) : iE;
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
        g54 g54Var = (g54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            g54Var.f399632d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            g54Var.f399633e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            g54Var.f399634f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            g54Var.f399635g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        g54Var.f399636h = aVar3.k(iIntValue);
        return 0;
    }
}
