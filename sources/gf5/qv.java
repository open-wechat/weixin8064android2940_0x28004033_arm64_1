package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243807d;

    /* renamed from: e, reason: collision with root package name */
    public String f243808e;

    /* renamed from: f, reason: collision with root package name */
    public int f243809f;

    /* renamed from: g, reason: collision with root package name */
    public cd f243810g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243811h = new boolean[5];

    static {
        new qv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qv parseFrom(byte[] bArr) {
        return (qv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qv)) {
            return false;
        }
        qv qvVar = (qv) fVar;
        return oy0.f.a(this.f243807d, qvVar.f243807d) && oy0.f.a(this.f243808e, qvVar.f243808e) && oy0.f.a(Integer.valueOf(this.f243809f), Integer.valueOf(qvVar.f243809f)) && oy0.f.a(this.f243810g, qvVar.f243810g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f243811h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243807d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243808e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243809f);
            }
            cd cdVar = this.f243810g;
            if (cdVar != null && zArr[4]) {
                aVar.i(4, cdVar.computeSize());
                this.f243810g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f243807d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f243808e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f243809f);
            }
            cd cdVar2 = this.f243810g;
            return (cdVar2 == null || !zArr[4]) ? iE : iE + gl5.a.i(4, cdVar2.computeSize());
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
            this.f243807d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243808e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243809f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            cd cdVar3 = new cd();
            if (bArr != null && bArr.length > 0) {
                cdVar3.parseFrom(bArr);
            }
            this.f243810g = cdVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
