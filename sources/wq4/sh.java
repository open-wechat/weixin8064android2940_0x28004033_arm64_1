package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sh extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f409866d;

    /* renamed from: e, reason: collision with root package name */
    public String f409867e;

    /* renamed from: f, reason: collision with root package name */
    public String f409868f;

    /* renamed from: g, reason: collision with root package name */
    public long f409869g;

    /* renamed from: h, reason: collision with root package name */
    public int f409870h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sh)) {
            return false;
        }
        sh shVar = (sh) fVar;
        return oy0.f.a(this.BaseRequest, shVar.BaseRequest) && oy0.f.a(Long.valueOf(this.f409866d), Long.valueOf(shVar.f409866d)) && oy0.f.a(this.f409867e, shVar.f409867e) && oy0.f.a(this.f409868f, shVar.f409868f) && oy0.f.a(Long.valueOf(this.f409869g), Long.valueOf(shVar.f409869g)) && oy0.f.a(Integer.valueOf(this.f409870h), Integer.valueOf(shVar.f409870h));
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
            aVar.h(2, this.f409866d);
            String str = this.f409867e;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f409868f;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.h(18, this.f409869g);
            aVar.e(22, this.f409870h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f409866d);
            String str3 = this.f409867e;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            String str4 = this.f409868f;
            if (str4 != null) {
                i17 += gl5.a.j(5, str4);
            }
            return i17 + gl5.a.h(18, this.f409869g) + gl5.a.e(22, this.f409870h);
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
        sh shVar = (sh) objArr[1];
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
                shVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            shVar.f409866d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            shVar.f409867e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            shVar.f409868f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 18) {
            shVar.f409869g = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 22) {
            return -1;
        }
        shVar.f409870h = aVar3.g(iIntValue);
        return 0;
    }
}
