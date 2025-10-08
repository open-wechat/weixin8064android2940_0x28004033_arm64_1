package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class yq5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f415431d;

    /* renamed from: e, reason: collision with root package name */
    public int f415432e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f415433f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f415434g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yq5)) {
            return false;
        }
        yq5 yq5Var = (yq5) fVar;
        return oy0.f.a(this.BaseRequest, yq5Var.BaseRequest) && oy0.f.a(this.f415431d, yq5Var.f415431d) && oy0.f.a(Integer.valueOf(this.f415432e), Integer.valueOf(yq5Var.f415432e)) && oy0.f.a(this.f415433f, yq5Var.f415433f) && oy0.f.a(this.f415434g, yq5Var.f415434g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            nh5 nh5Var = this.f415431d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f415431d.writeFields(aVar);
            }
            aVar.e(3, this.f415432e);
            nh5 nh5Var2 = this.f415433f;
            if (nh5Var2 != null) {
                aVar.i(4, nh5Var2.computeSize());
                this.f415433f.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f415434g;
            if (nh5Var3 != null) {
                aVar.i(5, nh5Var3.computeSize());
                this.f415434g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            nh5 nh5Var4 = this.f415431d;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(2, nh5Var4.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f415432e);
            nh5 nh5Var5 = this.f415433f;
            if (nh5Var5 != null) {
                iE += gl5.a.i(4, nh5Var5.computeSize());
            }
            nh5 nh5Var6 = this.f415434g;
            return nh5Var6 != null ? iE + gl5.a.i(5, nh5Var6.computeSize()) : iE;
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
        yq5 yq5Var = (yq5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                yq5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                nh5 nh5Var7 = new nh5();
                if (bArr2 != null && bArr2.length > 0) {
                    nh5Var7.b(bArr2);
                }
                yq5Var.f415431d = nh5Var7;
            }
            return 0;
        }
        if (iIntValue == 3) {
            yq5Var.f415432e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                nh5 nh5Var8 = new nh5();
                if (bArr3 != null && bArr3.length > 0) {
                    nh5Var8.b(bArr3);
                }
                yq5Var.f415433f = nh5Var8;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            nh5 nh5Var9 = new nh5();
            if (bArr4 != null && bArr4.length > 0) {
                nh5Var9.b(bArr4);
            }
            yq5Var.f415434g = nh5Var9;
        }
        return 0;
    }
}
