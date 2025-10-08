package e64;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219005d;

    /* renamed from: e, reason: collision with root package name */
    public q f219006e;

    /* renamed from: f, reason: collision with root package name */
    public String f219007f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f219008g;

    /* renamed from: h, reason: collision with root package name */
    public long f219009h;

    /* renamed from: i, reason: collision with root package name */
    public int f219010i;

    /* renamed from: m, reason: collision with root package name */
    public String f219011m;

    /* renamed from: n, reason: collision with root package name */
    public String f219012n;

    /* renamed from: o, reason: collision with root package name */
    public String f219013o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f219005d, bVar.f219005d) && oy0.f.a(this.f219006e, bVar.f219006e) && oy0.f.a(this.f219007f, bVar.f219007f) && oy0.f.a(Boolean.valueOf(this.f219008g), Boolean.valueOf(bVar.f219008g)) && oy0.f.a(Long.valueOf(this.f219009h), Long.valueOf(bVar.f219009h)) && oy0.f.a(Integer.valueOf(this.f219010i), Integer.valueOf(bVar.f219010i)) && oy0.f.a(this.f219011m, bVar.f219011m) && oy0.f.a(this.f219012n, bVar.f219012n) && oy0.f.a(this.f219013o, bVar.f219013o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219005d;
            if (str != null) {
                aVar.j(1, str);
            }
            q qVar = this.f219006e;
            if (qVar != null) {
                aVar.i(2, qVar.computeSize());
                this.f219006e.writeFields(aVar);
            }
            String str2 = this.f219007f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f219008g);
            aVar.h(5, this.f219009h);
            aVar.e(6, this.f219010i);
            String str3 = this.f219011m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f219012n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f219013o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f219005d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            q qVar2 = this.f219006e;
            if (qVar2 != null) {
                iJ += gl5.a.i(2, qVar2.computeSize());
            }
            String str7 = this.f219007f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iA = iJ + gl5.a.a(4, this.f219008g) + gl5.a.h(5, this.f219009h) + gl5.a.e(6, this.f219010i);
            String str8 = this.f219011m;
            if (str8 != null) {
                iA += gl5.a.j(7, str8);
            }
            String str9 = this.f219012n;
            if (str9 != null) {
                iA += gl5.a.j(8, str9);
            }
            String str10 = this.f219013o;
            return str10 != null ? iA + gl5.a.j(9, str10) : iA;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bVar.f219005d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    q qVar3 = new q();
                    if (bArr != null && bArr.length > 0) {
                        qVar3.parseFrom(bArr);
                    }
                    bVar.f219006e = qVar3;
                }
                return 0;
            case 3:
                bVar.f219007f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bVar.f219008g = aVar3.c(iIntValue);
                return 0;
            case 5:
                bVar.f219009h = aVar3.i(iIntValue);
                return 0;
            case 6:
                bVar.f219010i = aVar3.g(iIntValue);
                return 0;
            case 7:
                bVar.f219011m = aVar3.k(iIntValue);
                return 0;
            case 8:
                bVar.f219012n = aVar3.k(iIntValue);
                return 0;
            case 9:
                bVar.f219013o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
