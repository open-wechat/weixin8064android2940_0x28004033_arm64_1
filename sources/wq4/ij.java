package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ij extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401632d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f401633e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f401634f;

    /* renamed from: g, reason: collision with root package name */
    public String f401635g;

    /* renamed from: h, reason: collision with root package name */
    public double f401636h;

    /* renamed from: i, reason: collision with root package name */
    public double f401637i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ij)) {
            return false;
        }
        ij ijVar = (ij) fVar;
        return oy0.f.a(this.BaseRequest, ijVar.BaseRequest) && oy0.f.a(this.f401632d, ijVar.f401632d) && oy0.f.a(this.f401633e, ijVar.f401633e) && oy0.f.a(Integer.valueOf(this.f401634f), Integer.valueOf(ijVar.f401634f)) && oy0.f.a(this.f401635g, ijVar.f401635g) && oy0.f.a(Double.valueOf(this.f401636h), Double.valueOf(ijVar.f401636h)) && oy0.f.a(Double.valueOf(this.f401637i), Double.valueOf(ijVar.f401637i));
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
            String str = this.f401632d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f401633e);
            aVar.e(4, this.f401634f);
            String str2 = this.f401635g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.c(6, this.f401636h);
            aVar.c(7, this.f401637i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f401632d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iG = i17 + gl5.a.g(3, 1, this.f401633e) + gl5.a.e(4, this.f401634f);
            String str4 = this.f401635g;
            if (str4 != null) {
                iG += gl5.a.j(5, str4);
            }
            return iG + gl5.a.c(6, this.f401636h) + gl5.a.c(7, this.f401637i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f401633e.clear();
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
        ij ijVar = (ij) objArr[1];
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
                    ijVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ijVar.f401632d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ijVar.f401633e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                ijVar.f401634f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ijVar.f401635g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ijVar.f401636h = aVar3.e(iIntValue);
                return 0;
            case 7:
                ijVar.f401637i = aVar3.e(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
