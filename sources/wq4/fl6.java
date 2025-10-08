package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class fl6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399155d;

    /* renamed from: e, reason: collision with root package name */
    public String f399156e;

    /* renamed from: f, reason: collision with root package name */
    public gl6 f399157f;

    /* renamed from: g, reason: collision with root package name */
    public String f399158g;

    /* renamed from: h, reason: collision with root package name */
    public String f399159h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fl6)) {
            return false;
        }
        fl6 fl6Var = (fl6) fVar;
        return oy0.f.a(this.BaseResponse, fl6Var.BaseResponse) && oy0.f.a(this.f399155d, fl6Var.f399155d) && oy0.f.a(this.f399156e, fl6Var.f399156e) && oy0.f.a(this.f399157f, fl6Var.f399157f) && oy0.f.a(this.f399158g, fl6Var.f399158g) && oy0.f.a(this.f399159h, fl6Var.f399159h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f399155d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399156e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            gl6 gl6Var = this.f399157f;
            if (gl6Var != null) {
                aVar.i(4, gl6Var.computeSize());
                this.f399157f.writeFields(aVar);
            }
            String str3 = this.f399158g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f399159h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f399155d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f399156e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            gl6 gl6Var2 = this.f399157f;
            if (gl6Var2 != null) {
                i17 += gl5.a.i(4, gl6Var2.computeSize());
            }
            String str7 = this.f399158g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f399159h;
            return str8 != null ? i17 + gl5.a.j(6, str8) : i17;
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
        fl6 fl6Var = (fl6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    fl6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                fl6Var.f399155d = aVar3.k(iIntValue);
                return 0;
            case 3:
                fl6Var.f399156e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    gl6 gl6Var3 = new gl6();
                    if (bArr2 != null && bArr2.length > 0) {
                        gl6Var3.parseFrom(bArr2);
                    }
                    fl6Var.f399157f = gl6Var3;
                }
                return 0;
            case 5:
                fl6Var.f399158g = aVar3.k(iIntValue);
                return 0;
            case 6:
                fl6Var.f399159h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
