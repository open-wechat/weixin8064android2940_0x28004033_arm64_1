package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class i00 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f240838d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f240839e;

    /* renamed from: f, reason: collision with root package name */
    public int f240840f;

    /* renamed from: g, reason: collision with root package name */
    public fz f240841g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240842h = new boolean[6];

    static {
        new i00();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i00)) {
            return false;
        }
        i00 i00Var = (i00) fVar;
        return oy0.f.a(this.BaseRequest, i00Var.BaseRequest) && oy0.f.a(this.f240838d, i00Var.f240838d) && oy0.f.a(Boolean.valueOf(this.f240839e), Boolean.valueOf(i00Var.f240839e)) && oy0.f.a(Integer.valueOf(this.f240840f), Integer.valueOf(i00Var.f240840f)) && oy0.f.a(this.f240841g, i00Var.f240841g);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f240842h[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f240842h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f240838d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f240839e);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240840f);
            }
            fz fzVar = this.f240841g;
            if (fzVar != null && zArr[5]) {
                aVar.i(5, fzVar.computeSize());
                this.f240841g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            String str2 = this.f240838d;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iE += gl5.a.a(3, this.f240839e);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f240840f);
            }
            fz fzVar2 = this.f240841g;
            return (fzVar2 == null || !zArr[5]) ? iE : iE + gl5.a.i(5, fzVar2.computeSize());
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
                wq4.jd jdVar3 = new wq4.jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                this.BaseRequest = jdVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240838d = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240839e = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f240840f = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            fz fzVar3 = new fz();
            if (bArr2 != null && bArr2.length > 0) {
                fzVar3.parseFrom(bArr2);
            }
            this.f240841g = fzVar3;
        }
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (i00) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f240842h[1] = true;
        return this;
    }
}
