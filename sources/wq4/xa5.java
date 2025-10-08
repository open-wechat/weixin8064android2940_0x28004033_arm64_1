package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xa5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f414167d;

    /* renamed from: e, reason: collision with root package name */
    public String f414168e;

    /* renamed from: f, reason: collision with root package name */
    public String f414169f;

    /* renamed from: g, reason: collision with root package name */
    public int f414170g;

    /* renamed from: h, reason: collision with root package name */
    public String f414171h;

    /* renamed from: i, reason: collision with root package name */
    public String f414172i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xa5)) {
            return false;
        }
        xa5 xa5Var = (xa5) fVar;
        return oy0.f.a(this.BaseRequest, xa5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f414167d), Integer.valueOf(xa5Var.f414167d)) && oy0.f.a(this.f414168e, xa5Var.f414168e) && oy0.f.a(this.f414169f, xa5Var.f414169f) && oy0.f.a(Integer.valueOf(this.f414170g), Integer.valueOf(xa5Var.f414170g)) && oy0.f.a(this.f414171h, xa5Var.f414171h) && oy0.f.a(this.f414172i, xa5Var.f414172i);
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
            aVar.e(2, this.f414167d);
            String str = this.f414168e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f414169f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f414170g);
            String str3 = this.f414171h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f414172i;
            if (str4 != null) {
                aVar.j(100, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f414167d);
            String str5 = this.f414168e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f414169f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            int iE = i17 + gl5.a.e(5, this.f414170g);
            String str7 = this.f414171h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            String str8 = this.f414172i;
            return str8 != null ? iE + gl5.a.j(100, str8) : iE;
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
        xa5 xa5Var = (xa5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            xa5Var.f414172i = aVar3.k(iIntValue);
            return 0;
        }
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
                    xa5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                xa5Var.f414167d = aVar3.g(iIntValue);
                return 0;
            case 3:
                xa5Var.f414168e = aVar3.k(iIntValue);
                return 0;
            case 4:
                xa5Var.f414169f = aVar3.k(iIntValue);
                return 0;
            case 5:
                xa5Var.f414170g = aVar3.g(iIntValue);
                return 0;
            case 6:
                xa5Var.f414171h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
