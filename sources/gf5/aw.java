package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class aw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238393d;

    /* renamed from: e, reason: collision with root package name */
    public zv f238394e;

    /* renamed from: f, reason: collision with root package name */
    public int f238395f;

    /* renamed from: g, reason: collision with root package name */
    public int f238396g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f238397h = new boolean[5];

    static {
        new aw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public aw parseFrom(byte[] bArr) {
        return (aw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aw)) {
            return false;
        }
        aw awVar = (aw) fVar;
        return oy0.f.a(this.f238393d, awVar.f238393d) && oy0.f.a(this.f238394e, awVar.f238394e) && oy0.f.a(Integer.valueOf(this.f238395f), Integer.valueOf(awVar.f238395f)) && oy0.f.a(Integer.valueOf(this.f238396g), Integer.valueOf(awVar.f238396g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new aw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f238397h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238393d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            zv zvVar = this.f238394e;
            if (zvVar != null && zArr[2]) {
                aVar.i(2, zvVar.computeSize());
                this.f238394e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238395f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238396g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f238393d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            zv zvVar2 = this.f238394e;
            if (zvVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, zvVar2.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f238395f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f238396g) : iE;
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
        if (iIntValue == 1) {
            this.f238393d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f238395f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f238396g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            zv zvVar3 = new zv();
            if (bArr != null && bArr.length > 0) {
                zvVar3.parseFrom(bArr);
            }
            this.f238394e = zvVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
