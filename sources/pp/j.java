package pp;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class j extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f329304d;

    /* renamed from: e, reason: collision with root package name */
    public String f329305e;

    /* renamed from: f, reason: collision with root package name */
    public int f329306f;

    /* renamed from: g, reason: collision with root package name */
    public String f329307g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(this.BaseResponse, jVar.BaseResponse) && oy0.f.a(Boolean.valueOf(this.f329304d), Boolean.valueOf(jVar.f329304d)) && oy0.f.a(this.f329305e, jVar.f329305e) && oy0.f.a(Integer.valueOf(this.f329306f), Integer.valueOf(jVar.f329306f)) && oy0.f.a(this.f329307g, jVar.f329307g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.a(2, this.f329304d);
            String str = this.f329305e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f329306f);
            String str2 = this.f329307g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.a(2, this.f329304d);
            String str3 = this.f329305e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f329306f);
            String str4 = this.f329307g;
            return str4 != null ? iE + gl5.a.j(5, str4) : iE;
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
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                jVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            jVar.f329304d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            jVar.f329305e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            jVar.f329306f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        jVar.f329307g = aVar3.k(iIntValue);
        return 0;
    }
}
