package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fu extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399376d;

    /* renamed from: e, reason: collision with root package name */
    public String f399377e;

    /* renamed from: f, reason: collision with root package name */
    public String f399378f;

    /* renamed from: g, reason: collision with root package name */
    public int f399379g;

    /* renamed from: h, reason: collision with root package name */
    public String f399380h;

    /* renamed from: i, reason: collision with root package name */
    public String f399381i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fu)) {
            return false;
        }
        fu fuVar = (fu) fVar;
        return oy0.f.a(this.BaseRequest, fuVar.BaseRequest) && oy0.f.a(this.f399376d, fuVar.f399376d) && oy0.f.a(this.f399377e, fuVar.f399377e) && oy0.f.a(this.f399378f, fuVar.f399378f) && oy0.f.a(Integer.valueOf(this.f399379g), Integer.valueOf(fuVar.f399379g)) && oy0.f.a(this.f399380h, fuVar.f399380h) && oy0.f.a(this.f399381i, fuVar.f399381i);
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
            String str = this.f399376d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399377e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f399378f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f399379g);
            String str4 = this.f399380h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f399381i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f399376d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f399377e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f399378f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            int iE = i17 + gl5.a.e(5, this.f399379g);
            String str9 = this.f399380h;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f399381i;
            return str10 != null ? iE + gl5.a.j(7, str10) : iE;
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
        fu fuVar = (fu) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    fuVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                fuVar.f399376d = aVar3.k(iIntValue);
                return 0;
            case 3:
                fuVar.f399377e = aVar3.k(iIntValue);
                return 0;
            case 4:
                fuVar.f399378f = aVar3.k(iIntValue);
                return 0;
            case 5:
                fuVar.f399379g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fuVar.f399380h = aVar3.k(iIntValue);
                return 0;
            case 7:
                fuVar.f399381i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
