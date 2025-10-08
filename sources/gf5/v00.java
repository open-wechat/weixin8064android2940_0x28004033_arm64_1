package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public fz f245185d;

    /* renamed from: e, reason: collision with root package name */
    public long f245186e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f245187f;

    /* renamed from: g, reason: collision with root package name */
    public String f245188g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245189h = new boolean[5];

    static {
        new v00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v00 parseFrom(byte[] bArr) {
        return (v00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v00)) {
            return false;
        }
        v00 v00Var = (v00) fVar;
        return oy0.f.a(this.f245185d, v00Var.f245185d) && oy0.f.a(Long.valueOf(this.f245186e), Long.valueOf(v00Var.f245186e)) && oy0.f.a(Boolean.valueOf(this.f245187f), Boolean.valueOf(v00Var.f245187f)) && oy0.f.a(this.f245188g, v00Var.f245188g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f245189h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            fz fzVar = this.f245185d;
            if (fzVar != null && zArr[1]) {
                aVar.i(1, fzVar.computeSize());
                this.f245185d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f245186e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f245187f);
            }
            String str = this.f245188g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            fz fzVar2 = this.f245185d;
            if (fzVar2 != null && zArr[1]) {
                iA = 0 + gl5.a.i(1, fzVar2.computeSize());
            }
            if (zArr[2]) {
                iA += gl5.a.h(2, this.f245186e);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f245187f);
            }
            String str2 = this.f245188g;
            return (str2 == null || !zArr[4]) ? iA : iA + gl5.a.j(4, str2);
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f245186e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue == 3) {
                this.f245187f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f245188g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            fz fzVar3 = new fz();
            if (bArr != null && bArr.length > 0) {
                fzVar3.parseFrom(bArr);
            }
            this.f245185d = fzVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
