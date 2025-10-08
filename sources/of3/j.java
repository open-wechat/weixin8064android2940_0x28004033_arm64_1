package of3;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f319346d;

    /* renamed from: e, reason: collision with root package name */
    public g f319347e;

    /* renamed from: f, reason: collision with root package name */
    public String f319348f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(Integer.valueOf(this.f319346d), Integer.valueOf(jVar.f319346d)) && oy0.f.a(this.f319347e, jVar.f319347e) && oy0.f.a(this.f319348f, jVar.f319348f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f319346d);
            g gVar = this.f319347e;
            if (gVar != null) {
                aVar.i(2, gVar.computeSize());
                this.f319347e.writeFields(aVar);
            }
            String str = this.f319348f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f319346d) + 0;
            g gVar2 = this.f319347e;
            if (gVar2 != null) {
                iE += gl5.a.i(2, gVar2.computeSize());
            }
            String str2 = this.f319348f;
            return str2 != null ? iE + gl5.a.j(3, str2) : iE;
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
            jVar.f319346d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            jVar.f319348f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            g gVar3 = new g();
            if (bArr != null && bArr.length > 0) {
                gVar3.parseFrom(bArr);
            }
            jVar.f319347e = gVar3;
        }
        return 0;
    }
}
