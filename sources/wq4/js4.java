package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class js4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402672d;

    /* renamed from: e, reason: collision with root package name */
    public String f402673e;

    /* renamed from: f, reason: collision with root package name */
    public String f402674f;

    /* renamed from: g, reason: collision with root package name */
    public String f402675g;

    /* renamed from: h, reason: collision with root package name */
    public vt3 f402676h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f402677i = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof js4)) {
            return false;
        }
        js4 js4Var = (js4) fVar;
        return oy0.f.a(this.f402672d, js4Var.f402672d) && oy0.f.a(this.f402673e, js4Var.f402673e) && oy0.f.a(this.f402674f, js4Var.f402674f) && oy0.f.a(this.f402675g, js4Var.f402675g) && oy0.f.a(this.f402676h, js4Var.f402676h) && oy0.f.a(Boolean.valueOf(this.f402677i), Boolean.valueOf(js4Var.f402677i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402672d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402673e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402674f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f402675g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            vt3 vt3Var = this.f402676h;
            if (vt3Var != null) {
                aVar.i(5, vt3Var.computeSize());
                this.f402676h.writeFields(aVar);
            }
            aVar.a(6, this.f402677i);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f402672d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f402673e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f402674f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f402675g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            vt3 vt3Var2 = this.f402676h;
            if (vt3Var2 != null) {
                iJ += gl5.a.i(5, vt3Var2.computeSize());
            }
            return iJ + gl5.a.a(6, this.f402677i);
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
        js4 js4Var = (js4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                js4Var.f402672d = aVar3.k(iIntValue);
                return 0;
            case 2:
                js4Var.f402673e = aVar3.k(iIntValue);
                return 0;
            case 3:
                js4Var.f402674f = aVar3.k(iIntValue);
                return 0;
            case 4:
                js4Var.f402675g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    vt3 vt3Var3 = new vt3();
                    if (bArr != null && bArr.length > 0) {
                        vt3Var3.parseFrom(bArr);
                    }
                    js4Var.f402676h = vt3Var3;
                }
                return 0;
            case 6:
                js4Var.f402677i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
