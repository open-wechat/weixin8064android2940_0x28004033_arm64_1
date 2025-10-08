package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class zb0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f415912d;

    /* renamed from: e, reason: collision with root package name */
    public int f415913e;

    /* renamed from: f, reason: collision with root package name */
    public int f415914f;

    /* renamed from: g, reason: collision with root package name */
    public String f415915g;

    /* renamed from: h, reason: collision with root package name */
    public long f415916h;

    /* renamed from: i, reason: collision with root package name */
    public String f415917i;

    /* renamed from: m, reason: collision with root package name */
    public long f415918m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zb0)) {
            return false;
        }
        zb0 zb0Var = (zb0) fVar;
        return oy0.f.a(Integer.valueOf(this.f415912d), Integer.valueOf(zb0Var.f415912d)) && oy0.f.a(Integer.valueOf(this.f415913e), Integer.valueOf(zb0Var.f415913e)) && oy0.f.a(Integer.valueOf(this.f415914f), Integer.valueOf(zb0Var.f415914f)) && oy0.f.a(this.f415915g, zb0Var.f415915g) && oy0.f.a(this.BaseRequest, zb0Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f415916h), Long.valueOf(zb0Var.f415916h)) && oy0.f.a(this.f415917i, zb0Var.f415917i) && oy0.f.a(Long.valueOf(this.f415918m), Long.valueOf(zb0Var.f415918m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415912d);
            aVar.e(2, this.f415913e);
            aVar.e(3, this.f415914f);
            String str = this.f415915g;
            if (str != null) {
                aVar.j(4, str);
            }
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(5, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.h(6, this.f415916h);
            String str2 = this.f415917i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.h(8, this.f415918m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415912d) + 0 + gl5.a.e(2, this.f415913e) + gl5.a.e(3, this.f415914f);
            String str3 = this.f415915g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null) {
                iE += gl5.a.i(5, jdVar2.computeSize());
            }
            int iH = iE + gl5.a.h(6, this.f415916h);
            String str4 = this.f415917i;
            if (str4 != null) {
                iH += gl5.a.j(7, str4);
            }
            return iH + gl5.a.h(8, this.f415918m);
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
        zb0 zb0Var = (zb0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zb0Var.f415912d = aVar3.g(iIntValue);
                return 0;
            case 2:
                zb0Var.f415913e = aVar3.g(iIntValue);
                return 0;
            case 3:
                zb0Var.f415914f = aVar3.g(iIntValue);
                return 0;
            case 4:
                zb0Var.f415915g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    zb0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 6:
                zb0Var.f415916h = aVar3.i(iIntValue);
                return 0;
            case 7:
                zb0Var.f415917i = aVar3.k(iIntValue);
                return 0;
            case 8:
                zb0Var.f415918m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
