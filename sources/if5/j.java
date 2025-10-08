package if5;

import java.util.Collection;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f269848d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f269849e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f269850f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f269851g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public String f269852h = "";

    /* renamed from: i, reason: collision with root package name */
    public c f269853i = c.f269816m;

    /* renamed from: m, reason: collision with root package name */
    public i f269854m = i.f269843h;

    static {
        new j();
    }

    public j b(Collection collection) {
        this.f269851g.addAll(collection);
        return this;
    }

    public j c(Collection collection) {
        this.f269849e.addAll(collection);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(Integer.valueOf(this.f269848d), Integer.valueOf(jVar.f269848d)) && oy0.f.a(this.f269849e, jVar.f269849e) && oy0.f.a(Integer.valueOf(this.f269850f), Integer.valueOf(jVar.f269850f)) && oy0.f.a(this.f269851g, jVar.f269851g) && oy0.f.a(this.f269852h, jVar.f269852h) && oy0.f.a(this.f269853i, jVar.f269853i) && oy0.f.a(this.f269854m, jVar.f269854m);
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public j parseFrom(byte[] bArr) {
        return (j) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f269851g;
        LinkedList linkedList2 = this.f269849e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f269848d);
            aVar.g(2, 8, linkedList2);
            aVar.e(3, this.f269850f);
            aVar.g(4, 8, linkedList);
            String str = this.f269852h;
            if (str != null) {
                aVar.j(5, str);
            }
            c cVar = this.f269853i;
            if (cVar != null) {
                aVar.i(6, cVar.computeSize());
                this.f269853i.writeFields(aVar);
            }
            i iVar = this.f269854m;
            if (iVar != null) {
                aVar.i(7, iVar.computeSize());
                this.f269854m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f269848d) + 0 + gl5.a.g(2, 8, linkedList2) + gl5.a.e(3, this.f269850f) + gl5.a.g(4, 8, linkedList);
            String str2 = this.f269852h;
            if (str2 != null) {
                iE += gl5.a.j(5, str2);
            }
            c cVar2 = this.f269853i;
            if (cVar2 != null) {
                iE += gl5.a.i(6, cVar2.computeSize());
            }
            i iVar2 = this.f269854m;
            return iVar2 != null ? iE + gl5.a.i(7, iVar2.computeSize()) : iE;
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
                this.f269848d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    g gVar = new g();
                    if (bArr != null && bArr.length > 0) {
                        gVar.parseFrom(bArr);
                    }
                    linkedList2.add(gVar);
                }
                return 0;
            case 3:
                this.f269850f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    b bVar = new b();
                    if (bArr2 != null && bArr2.length > 0) {
                        bVar.parseFrom(bArr2);
                    }
                    linkedList.add(bVar);
                }
                return 0;
            case 5:
                this.f269852h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    c cVar3 = new c();
                    if (bArr3 != null && bArr3.length > 0) {
                        cVar3.parseFrom(bArr3);
                    }
                    this.f269853i = cVar3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    i iVar3 = new i();
                    if (bArr4 != null && bArr4.length > 0) {
                        iVar3.parseFrom(bArr4);
                    }
                    this.f269854m = iVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
