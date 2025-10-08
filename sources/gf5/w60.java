package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public v60 f245736d;

    /* renamed from: e, reason: collision with root package name */
    public int f245737e;

    /* renamed from: f, reason: collision with root package name */
    public String f245738f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f245739g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245740h = new boolean[7];

    static {
        new w60();
    }

    public v60 b() {
        return this.f245740h[3] ? this.f245736d : new v60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public w60 parseFrom(byte[] bArr) {
        return (w60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w60)) {
            return false;
        }
        w60 w60Var = (w60) fVar;
        return oy0.f.a(this.f245736d, w60Var.f245736d) && oy0.f.a(Integer.valueOf(this.f245737e), Integer.valueOf(w60Var.f245737e)) && oy0.f.a(this.f245738f, w60Var.f245738f) && oy0.f.a(this.f245739g, w60Var.f245739g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245739g;
        boolean[] zArr = this.f245740h;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            v60 v60Var = this.f245736d;
            if (v60Var != null && zArr[3]) {
                aVar.i(3, v60Var.computeSize());
                this.f245736d.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245737e);
            }
            String str = this.f245738f;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            aVar.g(6, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            v60 v60Var2 = this.f245736d;
            if (v60Var2 != null && zArr[3]) {
                iJ = 0 + gl5.a.i(3, v60Var2.computeSize());
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f245737e);
            }
            String str2 = this.f245738f;
            if (str2 != null && zArr[5]) {
                iJ += gl5.a.j(5, str2);
            }
            return iJ + gl5.a.g(6, 1, linkedList);
        }
        if (i16 == 2) {
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f245737e = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue == 5) {
                this.f245738f = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            }
            if (iIntValue != 6) {
                return -1;
            }
            linkedList.add(aVar3.k(iIntValue));
            zArr[6] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            v60 v60Var3 = new v60();
            if (bArr != null && bArr.length > 0) {
                v60Var3.parseFrom(bArr);
            }
            this.f245736d = v60Var3;
        }
        zArr[3] = true;
        return 0;
    }
}
