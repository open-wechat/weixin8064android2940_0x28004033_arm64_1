package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vg extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public vf f245507d;

    /* renamed from: e, reason: collision with root package name */
    public ug f245508e;

    /* renamed from: f, reason: collision with root package name */
    public String f245509f;

    /* renamed from: g, reason: collision with root package name */
    public String f245510g;

    /* renamed from: h, reason: collision with root package name */
    public long f245511h;

    /* renamed from: i, reason: collision with root package name */
    public String f245512i;

    /* renamed from: m, reason: collision with root package name */
    public int f245513m;

    /* renamed from: n, reason: collision with root package name */
    public int f245514n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f245515o = new boolean[9];

    static {
        new vg();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vg parseFrom(byte[] bArr) {
        return (vg) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vg)) {
            return false;
        }
        vg vgVar = (vg) fVar;
        return oy0.f.a(this.f245507d, vgVar.f245507d) && oy0.f.a(this.f245508e, vgVar.f245508e) && oy0.f.a(this.f245509f, vgVar.f245509f) && oy0.f.a(this.f245510g, vgVar.f245510g) && oy0.f.a(Long.valueOf(this.f245511h), Long.valueOf(vgVar.f245511h)) && oy0.f.a(this.f245512i, vgVar.f245512i) && oy0.f.a(Integer.valueOf(this.f245513m), Integer.valueOf(vgVar.f245513m)) && oy0.f.a(Integer.valueOf(this.f245514n), Integer.valueOf(vgVar.f245514n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f245515o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            vf vfVar = this.f245507d;
            if (vfVar != null && zArr[1]) {
                aVar.i(1, vfVar.computeSize());
                this.f245507d.writeFields(aVar);
            }
            ug ugVar = this.f245508e;
            if (ugVar != null && zArr[2]) {
                aVar.e(2, ugVar.f245053d);
            }
            String str = this.f245509f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f245510g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.h(5, this.f245511h);
            }
            String str3 = this.f245512i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245513m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f245514n);
            }
            return 0;
        }
        if (i16 == 1) {
            vf vfVar2 = this.f245507d;
            if (vfVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, vfVar2.computeSize());
            }
            ug ugVar2 = this.f245508e;
            if (ugVar2 != null && zArr[2]) {
                iE += gl5.a.e(2, ugVar2.f245053d);
            }
            String str4 = this.f245509f;
            if (str4 != null && zArr[3]) {
                iE += gl5.a.j(3, str4);
            }
            String str5 = this.f245510g;
            if (str5 != null && zArr[4]) {
                iE += gl5.a.j(4, str5);
            }
            if (zArr[5]) {
                iE += gl5.a.h(5, this.f245511h);
            }
            String str6 = this.f245512i;
            if (str6 != null && zArr[6]) {
                iE += gl5.a.j(6, str6);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f245513m);
            }
            return zArr[8] ? iE + gl5.a.e(8, this.f245514n) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    vf vfVar3 = new vf();
                    if (bArr != null && bArr.length > 0) {
                        vfVar3.parseFrom(bArr);
                    }
                    this.f245507d = vfVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                int iG = aVar3.g(iIntValue);
                this.f245508e = iG != 1 ? iG != 2 ? null : ug.Video : ug.Audio;
                zArr[2] = true;
                return 0;
            case 3:
                this.f245509f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245510g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245511h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245512i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245513m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245514n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
