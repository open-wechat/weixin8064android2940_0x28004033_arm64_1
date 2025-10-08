package xg3;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class e extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f423424d;

    /* renamed from: e, reason: collision with root package name */
    public String f423425e;

    /* renamed from: f, reason: collision with root package name */
    public String f423426f;

    /* renamed from: g, reason: collision with root package name */
    public String f423427g;

    /* renamed from: h, reason: collision with root package name */
    public String f423428h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.BaseRequest, eVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f423424d), Integer.valueOf(eVar.f423424d)) && oy0.f.a(this.f423425e, eVar.f423425e) && oy0.f.a(this.f423426f, eVar.f423426f) && oy0.f.a(this.f423427g, eVar.f423427g) && oy0.f.a(this.f423428h, eVar.f423428h);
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
            aVar.e(2, this.f423424d);
            String str = this.f423425e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f423426f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f423427g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f423428h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f423424d);
            String str5 = this.f423425e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f423426f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f423427g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f423428h;
            return str8 != null ? i17 + gl5.a.j(6, str8) : i17;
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
        e eVar = (e) objArr[1];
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
                    eVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                eVar.f423424d = aVar3.g(iIntValue);
                return 0;
            case 3:
                eVar.f423425e = aVar3.k(iIntValue);
                return 0;
            case 4:
                eVar.f423426f = aVar3.k(iIntValue);
                return 0;
            case 5:
                eVar.f423427g = aVar3.k(iIntValue);
                return 0;
            case 6:
                eVar.f423428h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
