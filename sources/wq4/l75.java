package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class l75 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public w60 f403820d;

    /* renamed from: e */
    public boolean f403821e;

    /* renamed from: f */
    public boolean f403822f;

    /* renamed from: g */
    public boolean f403823g;

    /* renamed from: h */
    public boolean f403824h;

    /* renamed from: i */
    public boolean f403825i;

    /* renamed from: m */
    public boolean f403826m;

    /* renamed from: n */
    public boolean f403827n;

    /* renamed from: o */
    public boolean f403828o;

    /* renamed from: p */
    public boolean f403829p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l75)) {
            return false;
        }
        l75 l75Var = (l75) fVar;
        return oy0.f.a(this.f403820d, l75Var.f403820d) && oy0.f.a(Boolean.valueOf(this.f403821e), Boolean.valueOf(l75Var.f403821e)) && oy0.f.a(Boolean.valueOf(this.f403822f), Boolean.valueOf(l75Var.f403822f)) && oy0.f.a(Boolean.valueOf(this.f403823g), Boolean.valueOf(l75Var.f403823g)) && oy0.f.a(Boolean.valueOf(this.f403824h), Boolean.valueOf(l75Var.f403824h)) && oy0.f.a(Boolean.valueOf(this.f403825i), Boolean.valueOf(l75Var.f403825i)) && oy0.f.a(Boolean.valueOf(this.f403826m), Boolean.valueOf(l75Var.f403826m)) && oy0.f.a(Boolean.valueOf(this.f403827n), Boolean.valueOf(l75Var.f403827n)) && oy0.f.a(Boolean.valueOf(this.f403828o), Boolean.valueOf(l75Var.f403828o)) && oy0.f.a(Boolean.valueOf(this.f403829p), Boolean.valueOf(l75Var.f403829p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            w60 w60Var = this.f403820d;
            if (w60Var != null) {
                aVar.i(1, w60Var.computeSize());
                this.f403820d.writeFields(aVar);
            }
            aVar.a(2, this.f403821e);
            aVar.a(3, this.f403822f);
            aVar.a(4, this.f403823g);
            aVar.a(5, this.f403824h);
            aVar.a(6, this.f403825i);
            aVar.a(7, this.f403826m);
            aVar.a(8, this.f403827n);
            aVar.a(9, this.f403828o);
            aVar.a(10, this.f403829p);
            return 0;
        }
        if (i16 == 1) {
            w60 w60Var2 = this.f403820d;
            return (w60Var2 != null ? 0 + gl5.a.i(1, w60Var2.computeSize()) : 0) + gl5.a.a(2, this.f403821e) + gl5.a.a(3, this.f403822f) + gl5.a.a(4, this.f403823g) + gl5.a.a(5, this.f403824h) + gl5.a.a(6, this.f403825i) + gl5.a.a(7, this.f403826m) + gl5.a.a(8, this.f403827n) + gl5.a.a(9, this.f403828o) + gl5.a.a(10, this.f403829p);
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
        l75 l75Var = (l75) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    w60 w60Var3 = new w60();
                    if (bArr != null && bArr.length > 0) {
                        w60Var3.parseFrom(bArr);
                    }
                    l75Var.f403820d = w60Var3;
                }
                return 0;
            case 2:
                l75Var.f403821e = aVar3.c(iIntValue);
                return 0;
            case 3:
                l75Var.f403822f = aVar3.c(iIntValue);
                return 0;
            case 4:
                l75Var.f403823g = aVar3.c(iIntValue);
                return 0;
            case 5:
                l75Var.f403824h = aVar3.c(iIntValue);
                return 0;
            case 6:
                l75Var.f403825i = aVar3.c(iIntValue);
                return 0;
            case 7:
                l75Var.f403826m = aVar3.c(iIntValue);
                return 0;
            case 8:
                l75Var.f403827n = aVar3.c(iIntValue);
                return 0;
            case 9:
                l75Var.f403828o = aVar3.c(iIntValue);
                return 0;
            case 10:
                l75Var.f403829p = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
