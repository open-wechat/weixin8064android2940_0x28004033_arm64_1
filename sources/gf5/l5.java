package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes8.dex */
public class l5 extends yf5 {

    /* renamed from: e */
    public String f241862e;

    /* renamed from: f */
    public boolean f241863f;

    /* renamed from: g */
    public f5 f241864g;

    /* renamed from: d */
    public final LinkedList f241861d = new LinkedList();

    /* renamed from: h */
    public final boolean[] f241865h = new boolean[6];

    static {
        new l5();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l5)) {
            return false;
        }
        l5 l5Var = (l5) fVar;
        return oy0.f.a(this.BaseResponse, l5Var.BaseResponse) && oy0.f.a(this.f241861d, l5Var.f241861d) && oy0.f.a(this.f241862e, l5Var.f241862e) && oy0.f.a(Boolean.valueOf(this.f241863f), Boolean.valueOf(l5Var.f241863f)) && oy0.f.a(this.f241864g, l5Var.f241864g);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f241865h[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241861d;
        boolean[] zArr = this.f241865h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f241862e;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.a(4, this.f241863f);
            }
            f5 f5Var = this.f241864g;
            if (f5Var != null && zArr[5]) {
                aVar.i(5, f5Var.computeSize());
                this.f241864g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            String str2 = this.f241862e;
            if (str2 != null && zArr[3]) {
                iG += gl5.a.j(3, str2);
            }
            if (zArr[4]) {
                iG += gl5.a.a(4, this.f241863f);
            }
            f5 f5Var2 = this.f241864g;
            return (f5Var2 == null || !zArr[5]) ? iG : iG + gl5.a.i(5, f5Var2.computeSize());
        }
        if (i16 == 2) {
            linkedList.clear();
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
                wq4.kd kdVar3 = new wq4.kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                this.BaseResponse = kdVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                s6 s6Var = new s6();
                if (bArr2 != null && bArr2.length > 0) {
                    s6Var.parseFrom(bArr2);
                }
                linkedList.add(s6Var);
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241862e = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f241863f = aVar3.c(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            f5 f5Var3 = new f5();
            if (bArr3 != null && bArr3.length > 0) {
                f5Var3.parseFrom(bArr3);
            }
            this.f241864g = f5Var3;
        }
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (l5) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f241865h[1] = true;
        return this;
    }
}
