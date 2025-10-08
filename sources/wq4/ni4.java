package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ni4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public g86 f405668d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f405669e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f405670f;

    /* renamed from: g, reason: collision with root package name */
    public String f405671g;

    /* renamed from: h, reason: collision with root package name */
    public jh5 f405672h;

    /* renamed from: i, reason: collision with root package name */
    public bp3 f405673i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ni4)) {
            return false;
        }
        ni4 ni4Var = (ni4) fVar;
        return oy0.f.a(this.f405668d, ni4Var.f405668d) && oy0.f.a(this.f405669e, ni4Var.f405669e) && oy0.f.a(this.f405670f, ni4Var.f405670f) && oy0.f.a(this.f405671g, ni4Var.f405671g) && oy0.f.a(this.f405672h, ni4Var.f405672h) && oy0.f.a(this.f405673i, ni4Var.f405673i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405669e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g86 g86Var = this.f405668d;
            if (g86Var != null) {
                aVar.i(1, g86Var.computeSize());
                this.f405668d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f405670f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f405671g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            jh5 jh5Var = this.f405672h;
            if (jh5Var != null) {
                aVar.i(5, jh5Var.computeSize());
                this.f405672h.writeFields(aVar);
            }
            bp3 bp3Var = this.f405673i;
            if (bp3Var != null) {
                aVar.i(6, bp3Var.computeSize());
                this.f405673i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g86 g86Var2 = this.f405668d;
            int i17 = (g86Var2 != null ? 0 + gl5.a.i(1, g86Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            String str3 = this.f405670f;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f405671g;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            jh5 jh5Var2 = this.f405672h;
            if (jh5Var2 != null) {
                i17 += gl5.a.i(5, jh5Var2.computeSize());
            }
            bp3 bp3Var2 = this.f405673i;
            return bp3Var2 != null ? i17 + gl5.a.i(6, bp3Var2.computeSize()) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ni4 ni4Var = (ni4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    g86 g86Var3 = new g86();
                    if (bArr2 != null && bArr2.length > 0) {
                        g86Var3.parseFrom(bArr2);
                    }
                    ni4Var.f405668d = g86Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    g86 g86Var4 = new g86();
                    if (bArr3 != null && bArr3.length > 0) {
                        g86Var4.parseFrom(bArr3);
                    }
                    ni4Var.f405669e.add(g86Var4);
                }
                return 0;
            case 3:
                ni4Var.f405670f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ni4Var.f405671g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    jh5 jh5Var3 = new jh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        jh5Var3.parseFrom(bArr4);
                    }
                    ni4Var.f405672h = jh5Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    bp3 bp3Var3 = new bp3();
                    if (bArr5 != null && bArr5.length > 0) {
                        bp3Var3.parseFrom(bArr5);
                    }
                    ni4Var.f405673i = bp3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
