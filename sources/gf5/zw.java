package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zw extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f246787d;

    /* renamed from: e */
    public int f246788e;

    /* renamed from: f */
    public fz f246789f;

    /* renamed from: g */
    public pw f246790g;

    /* renamed from: h */
    public long f246791h;

    /* renamed from: i */
    public final boolean[] f246792i = new boolean[6];

    static {
        new zw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public zw parseFrom(byte[] bArr) {
        return (zw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zw)) {
            return false;
        }
        zw zwVar = (zw) fVar;
        return oy0.f.a(this.f246787d, zwVar.f246787d) && oy0.f.a(Integer.valueOf(this.f246788e), Integer.valueOf(zwVar.f246788e)) && oy0.f.a(this.f246789f, zwVar.f246789f) && oy0.f.a(this.f246790g, zwVar.f246790g) && oy0.f.a(Long.valueOf(this.f246791h), Long.valueOf(zwVar.f246791h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f246792i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246787d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246788e);
            }
            fz fzVar = this.f246789f;
            if (fzVar != null && zArr[3]) {
                aVar.i(3, fzVar.computeSize());
                this.f246789f.writeFields(aVar);
            }
            pw pwVar = this.f246790g;
            if (pwVar != null && zArr[4]) {
                aVar.i(4, pwVar.computeSize());
                this.f246790g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.h(5, this.f246791h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f246787d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                i17 += gl5.a.e(2, this.f246788e);
            }
            fz fzVar2 = this.f246789f;
            if (fzVar2 != null && zArr[3]) {
                i17 += gl5.a.i(3, fzVar2.computeSize());
            }
            pw pwVar2 = this.f246790g;
            if (pwVar2 != null && zArr[4]) {
                i17 += gl5.a.i(4, pwVar2.computeSize());
            }
            return zArr[5] ? i17 + gl5.a.h(5, this.f246791h) : i17;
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
            this.f246787d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246788e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                fz fzVar3 = new fz();
                if (bArr != null && bArr.length > 0) {
                    fzVar3.parseFrom(bArr);
                }
                this.f246789f = fzVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            this.f246791h = aVar3.i(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            pw pwVar3 = new pw();
            if (bArr2 != null && bArr2.length > 0) {
                pwVar3.parseFrom(bArr2);
            }
            this.f246790g = pwVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
