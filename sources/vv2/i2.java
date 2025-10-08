package vv2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes9.dex */
public class i2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public t3 f386494d;

    /* renamed from: e, reason: collision with root package name */
    public int f386495e;

    /* renamed from: f, reason: collision with root package name */
    public String f386496f;

    /* renamed from: g, reason: collision with root package name */
    public String f386497g;

    /* renamed from: h, reason: collision with root package name */
    public l2 f386498h;

    /* renamed from: i, reason: collision with root package name */
    public u2 f386499i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) fVar;
        return oy0.f.a(this.BaseResponse, i2Var.BaseResponse) && oy0.f.a(this.f386494d, i2Var.f386494d) && oy0.f.a(Integer.valueOf(this.f386495e), Integer.valueOf(i2Var.f386495e)) && oy0.f.a(this.f386496f, i2Var.f386496f) && oy0.f.a(this.f386497g, i2Var.f386497g) && oy0.f.a(this.f386498h, i2Var.f386498h) && oy0.f.a(this.f386499i, i2Var.f386499i);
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
            t3 t3Var = this.f386494d;
            if (t3Var != null) {
                aVar.i(2, t3Var.computeSize());
                this.f386494d.writeFields(aVar);
            }
            aVar.e(3, this.f386495e);
            String str = this.f386496f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f386497g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            l2 l2Var = this.f386498h;
            if (l2Var != null) {
                aVar.i(6, l2Var.computeSize());
                this.f386498h.writeFields(aVar);
            }
            u2 u2Var = this.f386499i;
            if (u2Var != null) {
                aVar.i(7, u2Var.computeSize());
                this.f386499i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            t3 t3Var2 = this.f386494d;
            if (t3Var2 != null) {
                i17 += gl5.a.i(2, t3Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f386495e);
            String str3 = this.f386496f;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            String str4 = this.f386497g;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            l2 l2Var2 = this.f386498h;
            if (l2Var2 != null) {
                iE += gl5.a.i(6, l2Var2.computeSize());
            }
            u2 u2Var2 = this.f386499i;
            return u2Var2 != null ? iE + gl5.a.i(7, u2Var2.computeSize()) : iE;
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
        i2 i2Var = (i2) objArr[1];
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
                    i2Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    t3 t3Var3 = new t3();
                    if (bArr2 != null && bArr2.length > 0) {
                        t3Var3.parseFrom(bArr2);
                    }
                    i2Var.f386494d = t3Var3;
                }
                return 0;
            case 3:
                i2Var.f386495e = aVar3.g(iIntValue);
                return 0;
            case 4:
                i2Var.f386496f = aVar3.k(iIntValue);
                return 0;
            case 5:
                i2Var.f386497g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    l2 l2Var3 = new l2();
                    if (bArr3 != null && bArr3.length > 0) {
                        l2Var3.parseFrom(bArr3);
                    }
                    i2Var.f386498h = l2Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    u2 u2Var3 = new u2();
                    if (bArr4 != null && bArr4.length > 0) {
                        u2Var3.parseFrom(bArr4);
                    }
                    i2Var.f386499i = u2Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
