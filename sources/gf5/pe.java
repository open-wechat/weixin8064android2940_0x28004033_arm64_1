package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pe extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243358d;

    /* renamed from: e, reason: collision with root package name */
    public String f243359e;

    /* renamed from: f, reason: collision with root package name */
    public f9 f243360f;

    /* renamed from: g, reason: collision with root package name */
    public int f243361g;

    /* renamed from: h, reason: collision with root package name */
    public int f243362h;

    /* renamed from: i, reason: collision with root package name */
    public long f243363i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f243364m = new boolean[7];

    static {
        new pe();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pe parseFrom(byte[] bArr) {
        return (pe) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pe)) {
            return false;
        }
        pe peVar = (pe) fVar;
        return oy0.f.a(this.f243358d, peVar.f243358d) && oy0.f.a(this.f243359e, peVar.f243359e) && oy0.f.a(this.f243360f, peVar.f243360f) && oy0.f.a(Integer.valueOf(this.f243361g), Integer.valueOf(peVar.f243361g)) && oy0.f.a(Integer.valueOf(this.f243362h), Integer.valueOf(peVar.f243362h)) && oy0.f.a(Long.valueOf(this.f243363i), Long.valueOf(peVar.f243363i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pe();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f243364m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243358d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243359e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            f9 f9Var = this.f243360f;
            if (f9Var != null && zArr[3]) {
                aVar.i(3, f9Var.computeSize());
                this.f243360f.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243361g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243362h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f243363i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f243358d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f243359e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            f9 f9Var2 = this.f243360f;
            if (f9Var2 != null && zArr[3]) {
                iE += gl5.a.i(3, f9Var2.computeSize());
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f243361g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f243362h);
            }
            return zArr[6] ? iE + gl5.a.h(6, this.f243363i) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f243358d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243359e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f9 f9Var3 = new f9();
                    if (bArr != null && bArr.length > 0) {
                        f9Var3.parseFrom(bArr);
                    }
                    this.f243360f = f9Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f243361g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243362h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243363i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
