package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public f9 f238665d;

    /* renamed from: e, reason: collision with root package name */
    public int f238666e;

    /* renamed from: f, reason: collision with root package name */
    public String f238667f;

    /* renamed from: g, reason: collision with root package name */
    public zk f238668g;

    /* renamed from: h, reason: collision with root package name */
    public ge f238669h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238670i = new boolean[6];

    static {
        new bp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bp parseFrom(byte[] bArr) {
        return (bp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bp)) {
            return false;
        }
        bp bpVar = (bp) fVar;
        return oy0.f.a(this.f238665d, bpVar.f238665d) && oy0.f.a(Integer.valueOf(this.f238666e), Integer.valueOf(bpVar.f238666e)) && oy0.f.a(this.f238667f, bpVar.f238667f) && oy0.f.a(this.f238668g, bpVar.f238668g) && oy0.f.a(this.f238669h, bpVar.f238669h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f238670i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f9 f9Var = this.f238665d;
            if (f9Var != null && zArr[1]) {
                aVar.i(1, f9Var.computeSize());
                this.f238665d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238666e);
            }
            String str = this.f238667f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            zk zkVar = this.f238668g;
            if (zkVar != null && zArr[4]) {
                aVar.i(4, zkVar.computeSize());
                this.f238668g.writeFields(aVar);
            }
            ge geVar = this.f238669h;
            if (geVar != null && zArr[5]) {
                aVar.i(5, geVar.computeSize());
                this.f238669h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            f9 f9Var2 = this.f238665d;
            if (f9Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, f9Var2.computeSize());
            }
            if (zArr[2]) {
                i17 += gl5.a.e(2, this.f238666e);
            }
            String str2 = this.f238667f;
            if (str2 != null && zArr[3]) {
                i17 += gl5.a.j(3, str2);
            }
            zk zkVar2 = this.f238668g;
            if (zkVar2 != null && zArr[4]) {
                i17 += gl5.a.i(4, zkVar2.computeSize());
            }
            ge geVar2 = this.f238669h;
            return (geVar2 == null || !zArr[5]) ? i17 : i17 + gl5.a.i(5, geVar2.computeSize());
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
                f9 f9Var3 = new f9();
                if (bArr != null && bArr.length > 0) {
                    f9Var3.parseFrom(bArr);
                }
                this.f238665d = f9Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238666e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238667f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                zk zkVar3 = new zk();
                if (bArr2 != null && bArr2.length > 0) {
                    zkVar3.parseFrom(bArr2);
                }
                this.f238668g = zkVar3;
            }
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
            ge geVar3 = new ge();
            if (bArr3 != null && bArr3.length > 0) {
                geVar3.parseFrom(bArr3);
            }
            this.f238669h = geVar3;
        }
        zArr[5] = true;
        return 0;
    }
}
