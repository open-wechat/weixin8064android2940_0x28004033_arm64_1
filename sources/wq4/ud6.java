package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ud6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f411549d;

    /* renamed from: e, reason: collision with root package name */
    public double f411550e;

    /* renamed from: f, reason: collision with root package name */
    public String f411551f;

    /* renamed from: g, reason: collision with root package name */
    public jd6 f411552g;

    /* renamed from: h, reason: collision with root package name */
    public long f411553h;

    /* renamed from: i, reason: collision with root package name */
    public int f411554i;

    /* renamed from: m, reason: collision with root package name */
    public int f411555m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ud6)) {
            return false;
        }
        ud6 ud6Var = (ud6) fVar;
        return oy0.f.a(Long.valueOf(this.f411549d), Long.valueOf(ud6Var.f411549d)) && oy0.f.a(Double.valueOf(this.f411550e), Double.valueOf(ud6Var.f411550e)) && oy0.f.a(this.f411551f, ud6Var.f411551f) && oy0.f.a(this.f411552g, ud6Var.f411552g) && oy0.f.a(Long.valueOf(this.f411553h), Long.valueOf(ud6Var.f411553h)) && oy0.f.a(Integer.valueOf(this.f411554i), Integer.valueOf(ud6Var.f411554i)) && oy0.f.a(Integer.valueOf(this.f411555m), Integer.valueOf(ud6Var.f411555m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f411549d);
            aVar.c(2, this.f411550e);
            String str = this.f411551f;
            if (str != null) {
                aVar.j(3, str);
            }
            jd6 jd6Var = this.f411552g;
            if (jd6Var != null) {
                aVar.i(4, jd6Var.computeSize());
                this.f411552g.writeFields(aVar);
            }
            aVar.h(5, this.f411553h);
            aVar.e(6, this.f411554i);
            aVar.e(7, this.f411555m);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f411549d) + 0 + gl5.a.c(2, this.f411550e);
            String str2 = this.f411551f;
            if (str2 != null) {
                iH += gl5.a.j(3, str2);
            }
            jd6 jd6Var2 = this.f411552g;
            if (jd6Var2 != null) {
                iH += gl5.a.i(4, jd6Var2.computeSize());
            }
            return iH + gl5.a.h(5, this.f411553h) + gl5.a.e(6, this.f411554i) + gl5.a.e(7, this.f411555m);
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
        ud6 ud6Var = (ud6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ud6Var.f411549d = aVar3.i(iIntValue);
                return 0;
            case 2:
                ud6Var.f411550e = aVar3.e(iIntValue);
                return 0;
            case 3:
                ud6Var.f411551f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jd6 jd6Var3 = new jd6();
                    if (bArr != null && bArr.length > 0) {
                        jd6Var3.parseFrom(bArr);
                    }
                    ud6Var.f411552g = jd6Var3;
                }
                return 0;
            case 5:
                ud6Var.f411553h = aVar3.i(iIntValue);
                return 0;
            case 6:
                ud6Var.f411554i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ud6Var.f411555m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
