package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f410403d;

    /* renamed from: e, reason: collision with root package name */
    public String f410404e;

    /* renamed from: f, reason: collision with root package name */
    public d26 f410405f;

    /* renamed from: g, reason: collision with root package name */
    public int f410406g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f410407h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t16)) {
            return false;
        }
        t16 t16Var = (t16) fVar;
        return oy0.f.a(Long.valueOf(this.f410403d), Long.valueOf(t16Var.f410403d)) && oy0.f.a(this.f410404e, t16Var.f410404e) && oy0.f.a(this.f410405f, t16Var.f410405f) && oy0.f.a(Integer.valueOf(this.f410406g), Integer.valueOf(t16Var.f410406g)) && oy0.f.a(this.f410407h, t16Var.f410407h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f410403d);
            String str = this.f410404e;
            if (str != null) {
                aVar.j(2, str);
            }
            d26 d26Var = this.f410405f;
            if (d26Var != null) {
                aVar.i(3, d26Var.computeSize());
                this.f410405f.writeFields(aVar);
            }
            aVar.e(4, this.f410406g);
            aVar.k(5, 2, this.f410407h);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f410403d) + 0;
            String str2 = this.f410404e;
            if (str2 != null) {
                iH += gl5.a.j(2, str2);
            }
            d26 d26Var2 = this.f410405f;
            if (d26Var2 != null) {
                iH += gl5.a.i(3, d26Var2.computeSize());
            }
            return iH + gl5.a.e(4, this.f410406g) + gl5.a.k(5, 2, this.f410407h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f410407h.clear();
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
        t16 t16Var = (t16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            t16Var.f410403d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            t16Var.f410404e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                t16Var.f410406g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            byte[] bArr2 = aVar3.d(iIntValue).f181696a;
            jl5.a aVar4 = new jl5.a(bArr2, 0, bArr2.length);
            LinkedList linkedList = new LinkedList();
            while (aVar4.f280927c < aVar4.f280926b) {
                linkedList.add(Integer.valueOf(aVar4.f()));
            }
            t16Var.f410407h = linkedList;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr3 = (byte[]) linkedListJ.get(i17);
            d26 d26Var3 = new d26();
            if (bArr3 != null && bArr3.length > 0) {
                d26Var3.parseFrom(bArr3);
            }
            t16Var.f410405f = d26Var3;
        }
        return 0;
    }
}
