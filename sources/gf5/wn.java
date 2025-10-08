package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class wn extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public String f245856e;

    /* renamed from: f, reason: collision with root package name */
    public String f245857f;

    /* renamed from: g, reason: collision with root package name */
    public oj f245858g;

    /* renamed from: h, reason: collision with root package name */
    public im f245859h;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f245855d = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f245860i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f245861m = new boolean[7];

    static {
        new wn();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wn parseFrom(byte[] bArr) {
        return (wn) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wn)) {
            return false;
        }
        wn wnVar = (wn) fVar;
        return oy0.f.a(this.f245855d, wnVar.f245855d) && oy0.f.a(this.f245856e, wnVar.f245856e) && oy0.f.a(this.f245857f, wnVar.f245857f) && oy0.f.a(this.f245858g, wnVar.f245858g) && oy0.f.a(this.f245859h, wnVar.f245859h) && oy0.f.a(this.f245860i, wnVar.f245860i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wn();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245860i;
        LinkedList linkedList2 = this.f245855d;
        boolean[] zArr = this.f245861m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList2);
            String str = this.f245856e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f245857f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            oj ojVar = this.f245858g;
            if (ojVar != null && zArr[4]) {
                aVar.i(4, ojVar.computeSize());
                this.f245858g.writeFields(aVar);
            }
            im imVar = this.f245859h;
            if (imVar != null && zArr[5]) {
                aVar.i(5, imVar.computeSize());
                this.f245859h.writeFields(aVar);
            }
            aVar.g(6, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 1, linkedList2) + 0;
            String str3 = this.f245856e;
            if (str3 != null && zArr[2]) {
                iG += gl5.a.j(2, str3);
            }
            String str4 = this.f245857f;
            if (str4 != null && zArr[3]) {
                iG += gl5.a.j(3, str4);
            }
            oj ojVar2 = this.f245858g;
            if (ojVar2 != null && zArr[4]) {
                iG += gl5.a.i(4, ojVar2.computeSize());
            }
            im imVar2 = this.f245859h;
            if (imVar2 != null && zArr[5]) {
                iG += gl5.a.i(5, imVar2.computeSize());
            }
            return iG + gl5.a.g(6, 1, linkedList);
        }
        if (i16 == 2) {
            linkedList2.clear();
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
        switch (iIntValue) {
            case 1:
                linkedList2.add(aVar3.k(iIntValue));
                zArr[1] = true;
                return 0;
            case 2:
                this.f245856e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245857f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oj ojVar3 = new oj();
                    if (bArr != null && bArr.length > 0) {
                        ojVar3.parseFrom(bArr);
                    }
                    this.f245858g = ojVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    im imVar3 = new im();
                    if (bArr2 != null && bArr2.length > 0) {
                        imVar3.parseFrom(bArr2);
                    }
                    this.f245859h = imVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                linkedList.add(aVar3.k(iIntValue));
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
