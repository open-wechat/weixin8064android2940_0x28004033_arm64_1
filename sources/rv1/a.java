package rv1;

import com.tencent.mm.protobuf.f;

/* loaded from: classes8.dex */
public class a extends f {

    /* renamed from: d, reason: collision with root package name */
    public int f349730d;

    /* renamed from: e, reason: collision with root package name */
    public String f349731e;

    /* renamed from: f, reason: collision with root package name */
    public String f349732f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(Integer.valueOf(this.f349730d), Integer.valueOf(aVar.f349730d)) && oy0.f.a(this.f349731e, aVar.f349731e) && oy0.f.a(this.f349732f, aVar.f349732f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f349730d);
            String str = this.f349731e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f349732f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f349730d) + 0;
            String str3 = this.f349731e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f349732f;
            return str4 != null ? iE + gl5.a.j(3, str4) : iE;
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
            aVar4.f349730d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            aVar4.f349731e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        aVar4.f349732f = aVar3.k(iIntValue);
        return 0;
    }
}
