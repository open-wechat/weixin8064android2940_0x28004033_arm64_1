package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class fg extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f399031d;

    /* renamed from: e, reason: collision with root package name */
    public long f399032e;

    /* renamed from: f, reason: collision with root package name */
    public String f399033f;

    /* renamed from: g, reason: collision with root package name */
    public int f399034g;

    /* renamed from: h, reason: collision with root package name */
    public int f399035h;

    /* renamed from: i, reason: collision with root package name */
    public long f399036i;

    /* renamed from: m, reason: collision with root package name */
    public long f399037m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fg)) {
            return false;
        }
        fg fgVar = (fg) fVar;
        return oy0.f.a(this.BaseRequest, fgVar.BaseRequest) && oy0.f.a(Long.valueOf(this.f399031d), Long.valueOf(fgVar.f399031d)) && oy0.f.a(Long.valueOf(this.f399032e), Long.valueOf(fgVar.f399032e)) && oy0.f.a(this.f399033f, fgVar.f399033f) && oy0.f.a(Integer.valueOf(this.f399034g), Integer.valueOf(fgVar.f399034g)) && oy0.f.a(Integer.valueOf(this.f399035h), Integer.valueOf(fgVar.f399035h)) && oy0.f.a(Long.valueOf(this.f399036i), Long.valueOf(fgVar.f399036i)) && oy0.f.a(Long.valueOf(this.f399037m), Long.valueOf(fgVar.f399037m));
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
            aVar.h(2, this.f399031d);
            aVar.h(3, this.f399032e);
            String str = this.f399033f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f399034g);
            aVar.e(6, this.f399035h);
            aVar.h(7, this.f399036i);
            aVar.h(8, this.f399037m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f399031d) + gl5.a.h(3, this.f399032e);
            String str2 = this.f399033f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.e(5, this.f399034g) + gl5.a.e(6, this.f399035h) + gl5.a.h(7, this.f399036i) + gl5.a.h(8, this.f399037m);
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
        fg fgVar = (fg) objArr[1];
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
                    fgVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                fgVar.f399031d = aVar3.i(iIntValue);
                return 0;
            case 3:
                fgVar.f399032e = aVar3.i(iIntValue);
                return 0;
            case 4:
                fgVar.f399033f = aVar3.k(iIntValue);
                return 0;
            case 5:
                fgVar.f399034g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fgVar.f399035h = aVar3.g(iIntValue);
                return 0;
            case 7:
                fgVar.f399036i = aVar3.i(iIntValue);
                return 0;
            case 8:
                fgVar.f399037m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
