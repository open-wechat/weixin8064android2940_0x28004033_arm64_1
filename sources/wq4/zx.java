package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f416451d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f416452e;

    /* renamed from: f, reason: collision with root package name */
    public wl0 f416453f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zx)) {
            return false;
        }
        zx zxVar = (zx) fVar;
        return oy0.f.a(this.f416451d, zxVar.f416451d) && oy0.f.a(Integer.valueOf(this.f416452e), Integer.valueOf(zxVar.f416452e)) && oy0.f.a(this.f416453f, zxVar.f416453f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f416451d);
            aVar.e(2, this.f416452e);
            wl0 wl0Var = this.f416453f;
            if (wl0Var != null) {
                aVar.i(3, wl0Var.computeSize());
                this.f416453f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f416451d) + 0 + gl5.a.e(2, this.f416452e);
            wl0 wl0Var2 = this.f416453f;
            return wl0Var2 != null ? iG + gl5.a.i(3, wl0Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f416451d.clear();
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
        zx zxVar = (zx) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                fl0 fl0Var = new fl0();
                if (bArr2 != null && bArr2.length > 0) {
                    fl0Var.parseFrom(bArr2);
                }
                zxVar.f416451d.add(fl0Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            zxVar.f416452e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            wl0 wl0Var3 = new wl0();
            if (bArr3 != null && bArr3.length > 0) {
                wl0Var3.parseFrom(bArr3);
            }
            zxVar.f416453f = wl0Var3;
        }
        return 0;
    }
}
