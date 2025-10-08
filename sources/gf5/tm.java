package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244734d;

    /* renamed from: e, reason: collision with root package name */
    public int f244735e;

    /* renamed from: g, reason: collision with root package name */
    public String f244737g;

    /* renamed from: h, reason: collision with root package name */
    public jn f244738h;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f244736f = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f244739i = new boolean[51];

    static {
        new tm();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tm parseFrom(byte[] bArr) {
        return (tm) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tm)) {
            return false;
        }
        tm tmVar = (tm) fVar;
        return oy0.f.a(Integer.valueOf(this.f244734d), Integer.valueOf(tmVar.f244734d)) && oy0.f.a(Integer.valueOf(this.f244735e), Integer.valueOf(tmVar.f244735e)) && oy0.f.a(this.f244736f, tmVar.f244736f) && oy0.f.a(this.f244737g, tmVar.f244737g) && oy0.f.a(this.f244738h, tmVar.f244738h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tm();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244736f;
        boolean[] zArr = this.f244739i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244734d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244735e);
            }
            aVar.g(3, 8, linkedList);
            String str = this.f244737g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            jn jnVar = this.f244738h;
            if (jnVar != null && zArr[50]) {
                aVar.i(50, jnVar.computeSize());
                this.f244738h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244734d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f244735e);
            }
            int iG = iE + gl5.a.g(3, 8, linkedList);
            String str2 = this.f244737g;
            if (str2 != null && zArr[4]) {
                iG += gl5.a.j(4, str2);
            }
            jn jnVar2 = this.f244738h;
            return (jnVar2 == null || !zArr[50]) ? iG : iG + gl5.a.i(50, jnVar2.computeSize());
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
            this.f244734d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244735e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                p2 p2Var = new p2();
                if (bArr != null && bArr.length > 0) {
                    p2Var.parseFrom(bArr);
                }
                linkedList.add(p2Var);
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f244737g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 50) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            jn jnVar3 = new jn();
            if (bArr2 != null && bArr2.length > 0) {
                jnVar3.parseFrom(bArr2);
            }
            this.f244738h = jnVar3;
        }
        zArr[50] = true;
        return 0;
    }
}
