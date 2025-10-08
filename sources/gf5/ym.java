package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ym extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246416d;

    /* renamed from: e, reason: collision with root package name */
    public int f246417e;

    /* renamed from: f, reason: collision with root package name */
    public int f246418f;

    /* renamed from: h, reason: collision with root package name */
    public int f246420h;

    /* renamed from: i, reason: collision with root package name */
    public jn f246421i;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f246419g = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f246422m = new boolean[81];

    static {
        new ym();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ym parseFrom(byte[] bArr) {
        return (ym) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ym)) {
            return false;
        }
        ym ymVar = (ym) fVar;
        return oy0.f.a(Integer.valueOf(this.f246416d), Integer.valueOf(ymVar.f246416d)) && oy0.f.a(Integer.valueOf(this.f246417e), Integer.valueOf(ymVar.f246417e)) && oy0.f.a(Integer.valueOf(this.f246418f), Integer.valueOf(ymVar.f246418f)) && oy0.f.a(this.f246419g, ymVar.f246419g) && oy0.f.a(Integer.valueOf(this.f246420h), Integer.valueOf(ymVar.f246420h)) && oy0.f.a(this.f246421i, ymVar.f246421i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ym();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246419g;
        boolean[] zArr = this.f246422m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246416d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246417e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246418f);
            }
            aVar.g(4, 8, linkedList);
            if (zArr[5]) {
                aVar.e(5, this.f246420h);
            }
            jn jnVar = this.f246421i;
            if (jnVar != null && zArr[80]) {
                aVar.i(80, jnVar.computeSize());
                this.f246421i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246416d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f246417e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f246418f);
            }
            int iG = iE + gl5.a.g(4, 8, linkedList);
            if (zArr[5]) {
                iG += gl5.a.e(5, this.f246420h);
            }
            jn jnVar2 = this.f246421i;
            return (jnVar2 == null || !zArr[80]) ? iG : iG + gl5.a.i(80, jnVar2.computeSize());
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
            this.f246416d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246417e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246418f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                a9 a9Var = new a9();
                if (bArr != null && bArr.length > 0) {
                    a9Var.parseFrom(bArr);
                }
                linkedList.add(a9Var);
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue == 5) {
            this.f246420h = aVar3.g(iIntValue);
            zArr[5] = true;
            return 0;
        }
        if (iIntValue != 80) {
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
            this.f246421i = jnVar3;
        }
        zArr[80] = true;
        return 0;
    }
}
