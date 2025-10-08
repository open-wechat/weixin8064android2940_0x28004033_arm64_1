package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xr6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public tr6 f414598d;

    /* renamed from: e, reason: collision with root package name */
    public jr6 f414599e;

    /* renamed from: f, reason: collision with root package name */
    public String f414600f;

    /* renamed from: g, reason: collision with root package name */
    public String f414601g;

    /* renamed from: h, reason: collision with root package name */
    public String f414602h;

    /* renamed from: i, reason: collision with root package name */
    public int f414603i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xr6)) {
            return false;
        }
        xr6 xr6Var = (xr6) fVar;
        return oy0.f.a(this.f414598d, xr6Var.f414598d) && oy0.f.a(this.f414599e, xr6Var.f414599e) && oy0.f.a(this.f414600f, xr6Var.f414600f) && oy0.f.a(this.f414601g, xr6Var.f414601g) && oy0.f.a(this.f414602h, xr6Var.f414602h) && oy0.f.a(Integer.valueOf(this.f414603i), Integer.valueOf(xr6Var.f414603i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            tr6 tr6Var = this.f414598d;
            if (tr6Var != null) {
                aVar.i(1, tr6Var.computeSize());
                this.f414598d.writeFields(aVar);
            }
            jr6 jr6Var = this.f414599e;
            if (jr6Var != null) {
                aVar.i(2, jr6Var.computeSize());
                this.f414599e.writeFields(aVar);
            }
            String str = this.f414600f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f414601g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f414602h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f414603i);
            return 0;
        }
        if (i16 == 1) {
            tr6 tr6Var2 = this.f414598d;
            int i17 = tr6Var2 != null ? 0 + gl5.a.i(1, tr6Var2.computeSize()) : 0;
            jr6 jr6Var2 = this.f414599e;
            if (jr6Var2 != null) {
                i17 += gl5.a.i(2, jr6Var2.computeSize());
            }
            String str4 = this.f414600f;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f414601g;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f414602h;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            return i17 + gl5.a.e(6, this.f414603i);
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
        xr6 xr6Var = (xr6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    tr6 tr6Var3 = new tr6();
                    if (bArr != null && bArr.length > 0) {
                        tr6Var3.parseFrom(bArr);
                    }
                    xr6Var.f414598d = tr6Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    jr6 jr6Var3 = new jr6();
                    if (bArr2 != null && bArr2.length > 0) {
                        jr6Var3.parseFrom(bArr2);
                    }
                    xr6Var.f414599e = jr6Var3;
                }
                return 0;
            case 3:
                xr6Var.f414600f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xr6Var.f414601g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xr6Var.f414602h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xr6Var.f414603i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
