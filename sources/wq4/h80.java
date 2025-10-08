package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h80 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400603d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f400604e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f400605f;

    /* renamed from: g, reason: collision with root package name */
    public int f400606g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h80)) {
            return false;
        }
        h80 h80Var = (h80) fVar;
        return oy0.f.a(this.BaseRequest, h80Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f400603d), Integer.valueOf(h80Var.f400603d)) && oy0.f.a(this.f400604e, h80Var.f400604e) && oy0.f.a(this.f400605f, h80Var.f400605f) && oy0.f.a(Integer.valueOf(this.f400606g), Integer.valueOf(h80Var.f400606g));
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
            aVar.e(2, this.f400603d);
            aVar.g(3, 8, this.f400604e);
            String str = this.f400605f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f400606g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400603d) + gl5.a.g(3, 8, this.f400604e);
            String str2 = this.f400605f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.e(5, this.f400606g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f400604e.clear();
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
        h80 h80Var = (h80) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                h80Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            h80Var.f400603d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                h80Var.f400605f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            h80Var.f400606g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            s80 s80Var = new s80();
            if (bArr3 != null && bArr3.length > 0) {
                s80Var.parseFrom(bArr3);
            }
            h80Var.f400604e.add(s80Var);
        }
        return 0;
    }
}
