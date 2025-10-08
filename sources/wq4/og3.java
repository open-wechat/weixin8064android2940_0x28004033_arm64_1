package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class og3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f406538d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f406539e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f406540f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f406541g;

    /* renamed from: h, reason: collision with root package name */
    public int f406542h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof og3)) {
            return false;
        }
        og3 og3Var = (og3) fVar;
        return oy0.f.a(this.BaseRequest, og3Var.BaseRequest) && oy0.f.a(this.f406538d, og3Var.f406538d) && oy0.f.a(Boolean.valueOf(this.f406539e), Boolean.valueOf(og3Var.f406539e)) && oy0.f.a(this.f406540f, og3Var.f406540f) && oy0.f.a(Integer.valueOf(this.f406541g), Integer.valueOf(og3Var.f406541g)) && oy0.f.a(Integer.valueOf(this.f406542h), Integer.valueOf(og3Var.f406542h));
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
            String str = this.f406538d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f406539e);
            aVar.g(4, 1, this.f406540f);
            aVar.e(5, this.f406541g);
            aVar.e(6, this.f406542h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f406538d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.a(3, this.f406539e) + gl5.a.g(4, 1, this.f406540f) + gl5.a.e(5, this.f406541g) + gl5.a.e(6, this.f406542h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f406540f.clear();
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
        og3 og3Var = (og3) objArr[1];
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
                    og3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                og3Var.f406538d = aVar3.k(iIntValue);
                return 0;
            case 3:
                og3Var.f406539e = aVar3.c(iIntValue);
                return 0;
            case 4:
                og3Var.f406540f.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                og3Var.f406541g = aVar3.g(iIntValue);
                return 0;
            case 6:
                og3Var.f406542h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
