package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class gr5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400231d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f400232e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f400233f;

    /* renamed from: g, reason: collision with root package name */
    public String f400234g;

    /* renamed from: h, reason: collision with root package name */
    public wr5 f400235h;

    /* renamed from: i, reason: collision with root package name */
    public int f400236i;

    /* renamed from: m, reason: collision with root package name */
    public o06 f400237m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gr5)) {
            return false;
        }
        gr5 gr5Var = (gr5) fVar;
        return oy0.f.a(this.BaseRequest, gr5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f400231d), Integer.valueOf(gr5Var.f400231d)) && oy0.f.a(this.f400232e, gr5Var.f400232e) && oy0.f.a(this.f400233f, gr5Var.f400233f) && oy0.f.a(this.f400234g, gr5Var.f400234g) && oy0.f.a(this.f400235h, gr5Var.f400235h) && oy0.f.a(Integer.valueOf(this.f400236i), Integer.valueOf(gr5Var.f400236i)) && oy0.f.a(this.f400237m, gr5Var.f400237m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f400231d);
            aVar.g(3, 8, this.f400232e);
            String str = this.f400233f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f400234g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            wr5 wr5Var = this.f400235h;
            if (wr5Var != null) {
                aVar.i(6, wr5Var.computeSize());
                this.f400235h.writeFields(aVar);
            }
            aVar.e(7, this.f400236i);
            o06 o06Var = this.f400237m;
            if (o06Var != null) {
                aVar.i(8, o06Var.computeSize());
                this.f400237m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400231d) + gl5.a.g(3, 8, this.f400232e);
            String str3 = this.f400233f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            String str4 = this.f400234g;
            if (str4 != null) {
                i17 += gl5.a.j(5, str4);
            }
            wr5 wr5Var2 = this.f400235h;
            if (wr5Var2 != null) {
                i17 += gl5.a.i(6, wr5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(7, this.f400236i);
            o06 o06Var2 = this.f400237m;
            return o06Var2 != null ? iE + gl5.a.i(8, o06Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f400232e.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        gr5 gr5Var = (gr5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    gr5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gr5Var.f400231d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ir5 ir5Var = new ir5();
                    if (bArr3 != null && bArr3.length > 0) {
                        ir5Var.parseFrom(bArr3);
                    }
                    gr5Var.f400232e.add(ir5Var);
                }
                return 0;
            case 4:
                gr5Var.f400233f = aVar3.k(iIntValue);
                return 0;
            case 5:
                gr5Var.f400234g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    wr5 wr5Var3 = new wr5();
                    if (bArr4 != null && bArr4.length > 0) {
                        wr5Var3.parseFrom(bArr4);
                    }
                    gr5Var.f400235h = wr5Var3;
                }
                return 0;
            case 7:
                gr5Var.f400236i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    o06 o06Var3 = new o06();
                    if (bArr5 != null && bArr5.length > 0) {
                        o06Var3.parseFrom(bArr5);
                    }
                    gr5Var.f400237m = o06Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
