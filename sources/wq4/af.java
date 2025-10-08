package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class af extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f394709d;

    /* renamed from: e, reason: collision with root package name */
    public String f394710e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f394711f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f394712g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof af)) {
            return false;
        }
        af afVar = (af) fVar;
        return oy0.f.a(this.BaseRequest, afVar.BaseRequest) && oy0.f.a(this.f394709d, afVar.f394709d) && oy0.f.a(this.f394710e, afVar.f394710e) && oy0.f.a(this.f394711f, afVar.f394711f) && oy0.f.a(this.f394712g, afVar.f394712g);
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
            String str = this.f394709d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394710e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 1, this.f394711f);
            String str3 = this.f394712g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f394709d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f394710e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iG = i17 + gl5.a.g(4, 1, this.f394711f);
            String str6 = this.f394712g;
            return str6 != null ? iG + gl5.a.j(5, str6) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f394711f.clear();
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
        af afVar = (af) objArr[1];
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
                afVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            afVar.f394709d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            afVar.f394710e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            afVar.f394711f.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        afVar.f394712g = aVar3.k(iIntValue);
        return 0;
    }
}
