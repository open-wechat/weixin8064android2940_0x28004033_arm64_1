package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400431d;

    /* renamed from: e, reason: collision with root package name */
    public String f400432e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f400433f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public kt3 f400434g;

    /* renamed from: h, reason: collision with root package name */
    public kt3 f400435h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h00)) {
            return false;
        }
        h00 h00Var = (h00) fVar;
        return oy0.f.a(this.f400431d, h00Var.f400431d) && oy0.f.a(this.f400432e, h00Var.f400432e) && oy0.f.a(this.f400433f, h00Var.f400433f) && oy0.f.a(this.f400434g, h00Var.f400434g) && oy0.f.a(this.f400435h, h00Var.f400435h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400433f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400431d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400432e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            kt3 kt3Var = this.f400434g;
            if (kt3Var != null) {
                aVar.i(4, kt3Var.computeSize());
                this.f400434g.writeFields(aVar);
            }
            kt3 kt3Var2 = this.f400435h;
            if (kt3Var2 != null) {
                aVar.i(5, kt3Var2.computeSize());
                this.f400435h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f400431d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f400432e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList);
            kt3 kt3Var3 = this.f400434g;
            if (kt3Var3 != null) {
                iG += gl5.a.i(4, kt3Var3.computeSize());
            }
            kt3 kt3Var4 = this.f400435h;
            return kt3Var4 != null ? iG + gl5.a.i(5, kt3Var4.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        h00 h00Var = (h00) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h00Var.f400431d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h00Var.f400432e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                au3 au3Var = new au3();
                if (bArr2 != null && bArr2.length > 0) {
                    au3Var.parseFrom(bArr2);
                }
                h00Var.f400433f.add(au3Var);
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                kt3 kt3Var5 = new kt3();
                if (bArr3 != null && bArr3.length > 0) {
                    kt3Var5.parseFrom(bArr3);
                }
                h00Var.f400434g = kt3Var5;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            kt3 kt3Var6 = new kt3();
            if (bArr4 != null && bArr4.length > 0) {
                kt3Var6.parseFrom(bArr4);
            }
            h00Var.f400435h = kt3Var6;
        }
        return 0;
    }
}
