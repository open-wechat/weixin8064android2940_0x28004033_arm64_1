package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public d1 f203795d;

    /* renamed from: e, reason: collision with root package name */
    public e1 f203796e;

    /* renamed from: f, reason: collision with root package name */
    public int f203797f;

    /* renamed from: g, reason: collision with root package name */
    public String f203798g;

    /* renamed from: h, reason: collision with root package name */
    public f1 f203799h;

    static {
        new g1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g1 parseFrom(byte[] bArr) {
        return (g1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) fVar;
        return oy0.f.a(this.f203795d, g1Var.f203795d) && oy0.f.a(this.f203796e, g1Var.f203796e) && oy0.f.a(Integer.valueOf(this.f203797f), Integer.valueOf(g1Var.f203797f)) && oy0.f.a(this.f203798g, g1Var.f203798g) && oy0.f.a(this.f203799h, g1Var.f203799h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            d1 d1Var = this.f203795d;
            if (d1Var != null) {
                aVar.i(1, d1Var.computeSize());
                this.f203795d.writeFields(aVar);
            }
            e1 e1Var = this.f203796e;
            if (e1Var != null) {
                aVar.i(2, e1Var.computeSize());
                this.f203796e.writeFields(aVar);
            }
            aVar.e(3, this.f203797f);
            String str = this.f203798g;
            if (str != null) {
                aVar.j(4, str);
            }
            f1 f1Var = this.f203799h;
            if (f1Var != null) {
                aVar.i(5, f1Var.computeSize());
                this.f203799h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            d1 d1Var2 = this.f203795d;
            int i17 = d1Var2 != null ? 0 + gl5.a.i(1, d1Var2.computeSize()) : 0;
            e1 e1Var2 = this.f203796e;
            if (e1Var2 != null) {
                i17 += gl5.a.i(2, e1Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f203797f);
            String str2 = this.f203798g;
            if (str2 != null) {
                iE += gl5.a.j(4, str2);
            }
            f1 f1Var2 = this.f203799h;
            return f1Var2 != null ? iE + gl5.a.i(5, f1Var2.computeSize()) : iE;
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
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                d1 d1Var3 = new d1();
                if (bArr != null && bArr.length > 0) {
                    d1Var3.parseFrom(bArr);
                }
                this.f203795d = d1Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                e1 e1Var3 = new e1();
                if (bArr2 != null && bArr2.length > 0) {
                    e1Var3.parseFrom(bArr2);
                }
                this.f203796e = e1Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            this.f203797f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f203798g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            f1 f1Var3 = new f1();
            if (bArr3 != null && bArr3.length > 0) {
                f1Var3.parseFrom(bArr3);
            }
            this.f203799h = f1Var3;
        }
        return 0;
    }
}
