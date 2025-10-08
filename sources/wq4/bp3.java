package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bp3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f395797d;

    /* renamed from: e */
    public String f395798e;

    /* renamed from: f */
    public float f395799f;

    /* renamed from: g */
    public float f395800g;

    /* renamed from: h */
    public gc0 f395801h;

    /* renamed from: i */
    public String f395802i;

    /* renamed from: m */
    public float f395803m;

    /* renamed from: n */
    public float f395804n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bp3)) {
            return false;
        }
        bp3 bp3Var = (bp3) fVar;
        return oy0.f.a(this.f395797d, bp3Var.f395797d) && oy0.f.a(this.f395798e, bp3Var.f395798e) && oy0.f.a(Float.valueOf(this.f395799f), Float.valueOf(bp3Var.f395799f)) && oy0.f.a(Float.valueOf(this.f395800g), Float.valueOf(bp3Var.f395800g)) && oy0.f.a(this.f395801h, bp3Var.f395801h) && oy0.f.a(this.f395802i, bp3Var.f395802i) && oy0.f.a(Float.valueOf(this.f395803m), Float.valueOf(bp3Var.f395803m)) && oy0.f.a(Float.valueOf(this.f395804n), Float.valueOf(bp3Var.f395804n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395797d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395798e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.d(3, this.f395799f);
            aVar.d(4, this.f395800g);
            gc0 gc0Var = this.f395801h;
            if (gc0Var != null) {
                aVar.i(6, gc0Var.computeSize());
                this.f395801h.writeFields(aVar);
            }
            String str3 = this.f395802i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.d(8, this.f395803m);
            aVar.d(9, this.f395804n);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f395797d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f395798e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iD = iJ + gl5.a.d(3, this.f395799f) + gl5.a.d(4, this.f395800g);
            gc0 gc0Var2 = this.f395801h;
            if (gc0Var2 != null) {
                iD += gl5.a.i(6, gc0Var2.computeSize());
            }
            String str6 = this.f395802i;
            if (str6 != null) {
                iD += gl5.a.j(7, str6);
            }
            return iD + gl5.a.d(8, this.f395803m) + gl5.a.d(9, this.f395804n);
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
        bp3 bp3Var = (bp3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bp3Var.f395797d = aVar3.k(iIntValue);
                return 0;
            case 2:
                bp3Var.f395798e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bp3Var.f395799f = aVar3.f(iIntValue);
                return 0;
            case 4:
                bp3Var.f395800g = aVar3.f(iIntValue);
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    gc0 gc0Var3 = new gc0();
                    if (bArr != null && bArr.length > 0) {
                        gc0Var3.parseFrom(bArr);
                    }
                    bp3Var.f395801h = gc0Var3;
                }
                return 0;
            case 7:
                bp3Var.f395802i = aVar3.k(iIntValue);
                return 0;
            case 8:
                bp3Var.f395803m = aVar3.f(iIntValue);
                return 0;
            case 9:
                bp3Var.f395804n = aVar3.f(iIntValue);
                return 0;
        }
    }
}
