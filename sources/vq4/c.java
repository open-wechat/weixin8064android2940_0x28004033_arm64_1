package vq4;

import com.tencent.mm.protobuf.f;

/* loaded from: classes7.dex */
public class c extends f {

    /* renamed from: d, reason: collision with root package name */
    public String f385528d;

    /* renamed from: e, reason: collision with root package name */
    public String f385529e;

    /* renamed from: f, reason: collision with root package name */
    public String f385530f;

    /* renamed from: g, reason: collision with root package name */
    public int f385531g;

    /* renamed from: h, reason: collision with root package name */
    public String f385532h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f385528d, cVar.f385528d) && oy0.f.a(this.f385529e, cVar.f385529e) && oy0.f.a(this.f385530f, cVar.f385530f) && oy0.f.a(Integer.valueOf(this.f385531g), Integer.valueOf(cVar.f385531g)) && oy0.f.a(this.f385532h, cVar.f385532h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f385528d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f385529e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f385530f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f385531g);
            String str4 = this.f385532h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f385528d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f385529e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f385530f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iE = iJ + gl5.a.e(4, this.f385531g);
            String str8 = this.f385532h;
            return str8 != null ? iE + gl5.a.j(5, str8) : iE;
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cVar.f385528d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            cVar.f385529e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            cVar.f385530f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            cVar.f385531g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        cVar.f385532h = aVar3.k(iIntValue);
        return 0;
    }
}
