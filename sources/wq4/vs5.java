package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class vs5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412798d;

    /* renamed from: e, reason: collision with root package name */
    public long f412799e;

    /* renamed from: f, reason: collision with root package name */
    public String f412800f;

    /* renamed from: g, reason: collision with root package name */
    public String f412801g;

    /* renamed from: h, reason: collision with root package name */
    public String f412802h;

    /* renamed from: i, reason: collision with root package name */
    public String f412803i;

    /* renamed from: m, reason: collision with root package name */
    public ql6 f412804m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vs5)) {
            return false;
        }
        vs5 vs5Var = (vs5) fVar;
        return oy0.f.a(Integer.valueOf(this.f412798d), Integer.valueOf(vs5Var.f412798d)) && oy0.f.a(Long.valueOf(this.f412799e), Long.valueOf(vs5Var.f412799e)) && oy0.f.a(this.f412800f, vs5Var.f412800f) && oy0.f.a(this.f412801g, vs5Var.f412801g) && oy0.f.a(this.f412802h, vs5Var.f412802h) && oy0.f.a(this.f412803i, vs5Var.f412803i) && oy0.f.a(this.f412804m, vs5Var.f412804m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412798d);
            aVar.h(2, this.f412799e);
            String str = this.f412800f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f412801g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f412802h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f412803i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            ql6 ql6Var = this.f412804m;
            if (ql6Var != null) {
                aVar.i(7, ql6Var.computeSize());
                this.f412804m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412798d) + 0 + gl5.a.h(2, this.f412799e);
            String str5 = this.f412800f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f412801g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f412802h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f412803i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            ql6 ql6Var2 = this.f412804m;
            return ql6Var2 != null ? iE + gl5.a.i(7, ql6Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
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
        vs5 vs5Var = (vs5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vs5Var.f412798d = aVar3.g(iIntValue);
                return 0;
            case 2:
                vs5Var.f412799e = aVar3.i(iIntValue);
                return 0;
            case 3:
                vs5Var.f412800f = aVar3.k(iIntValue);
                return 0;
            case 4:
                vs5Var.f412801g = aVar3.k(iIntValue);
                return 0;
            case 5:
                vs5Var.f412802h = aVar3.k(iIntValue);
                return 0;
            case 6:
                vs5Var.f412803i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ql6 ql6Var3 = new ql6();
                    if (bArr != null && bArr.length > 0) {
                        ql6Var3.parseFrom(bArr);
                    }
                    vs5Var.f412804m = ql6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
