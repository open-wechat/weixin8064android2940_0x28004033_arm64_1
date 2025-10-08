package ug1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f372800d;

    /* renamed from: e, reason: collision with root package name */
    public int f372801e;

    /* renamed from: f, reason: collision with root package name */
    public String f372802f;

    /* renamed from: g, reason: collision with root package name */
    public v f372803g;

    /* renamed from: h, reason: collision with root package name */
    public String f372804h;

    /* renamed from: i, reason: collision with root package name */
    public s f372805i;

    /* renamed from: m, reason: collision with root package name */
    public int f372806m;

    /* renamed from: n, reason: collision with root package name */
    public String f372807n;

    /* renamed from: o, reason: collision with root package name */
    public n f372808o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(Long.valueOf(this.f372800d), Long.valueOf(mVar.f372800d)) && oy0.f.a(Integer.valueOf(this.f372801e), Integer.valueOf(mVar.f372801e)) && oy0.f.a(this.f372802f, mVar.f372802f) && oy0.f.a(this.f372803g, mVar.f372803g) && oy0.f.a(this.f372804h, mVar.f372804h) && oy0.f.a(this.f372805i, mVar.f372805i) && oy0.f.a(Integer.valueOf(this.f372806m), Integer.valueOf(mVar.f372806m)) && oy0.f.a(this.f372807n, mVar.f372807n) && oy0.f.a(this.f372808o, mVar.f372808o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f372800d);
            aVar.e(2, this.f372801e);
            String str = this.f372802f;
            if (str != null) {
                aVar.j(3, str);
            }
            v vVar = this.f372803g;
            if (vVar != null) {
                aVar.i(4, vVar.computeSize());
                this.f372803g.writeFields(aVar);
            }
            String str2 = this.f372804h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            s sVar = this.f372805i;
            if (sVar != null) {
                aVar.i(6, sVar.computeSize());
                this.f372805i.writeFields(aVar);
            }
            aVar.e(7, this.f372806m);
            String str3 = this.f372807n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            n nVar = this.f372808o;
            if (nVar != null) {
                aVar.i(10, nVar.computeSize());
                this.f372808o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f372800d) + 0 + gl5.a.e(2, this.f372801e);
            String str4 = this.f372802f;
            if (str4 != null) {
                iH += gl5.a.j(3, str4);
            }
            v vVar2 = this.f372803g;
            if (vVar2 != null) {
                iH += gl5.a.i(4, vVar2.computeSize());
            }
            String str5 = this.f372804h;
            if (str5 != null) {
                iH += gl5.a.j(5, str5);
            }
            s sVar2 = this.f372805i;
            if (sVar2 != null) {
                iH += gl5.a.i(6, sVar2.computeSize());
            }
            int iE = iH + gl5.a.e(7, this.f372806m);
            String str6 = this.f372807n;
            if (str6 != null) {
                iE += gl5.a.j(8, str6);
            }
            n nVar2 = this.f372808o;
            return nVar2 != null ? iE + gl5.a.i(10, nVar2.computeSize()) : iE;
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
        m mVar = (m) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mVar.f372800d = aVar3.i(iIntValue);
                return 0;
            case 2:
                mVar.f372801e = aVar3.g(iIntValue);
                return 0;
            case 3:
                mVar.f372802f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    v vVar3 = new v();
                    if (bArr != null && bArr.length > 0) {
                        vVar3.parseFrom(bArr);
                    }
                    mVar.f372803g = vVar3;
                }
                return 0;
            case 5:
                mVar.f372804h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    s sVar3 = new s();
                    if (bArr2 != null && bArr2.length > 0) {
                        sVar3.parseFrom(bArr2);
                    }
                    mVar.f372805i = sVar3;
                }
                return 0;
            case 7:
                mVar.f372806m = aVar3.g(iIntValue);
                return 0;
            case 8:
                mVar.f372807n = aVar3.k(iIntValue);
                return 0;
            case 9:
            default:
                return -1;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    n nVar3 = new n();
                    if (bArr3 != null && bArr3.length > 0) {
                        nVar3.parseFrom(bArr3);
                    }
                    mVar.f372808o = nVar3;
                }
                return 0;
        }
    }
}
