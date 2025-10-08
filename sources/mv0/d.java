package mv0;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class d extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f307177d;

    /* renamed from: e, reason: collision with root package name */
    public String f307178e;

    /* renamed from: f, reason: collision with root package name */
    public String f307179f;

    /* renamed from: g, reason: collision with root package name */
    public h0 f307180g;

    /* renamed from: h, reason: collision with root package name */
    public String f307181h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d)) {
            return false;
        }
        d dVar = (d) fVar;
        return oy0.f.a(this.f307177d, dVar.f307177d) && oy0.f.a(this.f307178e, dVar.f307178e) && oy0.f.a(this.f307179f, dVar.f307179f) && oy0.f.a(this.f307180g, dVar.f307180g) && oy0.f.a(this.f307181h, dVar.f307181h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f307177d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f307178e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f307179f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            h0 h0Var = this.f307180g;
            if (h0Var != null) {
                aVar.i(4, h0Var.computeSize());
                this.f307180g.writeFields(aVar);
            }
            String str4 = this.f307181h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f307177d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f307178e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f307179f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            h0 h0Var2 = this.f307180g;
            if (h0Var2 != null) {
                iJ += gl5.a.i(4, h0Var2.computeSize());
            }
            String str8 = this.f307181h;
            return str8 != null ? iJ + gl5.a.j(5, str8) : iJ;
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
        d dVar = (d) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dVar.f307177d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dVar.f307178e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            dVar.f307179f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            dVar.f307181h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            h0 h0Var3 = new h0();
            if (bArr != null && bArr.length > 0) {
                h0Var3.parseFrom(bArr);
            }
            dVar.f307180g = h0Var3;
        }
        return 0;
    }
}
