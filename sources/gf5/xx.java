package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246231d;

    /* renamed from: f, reason: collision with root package name */
    public int f246233f;

    /* renamed from: g, reason: collision with root package name */
    public String f246234g;

    /* renamed from: h, reason: collision with root package name */
    public String f246235h;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f246232e = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f246236i = new boolean[6];

    static {
        new xx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xx parseFrom(byte[] bArr) {
        return (xx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xx)) {
            return false;
        }
        xx xxVar = (xx) fVar;
        return oy0.f.a(Integer.valueOf(this.f246231d), Integer.valueOf(xxVar.f246231d)) && oy0.f.a(this.f246232e, xxVar.f246232e) && oy0.f.a(Integer.valueOf(this.f246233f), Integer.valueOf(xxVar.f246233f)) && oy0.f.a(this.f246234g, xxVar.f246234g) && oy0.f.a(this.f246235h, xxVar.f246235h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246232e;
        boolean[] zArr = this.f246236i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246231d);
            }
            aVar.g(2, 1, linkedList);
            if (zArr[3]) {
                aVar.e(3, this.f246233f);
            }
            String str = this.f246234g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f246235h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = (zArr[1] ? 0 + gl5.a.e(1, this.f246231d) : 0) + gl5.a.g(2, 1, linkedList);
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f246233f);
            }
            String str3 = this.f246234g;
            if (str3 != null && zArr[4]) {
                iE += gl5.a.j(4, str3);
            }
            String str4 = this.f246235h;
            return (str4 == null || !zArr[5]) ? iE : iE + gl5.a.j(5, str4);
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
        if (iIntValue == 1) {
            this.f246231d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            linkedList.add(aVar3.k(iIntValue));
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246233f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f246234g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f246235h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
