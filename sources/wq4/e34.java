package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class e34 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397883d;

    /* renamed from: e, reason: collision with root package name */
    public int f397884e;

    /* renamed from: f, reason: collision with root package name */
    public f34 f397885f;

    /* renamed from: g, reason: collision with root package name */
    public f34 f397886g;

    /* renamed from: h, reason: collision with root package name */
    public f34 f397887h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e34)) {
            return false;
        }
        e34 e34Var = (e34) fVar;
        return oy0.f.a(this.f397883d, e34Var.f397883d) && oy0.f.a(Integer.valueOf(this.f397884e), Integer.valueOf(e34Var.f397884e)) && oy0.f.a(this.f397885f, e34Var.f397885f) && oy0.f.a(this.f397886g, e34Var.f397886g) && oy0.f.a(this.f397887h, e34Var.f397887h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397883d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f397884e);
            f34 f34Var = this.f397885f;
            if (f34Var != null) {
                aVar.i(3, f34Var.computeSize());
                this.f397885f.writeFields(aVar);
            }
            f34 f34Var2 = this.f397886g;
            if (f34Var2 != null) {
                aVar.i(4, f34Var2.computeSize());
                this.f397886g.writeFields(aVar);
            }
            f34 f34Var3 = this.f397887h;
            if (f34Var3 != null) {
                aVar.i(5, f34Var3.computeSize());
                this.f397887h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f397883d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f397884e);
            f34 f34Var4 = this.f397885f;
            if (f34Var4 != null) {
                iJ += gl5.a.i(3, f34Var4.computeSize());
            }
            f34 f34Var5 = this.f397886g;
            if (f34Var5 != null) {
                iJ += gl5.a.i(4, f34Var5.computeSize());
            }
            f34 f34Var6 = this.f397887h;
            return f34Var6 != null ? iJ + gl5.a.i(5, f34Var6.computeSize()) : iJ;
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
        e34 e34Var = (e34) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e34Var.f397883d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            e34Var.f397884e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                f34 f34Var7 = new f34();
                if (bArr != null && bArr.length > 0) {
                    f34Var7.parseFrom(bArr);
                }
                e34Var.f397885f = f34Var7;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                f34 f34Var8 = new f34();
                if (bArr2 != null && bArr2.length > 0) {
                    f34Var8.parseFrom(bArr2);
                }
                e34Var.f397886g = f34Var8;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            f34 f34Var9 = new f34();
            if (bArr3 != null && bArr3.length > 0) {
                f34Var9.parseFrom(bArr3);
            }
            e34Var.f397887h = f34Var9;
        }
        return 0;
    }
}
