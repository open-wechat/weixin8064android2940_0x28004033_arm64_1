package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ag extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238299d;

    /* renamed from: e, reason: collision with root package name */
    public int f238300e;

    /* renamed from: f, reason: collision with root package name */
    public int f238301f;

    /* renamed from: g, reason: collision with root package name */
    public int f238302g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f238303h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238304i = new boolean[6];

    static {
        new ag();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ag parseFrom(byte[] bArr) {
        return (ag) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ag)) {
            return false;
        }
        ag agVar = (ag) fVar;
        return oy0.f.a(Integer.valueOf(this.f238299d), Integer.valueOf(agVar.f238299d)) && oy0.f.a(Integer.valueOf(this.f238300e), Integer.valueOf(agVar.f238300e)) && oy0.f.a(Integer.valueOf(this.f238301f), Integer.valueOf(agVar.f238301f)) && oy0.f.a(Integer.valueOf(this.f238302g), Integer.valueOf(agVar.f238302g)) && oy0.f.a(this.f238303h, agVar.f238303h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ag();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238303h;
        boolean[] zArr = this.f238304i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238299d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238300e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238301f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238302g);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238299d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f238300e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f238301f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f238302g);
            }
            return iE + gl5.a.g(5, 8, linkedList);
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
            this.f238299d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238300e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238301f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f238302g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            e70 e70Var = new e70();
            if (bArr != null && bArr.length > 0) {
                e70Var.parseFrom(bArr);
            }
            linkedList.add(e70Var);
        }
        zArr[5] = true;
        return 0;
    }
}
