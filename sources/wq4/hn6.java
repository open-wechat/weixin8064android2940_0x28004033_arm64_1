package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class hn6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400925d;

    /* renamed from: e, reason: collision with root package name */
    public String f400926e;

    /* renamed from: f, reason: collision with root package name */
    public nn6 f400927f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f400928g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hn6)) {
            return false;
        }
        hn6 hn6Var = (hn6) fVar;
        return oy0.f.a(this.BaseRequest, hn6Var.BaseRequest) && oy0.f.a(this.f400925d, hn6Var.f400925d) && oy0.f.a(this.f400926e, hn6Var.f400926e) && oy0.f.a(this.f400927f, hn6Var.f400927f) && oy0.f.a(this.f400928g, hn6Var.f400928g);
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
            String str = this.f400925d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400926e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            nn6 nn6Var = this.f400927f;
            if (nn6Var != null) {
                aVar.i(4, nn6Var.computeSize());
                this.f400927f.writeFields(aVar);
            }
            aVar.g(5, 8, this.f400928g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f400925d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f400926e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            nn6 nn6Var2 = this.f400927f;
            if (nn6Var2 != null) {
                i17 += gl5.a.i(4, nn6Var2.computeSize());
            }
            return i17 + gl5.a.g(5, 8, this.f400928g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f400928g.clear();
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
        hn6 hn6Var = (hn6) objArr[1];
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
                hn6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            hn6Var.f400925d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hn6Var.f400926e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                nn6 nn6Var3 = new nn6();
                if (bArr3 != null && bArr3.length > 0) {
                    nn6Var3.parseFrom(bArr3);
                }
                hn6Var.f400927f = nn6Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            gn6 gn6Var = new gn6();
            if (bArr4 != null && bArr4.length > 0) {
                gn6Var.parseFrom(bArr4);
            }
            hn6Var.f400928g.add(gn6Var);
        }
        return 0;
    }
}
