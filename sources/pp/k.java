package pp;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class k extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f329308d;

    /* renamed from: e, reason: collision with root package name */
    public String f329309e;

    /* renamed from: f, reason: collision with root package name */
    public String f329310f;

    /* renamed from: g, reason: collision with root package name */
    public String f329311g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(this.BaseRequest, kVar.BaseRequest) && oy0.f.a(this.f329308d, kVar.f329308d) && oy0.f.a(this.f329309e, kVar.f329309e) && oy0.f.a(this.f329310f, kVar.f329310f) && oy0.f.a(this.f329311g, kVar.f329311g);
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
            String str = this.f329308d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f329309e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f329310f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f329311g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f329308d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f329309e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f329310f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f329311g;
            return str8 != null ? i17 + gl5.a.j(5, str8) : i17;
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
        k kVar = (k) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                kVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            kVar.f329308d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            kVar.f329309e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            kVar.f329310f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        kVar.f329311g = aVar3.k(iIntValue);
        return 0;
    }
}
