package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class hb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public eb f400695d;

    /* renamed from: e, reason: collision with root package name */
    public p03 f400696e;

    /* renamed from: f, reason: collision with root package name */
    public String f400697f;

    /* renamed from: g, reason: collision with root package name */
    public String f400698g;

    /* renamed from: h, reason: collision with root package name */
    public String f400699h;

    /* renamed from: i, reason: collision with root package name */
    public aj5 f400700i;

    /* renamed from: m, reason: collision with root package name */
    public ob f400701m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hb)) {
            return false;
        }
        hb hbVar = (hb) fVar;
        return oy0.f.a(this.f400695d, hbVar.f400695d) && oy0.f.a(this.f400696e, hbVar.f400696e) && oy0.f.a(this.f400697f, hbVar.f400697f) && oy0.f.a(this.f400698g, hbVar.f400698g) && oy0.f.a(this.f400699h, hbVar.f400699h) && oy0.f.a(this.f400700i, hbVar.f400700i) && oy0.f.a(this.f400701m, hbVar.f400701m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            eb ebVar = this.f400695d;
            if (ebVar != null) {
                aVar.i(1, ebVar.computeSize());
                this.f400695d.writeFields(aVar);
            }
            p03 p03Var = this.f400696e;
            if (p03Var != null) {
                aVar.i(2, p03Var.computeSize());
                this.f400696e.writeFields(aVar);
            }
            String str = this.f400697f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f400698g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f400699h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aj5 aj5Var = this.f400700i;
            if (aj5Var != null) {
                aVar.i(6, aj5Var.computeSize());
                this.f400700i.writeFields(aVar);
            }
            ob obVar = this.f400701m;
            if (obVar != null) {
                aVar.i(7, obVar.computeSize());
                this.f400701m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            eb ebVar2 = this.f400695d;
            int i17 = ebVar2 != null ? 0 + gl5.a.i(1, ebVar2.computeSize()) : 0;
            p03 p03Var2 = this.f400696e;
            if (p03Var2 != null) {
                i17 += gl5.a.i(2, p03Var2.computeSize());
            }
            String str4 = this.f400697f;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f400698g;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f400699h;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            aj5 aj5Var2 = this.f400700i;
            if (aj5Var2 != null) {
                i17 += gl5.a.i(6, aj5Var2.computeSize());
            }
            ob obVar2 = this.f400701m;
            return obVar2 != null ? i17 + gl5.a.i(7, obVar2.computeSize()) : i17;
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
        hb hbVar = (hb) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    eb ebVar3 = new eb();
                    if (bArr != null && bArr.length > 0) {
                        ebVar3.parseFrom(bArr);
                    }
                    hbVar.f400695d = ebVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    p03 p03Var3 = new p03();
                    if (bArr2 != null && bArr2.length > 0) {
                        p03Var3.parseFrom(bArr2);
                    }
                    hbVar.f400696e = p03Var3;
                }
                return 0;
            case 3:
                hbVar.f400697f = aVar3.k(iIntValue);
                return 0;
            case 4:
                hbVar.f400698g = aVar3.k(iIntValue);
                return 0;
            case 5:
                hbVar.f400699h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    aj5 aj5Var3 = new aj5();
                    if (bArr3 != null && bArr3.length > 0) {
                        aj5Var3.parseFrom(bArr3);
                    }
                    hbVar.f400700i = aj5Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ob obVar3 = new ob();
                    if (bArr4 != null && bArr4.length > 0) {
                        obVar3.parseFrom(bArr4);
                    }
                    hbVar.f400701m = obVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
