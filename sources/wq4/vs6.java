package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vs6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f412805d;

    /* renamed from: e, reason: collision with root package name */
    public int f412806e;

    /* renamed from: f, reason: collision with root package name */
    public SnsObject f412807f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f412808g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public String f412809h;

    /* renamed from: i, reason: collision with root package name */
    public String f412810i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vs6)) {
            return false;
        }
        vs6 vs6Var = (vs6) fVar;
        return oy0.f.a(Long.valueOf(this.f412805d), Long.valueOf(vs6Var.f412805d)) && oy0.f.a(Integer.valueOf(this.f412806e), Integer.valueOf(vs6Var.f412806e)) && oy0.f.a(this.f412807f, vs6Var.f412807f) && oy0.f.a(this.f412808g, vs6Var.f412808g) && oy0.f.a(this.f412809h, vs6Var.f412809h) && oy0.f.a(this.f412810i, vs6Var.f412810i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412808g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f412805d);
            aVar.e(2, this.f412806e);
            SnsObject snsObject = this.f412807f;
            if (snsObject != null) {
                aVar.i(3, snsObject.computeSize());
                this.f412807f.writeFields(aVar);
            }
            aVar.g(4, 3, linkedList);
            String str = this.f412809h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f412810i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f412805d) + 0 + gl5.a.e(2, this.f412806e);
            SnsObject snsObject2 = this.f412807f;
            if (snsObject2 != null) {
                iH += gl5.a.i(3, snsObject2.computeSize());
            }
            int iG = iH + gl5.a.g(4, 3, linkedList);
            String str3 = this.f412809h;
            if (str3 != null) {
                iG += gl5.a.j(5, str3);
            }
            String str4 = this.f412810i;
            return str4 != null ? iG + gl5.a.j(6, str4) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        vs6 vs6Var = (vs6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vs6Var.f412805d = aVar3.i(iIntValue);
                return 0;
            case 2:
                vs6Var.f412806e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    SnsObject snsObject3 = new SnsObject();
                    if (bArr2 != null && bArr2.length > 0) {
                        snsObject3.parseFrom(bArr2);
                    }
                    vs6Var.f412807f = snsObject3;
                }
                return 0;
            case 4:
                vs6Var.f412808g.add(Long.valueOf(aVar3.i(iIntValue)));
                return 0;
            case 5:
                vs6Var.f412809h = aVar3.k(iIntValue);
                return 0;
            case 6:
                vs6Var.f412810i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
