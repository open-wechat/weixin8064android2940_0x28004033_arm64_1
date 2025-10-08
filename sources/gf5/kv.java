package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public a8 f241753d;

    /* renamed from: e, reason: collision with root package name */
    public float f241754e;

    /* renamed from: f, reason: collision with root package name */
    public float f241755f;

    /* renamed from: g, reason: collision with root package name */
    public o8 f241756g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241757h = new boolean[5];

    static {
        new kv();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kv)) {
            return false;
        }
        kv kvVar = (kv) fVar;
        return oy0.f.a(this.f241753d, kvVar.f241753d) && oy0.f.a(Float.valueOf(this.f241754e), Float.valueOf(kvVar.f241754e)) && oy0.f.a(Float.valueOf(this.f241755f), Float.valueOf(kvVar.f241755f)) && oy0.f.a(this.f241756g, kvVar.f241756g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241757h;
        int iD = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            a8 a8Var = this.f241753d;
            if (a8Var != null && zArr[1]) {
                aVar.i(1, a8Var.computeSize());
                this.f241753d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.d(2, this.f241754e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f241755f);
            }
            o8 o8Var = this.f241756g;
            if (o8Var != null && zArr[4]) {
                aVar.i(4, o8Var.computeSize());
                this.f241756g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            a8 a8Var2 = this.f241753d;
            if (a8Var2 != null && zArr[1]) {
                iD = 0 + gl5.a.i(1, a8Var2.computeSize());
            }
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f241754e);
            }
            if (zArr[3]) {
                iD += gl5.a.d(3, this.f241755f);
            }
            o8 o8Var2 = this.f241756g;
            return (o8Var2 == null || !zArr[4]) ? iD : iD + gl5.a.i(4, o8Var2.computeSize());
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
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                a8 a8Var3 = new a8();
                if (bArr != null && bArr.length > 0) {
                    a8Var3.parseFrom(bArr);
                }
                this.f241753d = a8Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241754e = aVar3.f(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241755f = aVar3.f(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            o8 o8Var3 = new o8();
            if (bArr2 != null && bArr2.length > 0) {
                o8Var3.parseFrom(bArr2);
            }
            this.f241756g = o8Var3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (kv) super.parseFrom(bArr);
    }
}
