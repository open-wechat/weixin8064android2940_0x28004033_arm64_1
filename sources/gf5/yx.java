package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f246482d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f246483e;

    /* renamed from: f, reason: collision with root package name */
    public String f246484f;

    /* renamed from: g, reason: collision with root package name */
    public f00 f246485g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246486h = new boolean[5];

    static {
        new yx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yx parseFrom(byte[] bArr) {
        return (yx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yx)) {
            return false;
        }
        yx yxVar = (yx) fVar;
        return oy0.f.a(Boolean.valueOf(this.f246482d), Boolean.valueOf(yxVar.f246482d)) && oy0.f.a(Boolean.valueOf(this.f246483e), Boolean.valueOf(yxVar.f246483e)) && oy0.f.a(this.f246484f, yxVar.f246484f) && oy0.f.a(this.f246485g, yxVar.f246485g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246486h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f246482d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f246483e);
            }
            String str = this.f246484f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            f00 f00Var = this.f246485g;
            if (f00Var != null && zArr[4]) {
                aVar.i(4, f00Var.computeSize());
                this.f246485g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f246482d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f246483e);
            }
            String str2 = this.f246484f;
            if (str2 != null && zArr[3]) {
                iA += gl5.a.j(3, str2);
            }
            f00 f00Var2 = this.f246485g;
            return (f00Var2 == null || !zArr[4]) ? iA : iA + gl5.a.i(4, f00Var2.computeSize());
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
            this.f246482d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246483e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246484f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            f00 f00Var3 = new f00();
            if (bArr != null && bArr.length > 0) {
                f00Var3.parseFrom(bArr);
            }
            this.f246485g = f00Var3;
        }
        zArr[4] = true;
        return 0;
    }
}
