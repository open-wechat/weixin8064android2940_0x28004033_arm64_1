package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class aa extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394560d;

    /* renamed from: e, reason: collision with root package name */
    public do4 f394561e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f394562f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f394563g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aa)) {
            return false;
        }
        aa aaVar = (aa) fVar;
        return oy0.f.a(this.f394560d, aaVar.f394560d) && oy0.f.a(this.f394561e, aaVar.f394561e) && oy0.f.a(this.f394562f, aaVar.f394562f) && oy0.f.a(this.f394563g, aaVar.f394563g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394560d;
            if (str != null) {
                aVar.j(1, str);
            }
            do4 do4Var = this.f394561e;
            if (do4Var != null) {
                aVar.i(2, do4Var.computeSize());
                this.f394561e.writeFields(aVar);
            }
            aVar.g(3, 8, this.f394562f);
            String str2 = this.f394563g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f394560d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            do4 do4Var2 = this.f394561e;
            if (do4Var2 != null) {
                iJ += gl5.a.i(2, do4Var2.computeSize());
            }
            int iG = iJ + gl5.a.g(3, 8, this.f394562f);
            String str4 = this.f394563g;
            return str4 != null ? iG + gl5.a.j(4, str4) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f394562f.clear();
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
        aa aaVar = (aa) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            aaVar.f394560d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                do4 do4Var3 = new do4();
                if (bArr2 != null && bArr2.length > 0) {
                    do4Var3.parseFrom(bArr2);
                }
                aaVar.f394561e = do4Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            aaVar.f394563g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            do4 do4Var4 = new do4();
            if (bArr3 != null && bArr3.length > 0) {
                do4Var4.parseFrom(bArr3);
            }
            aaVar.f394562f.add(do4Var4);
        }
        return 0;
    }
}
