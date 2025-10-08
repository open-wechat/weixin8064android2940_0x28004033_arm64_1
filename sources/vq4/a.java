package vq4;

import com.tencent.mm.protobuf.f;

/* loaded from: classes7.dex */
public class a extends f {

    /* renamed from: d */
    public int f385519d;

    /* renamed from: e */
    public int f385520e;

    /* renamed from: f */
    public String f385521f;

    /* renamed from: g */
    public String f385522g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(Integer.valueOf(this.f385519d), Integer.valueOf(aVar.f385519d)) && oy0.f.a(Integer.valueOf(this.f385520e), Integer.valueOf(aVar.f385520e)) && oy0.f.a(this.f385521f, aVar.f385521f) && oy0.f.a(this.f385522g, aVar.f385522g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f385519d);
            aVar.e(2, this.f385520e);
            String str = this.f385521f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f385522g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f385519d) + 0 + gl5.a.e(2, this.f385520e);
            String str3 = this.f385521f;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.f385522g;
            return str4 != null ? iE + gl5.a.j(4, str4) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            aVar4.f385519d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            aVar4.f385520e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            aVar4.f385521f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        aVar4.f385522g = aVar3.k(iIntValue);
        return 0;
    }
}
