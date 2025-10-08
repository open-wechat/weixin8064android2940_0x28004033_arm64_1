package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ch extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f238992d;

    /* renamed from: e */
    public long f238993e;

    /* renamed from: f */
    public String f238994f;

    /* renamed from: g */
    public vf f238995g;

    /* renamed from: h */
    public bh f238996h;

    /* renamed from: m */
    public int f238998m;

    /* renamed from: n */
    public long f238999n;

    /* renamed from: i */
    public final LinkedList f238997i = new LinkedList();

    /* renamed from: o */
    public final boolean[] f239000o = new boolean[9];

    static {
        new ch();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ch parseFrom(byte[] bArr) {
        return (ch) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ch)) {
            return false;
        }
        ch chVar = (ch) fVar;
        return oy0.f.a(this.f238992d, chVar.f238992d) && oy0.f.a(Long.valueOf(this.f238993e), Long.valueOf(chVar.f238993e)) && oy0.f.a(this.f238994f, chVar.f238994f) && oy0.f.a(this.f238995g, chVar.f238995g) && oy0.f.a(this.f238996h, chVar.f238996h) && oy0.f.a(this.f238997i, chVar.f238997i) && oy0.f.a(Integer.valueOf(this.f238998m), Integer.valueOf(chVar.f238998m)) && oy0.f.a(Long.valueOf(this.f238999n), Long.valueOf(chVar.f238999n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ch();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238997i;
        int iE = 0;
        boolean[] zArr = this.f239000o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238992d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f238993e);
            }
            String str2 = this.f238994f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            vf vfVar = this.f238995g;
            if (vfVar != null && zArr[4]) {
                aVar.i(4, vfVar.computeSize());
                this.f238995g.writeFields(aVar);
            }
            bh bhVar = this.f238996h;
            if (bhVar != null && zArr[5]) {
                aVar.e(5, bhVar.f238612d);
            }
            aVar.g(6, 8, linkedList);
            if (zArr[7]) {
                aVar.e(7, this.f238998m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f238999n);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f238992d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f238993e);
            }
            String str4 = this.f238994f;
            if (str4 != null && zArr[3]) {
                iE += gl5.a.j(3, str4);
            }
            vf vfVar2 = this.f238995g;
            if (vfVar2 != null && zArr[4]) {
                iE += gl5.a.i(4, vfVar2.computeSize());
            }
            bh bhVar2 = this.f238996h;
            if (bhVar2 != null && zArr[5]) {
                iE += gl5.a.e(5, bhVar2.f238612d);
            }
            int iG = iE + gl5.a.g(6, 8, linkedList);
            if (zArr[7]) {
                iG += gl5.a.e(7, this.f238998m);
            }
            return zArr[8] ? iG + gl5.a.h(8, this.f238999n) : iG;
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
        switch (iIntValue) {
            case 1:
                this.f238992d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238993e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238994f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    vf vfVar3 = new vf();
                    if (bArr != null && bArr.length > 0) {
                        vfVar3.parseFrom(bArr);
                    }
                    this.f238995g = vfVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                int iG2 = aVar3.g(iIntValue);
                this.f238996h = iG2 != 0 ? iG2 != 1 ? iG2 != 2 ? null : bh.Accept : bh.Apply : bh.Unknown;
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    vg vgVar = new vg();
                    if (bArr2 != null && bArr2.length > 0) {
                        vgVar.parseFrom(bArr2);
                    }
                    linkedList.add(vgVar);
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f238998m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238999n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
