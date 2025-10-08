package com.tencent.mm.plugin.luckymoney.model;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes10.dex */
public class g0 extends yf5 {

    /* renamed from: d */
    public l0 f136651d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f136652e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f136653f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f136654g;

    /* renamed from: h */
    public boolean f136655h;

    /* renamed from: i */
    public boolean f136656i;

    /* renamed from: m */
    public m0 f136657m;

    /* renamed from: n */
    public j f136658n;

    /* renamed from: o */
    public com.tencent.mm.protobuf.g f136659o;

    /* renamed from: p */
    public int f136660p;

    /* renamed from: q */
    public int f136661q;

    /* renamed from: r */
    public j f136662r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) fVar;
        return oy0.f.a(this.BaseResponse, g0Var.BaseResponse) && oy0.f.a(this.f136651d, g0Var.f136651d) && oy0.f.a(this.f136652e, g0Var.f136652e) && oy0.f.a(this.f136653f, g0Var.f136653f) && oy0.f.a(this.f136654g, g0Var.f136654g) && oy0.f.a(Boolean.valueOf(this.f136655h), Boolean.valueOf(g0Var.f136655h)) && oy0.f.a(Boolean.valueOf(this.f136656i), Boolean.valueOf(g0Var.f136656i)) && oy0.f.a(this.f136657m, g0Var.f136657m) && oy0.f.a(this.f136658n, g0Var.f136658n) && oy0.f.a(this.f136659o, g0Var.f136659o) && oy0.f.a(Integer.valueOf(this.f136660p), Integer.valueOf(g0Var.f136660p)) && oy0.f.a(Integer.valueOf(this.f136661q), Integer.valueOf(g0Var.f136661q)) && oy0.f.a(this.f136662r, g0Var.f136662r);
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
            l0 l0Var = this.f136651d;
            if (l0Var != null) {
                aVar.i(2, l0Var.computeSize());
                this.f136651d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f136652e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f136653f;
            if (gVar2 != null) {
                aVar.b(4, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f136654g;
            if (gVar3 != null) {
                aVar.b(5, gVar3);
            }
            aVar.a(6, this.f136655h);
            aVar.a(7, this.f136656i);
            m0 m0Var = this.f136657m;
            if (m0Var != null) {
                aVar.i(8, m0Var.computeSize());
                this.f136657m.writeFields(aVar);
            }
            j jVar = this.f136658n;
            if (jVar != null) {
                aVar.i(9, jVar.computeSize());
                this.f136658n.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f136659o;
            if (gVar4 != null) {
                aVar.b(10, gVar4);
            }
            aVar.e(11, this.f136660p);
            aVar.e(12, this.f136661q);
            j jVar2 = this.f136662r;
            if (jVar2 == null) {
                return 0;
            }
            aVar.i(13, jVar2.computeSize());
            this.f136662r.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            l0 l0Var2 = this.f136651d;
            if (l0Var2 != null) {
                i17 += gl5.a.i(2, l0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar5 = this.f136652e;
            if (gVar5 != null) {
                i17 += gl5.a.b(3, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f136653f;
            if (gVar6 != null) {
                i17 += gl5.a.b(4, gVar6);
            }
            com.tencent.mm.protobuf.g gVar7 = this.f136654g;
            if (gVar7 != null) {
                i17 += gl5.a.b(5, gVar7);
            }
            int iA = i17 + gl5.a.a(6, this.f136655h) + gl5.a.a(7, this.f136656i);
            m0 m0Var2 = this.f136657m;
            if (m0Var2 != null) {
                iA += gl5.a.i(8, m0Var2.computeSize());
            }
            j jVar3 = this.f136658n;
            if (jVar3 != null) {
                iA += gl5.a.i(9, jVar3.computeSize());
            }
            com.tencent.mm.protobuf.g gVar8 = this.f136659o;
            if (gVar8 != null) {
                iA += gl5.a.b(10, gVar8);
            }
            int iE = iA + gl5.a.e(11, this.f136660p) + gl5.a.e(12, this.f136661q);
            j jVar4 = this.f136662r;
            return jVar4 != null ? iE + gl5.a.i(13, jVar4.computeSize()) : iE;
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
        g0 g0Var = (g0) objArr[1];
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
                    g0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    l0 l0Var3 = new l0();
                    if (bArr2 != null && bArr2.length > 0) {
                        l0Var3.parseFrom(bArr2);
                    }
                    g0Var.f136651d = l0Var3;
                }
                return 0;
            case 3:
                g0Var.f136652e = aVar3.d(iIntValue);
                return 0;
            case 4:
                g0Var.f136653f = aVar3.d(iIntValue);
                return 0;
            case 5:
                g0Var.f136654g = aVar3.d(iIntValue);
                return 0;
            case 6:
                g0Var.f136655h = aVar3.c(iIntValue);
                return 0;
            case 7:
                g0Var.f136656i = aVar3.c(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    m0 m0Var3 = new m0();
                    if (bArr3 != null && bArr3.length > 0) {
                        m0Var3.parseFrom(bArr3);
                    }
                    g0Var.f136657m = m0Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    j jVar5 = new j();
                    if (bArr4 != null && bArr4.length > 0) {
                        jVar5.parseFrom(bArr4);
                    }
                    g0Var.f136658n = jVar5;
                }
                return 0;
            case 10:
                g0Var.f136659o = aVar3.d(iIntValue);
                return 0;
            case 11:
                g0Var.f136660p = aVar3.g(iIntValue);
                return 0;
            case 12:
                g0Var.f136661q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    j jVar6 = new j();
                    if (bArr5 != null && bArr5.length > 0) {
                        jVar6.parseFrom(bArr5);
                    }
                    g0Var.f136662r = jVar6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
