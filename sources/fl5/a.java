package fl5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class a extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f231556d;

    /* renamed from: e, reason: collision with root package name */
    public String f231557e;

    /* renamed from: f, reason: collision with root package name */
    public int f231558f;

    /* renamed from: g, reason: collision with root package name */
    public String f231559g;

    /* renamed from: h, reason: collision with root package name */
    public g f231560h;

    /* renamed from: i, reason: collision with root package name */
    public String f231561i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f231556d, aVar.f231556d) && oy0.f.a(this.f231557e, aVar.f231557e) && oy0.f.a(Integer.valueOf(this.f231558f), Integer.valueOf(aVar.f231558f)) && oy0.f.a(this.f231559g, aVar.f231559g) && oy0.f.a(this.f231560h, aVar.f231560h) && oy0.f.a(this.f231561i, aVar.f231561i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f231556d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f231557e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f231558f);
            String str3 = this.f231559g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            g gVar = this.f231560h;
            if (gVar != null) {
                aVar.i(5, gVar.computeSize());
                this.f231560h.writeFields(aVar);
            }
            String str4 = this.f231561i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f231556d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f231557e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f231558f);
            String str7 = this.f231559g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            g gVar2 = this.f231560h;
            if (gVar2 != null) {
                iE += gl5.a.i(5, gVar2.computeSize());
            }
            String str8 = this.f231561i;
            return str8 != null ? iE + gl5.a.j(6, str8) : iE;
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                aVar4.f231556d = aVar3.k(iIntValue);
                return 0;
            case 2:
                aVar4.f231557e = aVar3.k(iIntValue);
                return 0;
            case 3:
                aVar4.f231558f = aVar3.g(iIntValue);
                return 0;
            case 4:
                aVar4.f231559g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    g gVar3 = new g();
                    if (bArr != null && bArr.length > 0) {
                        gVar3.parseFrom(bArr);
                    }
                    aVar4.f231560h = gVar3;
                }
                return 0;
            case 6:
                aVar4.f231561i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
