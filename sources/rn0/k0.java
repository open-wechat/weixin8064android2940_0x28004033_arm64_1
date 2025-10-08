package rn0;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class k0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f347344d;

    /* renamed from: e, reason: collision with root package name */
    public String f347345e;

    /* renamed from: f, reason: collision with root package name */
    public String f347346f;

    /* renamed from: g, reason: collision with root package name */
    public String f347347g;

    /* renamed from: h, reason: collision with root package name */
    public String f347348h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f347349i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f347350m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) fVar;
        return oy0.f.a(Integer.valueOf(this.f347344d), Integer.valueOf(k0Var.f347344d)) && oy0.f.a(this.f347345e, k0Var.f347345e) && oy0.f.a(this.f347346f, k0Var.f347346f) && oy0.f.a(this.f347347g, k0Var.f347347g) && oy0.f.a(this.f347348h, k0Var.f347348h) && oy0.f.a(this.f347349i, k0Var.f347349i) && oy0.f.a(Integer.valueOf(this.f347350m), Integer.valueOf(k0Var.f347350m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f347349i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f347344d);
            String str = this.f347345e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f347346f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f347347g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f347348h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f347350m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f347344d) + 0;
            String str5 = this.f347345e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f347346f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f347347g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f347348h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            return iE + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f347350m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        k0 k0Var = (k0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                k0Var.f347344d = aVar3.g(iIntValue);
                return 0;
            case 2:
                k0Var.f347345e = aVar3.k(iIntValue);
                return 0;
            case 3:
                k0Var.f347346f = aVar3.k(iIntValue);
                return 0;
            case 4:
                k0Var.f347347g = aVar3.k(iIntValue);
                return 0;
            case 5:
                k0Var.f347348h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    q0 q0Var = new q0();
                    if (bArr2 != null && bArr2.length > 0) {
                        q0Var.parseFrom(bArr2);
                    }
                    k0Var.f347349i.add(q0Var);
                }
                return 0;
            case 7:
                k0Var.f347350m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
