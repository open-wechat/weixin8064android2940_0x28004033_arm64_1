package ks1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c f293903d;

    /* renamed from: e, reason: collision with root package name */
    public j f293904e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f293905f;

    /* renamed from: g, reason: collision with root package name */
    public int f293906g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f293907h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f293903d, gVar.f293903d) && oy0.f.a(this.f293904e, gVar.f293904e) && oy0.f.a(Boolean.valueOf(this.f293905f), Boolean.valueOf(gVar.f293905f)) && oy0.f.a(Integer.valueOf(this.f293906g), Integer.valueOf(gVar.f293906g)) && oy0.f.a(Boolean.valueOf(this.f293907h), Boolean.valueOf(gVar.f293907h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c cVar = this.f293903d;
            if (cVar != null) {
                aVar.i(1, cVar.computeSize());
                this.f293903d.writeFields(aVar);
            }
            j jVar = this.f293904e;
            if (jVar != null) {
                aVar.i(2, jVar.computeSize());
                this.f293904e.writeFields(aVar);
            }
            aVar.a(3, this.f293905f);
            aVar.e(4, this.f293906g);
            aVar.a(5, this.f293907h);
            return 0;
        }
        if (i16 == 1) {
            c cVar2 = this.f293903d;
            int i17 = cVar2 != null ? 0 + gl5.a.i(1, cVar2.computeSize()) : 0;
            j jVar2 = this.f293904e;
            if (jVar2 != null) {
                i17 += gl5.a.i(2, jVar2.computeSize());
            }
            return i17 + gl5.a.a(3, this.f293905f) + gl5.a.e(4, this.f293906g) + gl5.a.a(5, this.f293907h);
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
        g gVar = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                c cVar3 = new c();
                if (bArr != null && bArr.length > 0) {
                    cVar3.parseFrom(bArr);
                }
                gVar.f293903d = cVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                gVar.f293905f = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                gVar.f293906g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            gVar.f293907h = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            j jVar3 = new j();
            if (bArr2 != null && bArr2.length > 0) {
                jVar3.parseFrom(bArr2);
            }
            gVar.f293904e = jVar3;
        }
        return 0;
    }
}
