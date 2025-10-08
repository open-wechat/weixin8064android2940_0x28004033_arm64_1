package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402712d;

    /* renamed from: e, reason: collision with root package name */
    public int f402713e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f402714f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f402715g;

    /* renamed from: h, reason: collision with root package name */
    public String f402716h;

    /* renamed from: i, reason: collision with root package name */
    public String f402717i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jw)) {
            return false;
        }
        jw jwVar = (jw) fVar;
        return oy0.f.a(Integer.valueOf(this.f402712d), Integer.valueOf(jwVar.f402712d)) && oy0.f.a(Integer.valueOf(this.f402713e), Integer.valueOf(jwVar.f402713e)) && oy0.f.a(this.f402714f, jwVar.f402714f) && oy0.f.a(this.f402715g, jwVar.f402715g) && oy0.f.a(this.f402716h, jwVar.f402716h) && oy0.f.a(this.f402717i, jwVar.f402717i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402712d);
            aVar.e(2, this.f402713e);
            aVar.g(3, 8, this.f402714f);
            String str = this.f402715g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f402716h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f402717i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402712d) + 0 + gl5.a.e(2, this.f402713e) + gl5.a.g(3, 8, this.f402714f);
            String str4 = this.f402715g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            String str5 = this.f402716h;
            if (str5 != null) {
                iE += gl5.a.j(5, str5);
            }
            String str6 = this.f402717i;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f402714f.clear();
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
        jw jwVar = (jw) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jwVar.f402712d = aVar3.g(iIntValue);
                return 0;
            case 2:
                jwVar.f402713e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    o94 o94Var = new o94();
                    if (bArr2 != null && bArr2.length > 0) {
                        o94Var.parseFrom(bArr2);
                    }
                    jwVar.f402714f.add(o94Var);
                }
                return 0;
            case 4:
                jwVar.f402715g = aVar3.k(iIntValue);
                return 0;
            case 5:
                jwVar.f402716h = aVar3.k(iIntValue);
                return 0;
            case 6:
                jwVar.f402717i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
