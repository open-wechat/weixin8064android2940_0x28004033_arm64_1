package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ev5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398533d;

    /* renamed from: e, reason: collision with root package name */
    public int f398534e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f398535f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f398536g;

    /* renamed from: h, reason: collision with root package name */
    public String f398537h;

    /* renamed from: i, reason: collision with root package name */
    public int f398538i;

    /* renamed from: m, reason: collision with root package name */
    public kx5 f398539m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ev5)) {
            return false;
        }
        ev5 ev5Var = (ev5) fVar;
        return oy0.f.a(this.BaseResponse, ev5Var.BaseResponse) && oy0.f.a(this.f398533d, ev5Var.f398533d) && oy0.f.a(Integer.valueOf(this.f398534e), Integer.valueOf(ev5Var.f398534e)) && oy0.f.a(this.f398535f, ev5Var.f398535f) && oy0.f.a(Integer.valueOf(this.f398536g), Integer.valueOf(ev5Var.f398536g)) && oy0.f.a(this.f398537h, ev5Var.f398537h) && oy0.f.a(Integer.valueOf(this.f398538i), Integer.valueOf(ev5Var.f398538i)) && oy0.f.a(this.f398539m, ev5Var.f398539m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398535f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f398533d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f398534e);
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f398536g);
            String str2 = this.f398537h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f398538i);
            kx5 kx5Var = this.f398539m;
            if (kx5Var != null) {
                aVar.i(8, kx5Var.computeSize());
                this.f398539m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f398533d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f398534e) + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f398536g);
            String str4 = this.f398537h;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            int iE2 = iE + gl5.a.e(7, this.f398538i);
            kx5 kx5Var2 = this.f398539m;
            return kx5Var2 != null ? iE2 + gl5.a.i(8, kx5Var2.computeSize()) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        ev5 ev5Var = (ev5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    ev5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ev5Var.f398533d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ev5Var.f398534e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    SnsObject snsObject = new SnsObject();
                    if (bArr3 != null && bArr3.length > 0) {
                        snsObject.parseFrom(bArr3);
                    }
                    ev5Var.f398535f.add(snsObject);
                }
                return 0;
            case 5:
                ev5Var.f398536g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ev5Var.f398537h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ev5Var.f398538i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    kx5 kx5Var3 = new kx5();
                    if (bArr4 != null && bArr4.length > 0) {
                        kx5Var3.parseFrom(bArr4);
                    }
                    ev5Var.f398539m = kx5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
