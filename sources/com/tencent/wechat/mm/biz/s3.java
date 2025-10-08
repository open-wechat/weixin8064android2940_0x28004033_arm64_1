package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public p3 f203483d = p3.f203408i;

    /* renamed from: e, reason: collision with root package name */
    public q3 f203484e = q3.f203445v;

    /* renamed from: f, reason: collision with root package name */
    public int f203485f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f203486g = "";

    /* renamed from: h, reason: collision with root package name */
    public r3 f203487h = r3.f203468g;

    static {
        new s3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s3 parseFrom(byte[] bArr) {
        return (s3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s3)) {
            return false;
        }
        s3 s3Var = (s3) fVar;
        return oy0.f.a(this.f203483d, s3Var.f203483d) && oy0.f.a(this.f203484e, s3Var.f203484e) && oy0.f.a(Integer.valueOf(this.f203485f), Integer.valueOf(s3Var.f203485f)) && oy0.f.a(this.f203486g, s3Var.f203486g) && oy0.f.a(this.f203487h, s3Var.f203487h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            p3 p3Var = this.f203483d;
            if (p3Var != null) {
                aVar.i(1, p3Var.computeSize());
                this.f203483d.writeFields(aVar);
            }
            q3 q3Var = this.f203484e;
            if (q3Var != null) {
                aVar.i(2, q3Var.computeSize());
                this.f203484e.writeFields(aVar);
            }
            aVar.e(3, this.f203485f);
            String str = this.f203486g;
            if (str != null) {
                aVar.j(4, str);
            }
            r3 r3Var = this.f203487h;
            if (r3Var != null) {
                aVar.i(5, r3Var.computeSize());
                this.f203487h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            p3 p3Var2 = this.f203483d;
            int i17 = p3Var2 != null ? 0 + gl5.a.i(1, p3Var2.computeSize()) : 0;
            q3 q3Var2 = this.f203484e;
            if (q3Var2 != null) {
                i17 += gl5.a.i(2, q3Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f203485f);
            String str2 = this.f203486g;
            if (str2 != null) {
                iE += gl5.a.j(4, str2);
            }
            r3 r3Var2 = this.f203487h;
            return r3Var2 != null ? iE + gl5.a.i(5, r3Var2.computeSize()) : iE;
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
                p3 p3Var3 = new p3();
                if (bArr != null && bArr.length > 0) {
                    p3Var3.parseFrom(bArr);
                }
                this.f203483d = p3Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                q3 q3Var3 = new q3();
                if (bArr2 != null && bArr2.length > 0) {
                    q3Var3.parseFrom(bArr2);
                }
                this.f203484e = q3Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            this.f203485f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f203486g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            r3 r3Var3 = new r3();
            if (bArr3 != null && bArr3.length > 0) {
                r3Var3.parseFrom(bArr3);
            }
            this.f203487h = r3Var3;
        }
        return 0;
    }
}
