package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public n5 f400529d;

    /* renamed from: e, reason: collision with root package name */
    public k5 f400530e;

    /* renamed from: f, reason: collision with root package name */
    public f5 f400531f;

    /* renamed from: g, reason: collision with root package name */
    public m5 f400532g;

    /* renamed from: h, reason: collision with root package name */
    public l5 f400533h;

    /* renamed from: i, reason: collision with root package name */
    public e5 f400534i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f400535m;

    /* renamed from: n, reason: collision with root package name */
    public int f400536n;

    static {
        new h5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h5 parseFrom(byte[] bArr) {
        return (h5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h5)) {
            return false;
        }
        h5 h5Var = (h5) fVar;
        return oy0.f.a(this.f400529d, h5Var.f400529d) && oy0.f.a(this.f400530e, h5Var.f400530e) && oy0.f.a(this.f400531f, h5Var.f400531f) && oy0.f.a(this.f400532g, h5Var.f400532g) && oy0.f.a(this.f400533h, h5Var.f400533h) && oy0.f.a(this.f400534i, h5Var.f400534i) && oy0.f.a(Boolean.valueOf(this.f400535m), Boolean.valueOf(h5Var.f400535m)) && oy0.f.a(Integer.valueOf(this.f400536n), Integer.valueOf(h5Var.f400536n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            n5 n5Var = this.f400529d;
            if (n5Var != null) {
                aVar.i(1, n5Var.computeSize());
                this.f400529d.writeFields(aVar);
            }
            k5 k5Var = this.f400530e;
            if (k5Var != null) {
                aVar.i(2, k5Var.computeSize());
                this.f400530e.writeFields(aVar);
            }
            f5 f5Var = this.f400531f;
            if (f5Var != null) {
                aVar.i(3, f5Var.computeSize());
                this.f400531f.writeFields(aVar);
            }
            m5 m5Var = this.f400532g;
            if (m5Var != null) {
                aVar.i(4, m5Var.computeSize());
                this.f400532g.writeFields(aVar);
            }
            l5 l5Var = this.f400533h;
            if (l5Var != null) {
                aVar.i(5, l5Var.computeSize());
                this.f400533h.writeFields(aVar);
            }
            e5 e5Var = this.f400534i;
            if (e5Var != null) {
                aVar.i(6, e5Var.computeSize());
                this.f400534i.writeFields(aVar);
            }
            aVar.a(900, this.f400535m);
            aVar.e(901, this.f400536n);
            return 0;
        }
        if (i16 == 1) {
            n5 n5Var2 = this.f400529d;
            int i17 = n5Var2 != null ? 0 + gl5.a.i(1, n5Var2.computeSize()) : 0;
            k5 k5Var2 = this.f400530e;
            if (k5Var2 != null) {
                i17 += gl5.a.i(2, k5Var2.computeSize());
            }
            f5 f5Var2 = this.f400531f;
            if (f5Var2 != null) {
                i17 += gl5.a.i(3, f5Var2.computeSize());
            }
            m5 m5Var2 = this.f400532g;
            if (m5Var2 != null) {
                i17 += gl5.a.i(4, m5Var2.computeSize());
            }
            l5 l5Var2 = this.f400533h;
            if (l5Var2 != null) {
                i17 += gl5.a.i(5, l5Var2.computeSize());
            }
            e5 e5Var2 = this.f400534i;
            if (e5Var2 != null) {
                i17 += gl5.a.i(6, e5Var2.computeSize());
            }
            return i17 + gl5.a.a(900, this.f400535m) + gl5.a.e(901, this.f400536n);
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
        if (iIntValue == 900) {
            this.f400535m = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 901) {
            this.f400536n = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    n5 n5Var3 = new n5();
                    if (bArr != null && bArr.length > 0) {
                        n5Var3.parseFrom(bArr);
                    }
                    this.f400529d = n5Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    k5 k5Var3 = new k5();
                    if (bArr2 != null && bArr2.length > 0) {
                        k5Var3.parseFrom(bArr2);
                    }
                    this.f400530e = k5Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    f5 f5Var3 = new f5();
                    if (bArr3 != null && bArr3.length > 0) {
                        f5Var3.parseFrom(bArr3);
                    }
                    this.f400531f = f5Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    m5 m5Var3 = new m5();
                    if (bArr4 != null && bArr4.length > 0) {
                        m5Var3.parseFrom(bArr4);
                    }
                    this.f400532g = m5Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    l5 l5Var3 = new l5();
                    if (bArr5 != null && bArr5.length > 0) {
                        l5Var3.parseFrom(bArr5);
                    }
                    this.f400533h = l5Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    e5 e5Var3 = new e5();
                    if (bArr6 != null && bArr6.length > 0) {
                        e5Var3.parseFrom(bArr6);
                    }
                    this.f400534i = e5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
