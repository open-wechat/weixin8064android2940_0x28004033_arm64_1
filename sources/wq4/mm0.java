package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class mm0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405019d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f405020e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public long f405021f;

    /* renamed from: g, reason: collision with root package name */
    public long f405022g;

    /* renamed from: h, reason: collision with root package name */
    public String f405023h;

    /* renamed from: i, reason: collision with root package name */
    public String f405024i;

    /* renamed from: m, reason: collision with root package name */
    public long f405025m;

    /* renamed from: n, reason: collision with root package name */
    public String f405026n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mm0)) {
            return false;
        }
        mm0 mm0Var = (mm0) fVar;
        return oy0.f.a(this.f405019d, mm0Var.f405019d) && oy0.f.a(this.f405020e, mm0Var.f405020e) && oy0.f.a(Long.valueOf(this.f405021f), Long.valueOf(mm0Var.f405021f)) && oy0.f.a(Long.valueOf(this.f405022g), Long.valueOf(mm0Var.f405022g)) && oy0.f.a(this.f405023h, mm0Var.f405023h) && oy0.f.a(this.f405024i, mm0Var.f405024i) && oy0.f.a(Long.valueOf(this.f405025m), Long.valueOf(mm0Var.f405025m)) && oy0.f.a(this.f405026n, mm0Var.f405026n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405019d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.f405020e);
            aVar.h(3, this.f405021f);
            aVar.h(4, this.f405022g);
            String str2 = this.f405023h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f405024i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.h(7, this.f405025m);
            String str4 = this.f405026n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f405019d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.g(2, 8, this.f405020e) + gl5.a.h(3, this.f405021f) + gl5.a.h(4, this.f405022g);
            String str6 = this.f405023h;
            if (str6 != null) {
                iJ += gl5.a.j(5, str6);
            }
            String str7 = this.f405024i;
            if (str7 != null) {
                iJ += gl5.a.j(6, str7);
            }
            int iH = iJ + gl5.a.h(7, this.f405025m);
            String str8 = this.f405026n;
            return str8 != null ? iH + gl5.a.j(8, str8) : iH;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405020e.clear();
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
        mm0 mm0Var = (mm0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mm0Var.f405019d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    nm0 nm0Var = new nm0();
                    if (bArr2 != null && bArr2.length > 0) {
                        nm0Var.parseFrom(bArr2);
                    }
                    mm0Var.f405020e.add(nm0Var);
                }
                return 0;
            case 3:
                mm0Var.f405021f = aVar3.i(iIntValue);
                return 0;
            case 4:
                mm0Var.f405022g = aVar3.i(iIntValue);
                return 0;
            case 5:
                mm0Var.f405023h = aVar3.k(iIntValue);
                return 0;
            case 6:
                mm0Var.f405024i = aVar3.k(iIntValue);
                return 0;
            case 7:
                mm0Var.f405025m = aVar3.i(iIntValue);
                return 0;
            case 8:
                mm0Var.f405026n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
