package gf5;

import java.util.LinkedList;
import wq4.af0;

/* loaded from: classes4.dex */
public class y2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246274d;

    /* renamed from: e, reason: collision with root package name */
    public String f246275e;

    /* renamed from: f, reason: collision with root package name */
    public String f246276f;

    /* renamed from: g, reason: collision with root package name */
    public String f246277g;

    /* renamed from: h, reason: collision with root package name */
    public String f246278h;

    /* renamed from: i, reason: collision with root package name */
    public af0 f246279i;

    /* renamed from: m, reason: collision with root package name */
    public int f246280m;

    /* renamed from: n, reason: collision with root package name */
    public int f246281n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f246282o = new boolean[9];

    static {
        new y2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y2 parseFrom(byte[] bArr) {
        return (y2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y2)) {
            return false;
        }
        y2 y2Var = (y2) fVar;
        return oy0.f.a(this.f246274d, y2Var.f246274d) && oy0.f.a(this.f246275e, y2Var.f246275e) && oy0.f.a(this.f246276f, y2Var.f246276f) && oy0.f.a(this.f246277g, y2Var.f246277g) && oy0.f.a(this.f246278h, y2Var.f246278h) && oy0.f.a(this.f246279i, y2Var.f246279i) && oy0.f.a(Integer.valueOf(this.f246280m), Integer.valueOf(y2Var.f246280m)) && oy0.f.a(Integer.valueOf(this.f246281n), Integer.valueOf(y2Var.f246281n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f246282o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246274d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f246275e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f246276f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f246277g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f246278h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            af0 af0Var = this.f246279i;
            if (af0Var != null && zArr[6]) {
                aVar.i(6, af0Var.computeSize());
                this.f246279i.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.e(7, this.f246280m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f246281n);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f246274d;
            if (str6 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f246275e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f246276f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f246277g;
            if (str9 != null && zArr[4]) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f246278h;
            if (str10 != null && zArr[5]) {
                iE += gl5.a.j(5, str10);
            }
            af0 af0Var2 = this.f246279i;
            if (af0Var2 != null && zArr[6]) {
                iE += gl5.a.i(6, af0Var2.computeSize());
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f246280m);
            }
            return zArr[8] ? iE + gl5.a.e(8, this.f246281n) : iE;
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
                this.f246274d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246275e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246276f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246277g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246278h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    af0 af0Var3 = new af0();
                    if (bArr != null && bArr.length > 0) {
                        af0Var3.parseFrom(bArr);
                    }
                    this.f246279i = af0Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f246280m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246281n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
