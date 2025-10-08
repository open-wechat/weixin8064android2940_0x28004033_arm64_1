package fl5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public g f231562d;

    /* renamed from: e, reason: collision with root package name */
    public String f231563e;

    /* renamed from: f, reason: collision with root package name */
    public String f231564f;

    /* renamed from: g, reason: collision with root package name */
    public String f231565g;

    /* renamed from: h, reason: collision with root package name */
    public int f231566h;

    /* renamed from: i, reason: collision with root package name */
    public String f231567i;

    /* renamed from: m, reason: collision with root package name */
    public String f231568m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f231562d, bVar.f231562d) && oy0.f.a(this.f231563e, bVar.f231563e) && oy0.f.a(this.f231564f, bVar.f231564f) && oy0.f.a(this.f231565g, bVar.f231565g) && oy0.f.a(Integer.valueOf(this.f231566h), Integer.valueOf(bVar.f231566h)) && oy0.f.a(this.f231567i, bVar.f231567i) && oy0.f.a(this.f231568m, bVar.f231568m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g gVar = this.f231562d;
            if (gVar != null) {
                aVar.i(1, gVar.computeSize());
                this.f231562d.writeFields(aVar);
            }
            String str = this.f231563e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f231564f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f231565g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f231566h);
            String str4 = this.f231567i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f231568m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar2 = this.f231562d;
            int i17 = gVar2 != null ? 0 + gl5.a.i(1, gVar2.computeSize()) : 0;
            String str6 = this.f231563e;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f231564f;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f231565g;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            int iE = i17 + gl5.a.e(5, this.f231566h);
            String str9 = this.f231567i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f231568m;
            return str10 != null ? iE + gl5.a.j(7, str10) : iE;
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    g gVar3 = new g();
                    if (bArr != null && bArr.length > 0) {
                        gVar3.parseFrom(bArr);
                    }
                    bVar.f231562d = gVar3;
                }
                return 0;
            case 2:
                bVar.f231563e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bVar.f231564f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bVar.f231565g = aVar3.k(iIntValue);
                return 0;
            case 5:
                bVar.f231566h = aVar3.g(iIntValue);
                return 0;
            case 6:
                bVar.f231567i = aVar3.k(iIntValue);
                return 0;
            case 7:
                bVar.f231568m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
