package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s06 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public t06 f409490d;

    /* renamed from: e, reason: collision with root package name */
    public r06 f409491e;

    /* renamed from: f, reason: collision with root package name */
    public q06 f409492f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s06)) {
            return false;
        }
        s06 s06Var = (s06) fVar;
        return oy0.f.a(this.f409490d, s06Var.f409490d) && oy0.f.a(this.f409491e, s06Var.f409491e) && oy0.f.a(this.f409492f, s06Var.f409492f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            t06 t06Var = this.f409490d;
            if (t06Var != null) {
                aVar.i(1, t06Var.computeSize());
                this.f409490d.writeFields(aVar);
            }
            r06 r06Var = this.f409491e;
            if (r06Var != null) {
                aVar.i(2, r06Var.computeSize());
                this.f409491e.writeFields(aVar);
            }
            q06 q06Var = this.f409492f;
            if (q06Var != null) {
                aVar.i(3, q06Var.computeSize());
                this.f409492f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            t06 t06Var2 = this.f409490d;
            int i17 = t06Var2 != null ? 0 + gl5.a.i(1, t06Var2.computeSize()) : 0;
            r06 r06Var2 = this.f409491e;
            if (r06Var2 != null) {
                i17 += gl5.a.i(2, r06Var2.computeSize());
            }
            q06 q06Var2 = this.f409492f;
            return q06Var2 != null ? i17 + gl5.a.i(3, q06Var2.computeSize()) : i17;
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
        s06 s06Var = (s06) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                t06 t06Var3 = new t06();
                if (bArr != null && bArr.length > 0) {
                    t06Var3.parseFrom(bArr);
                }
                s06Var.f409490d = t06Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                r06 r06Var3 = new r06();
                if (bArr2 != null && bArr2.length > 0) {
                    r06Var3.parseFrom(bArr2);
                }
                s06Var.f409491e = r06Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            q06 q06Var3 = new q06();
            if (bArr3 != null && bArr3.length > 0) {
                q06Var3.parseFrom(bArr3);
            }
            s06Var.f409492f = q06Var3;
        }
        return 0;
    }
}
