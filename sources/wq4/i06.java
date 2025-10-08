package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class i06 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public h06 f401223d;

    /* renamed from: e */
    public h06 f401224e;

    /* renamed from: f */
    public h06 f401225f;

    /* renamed from: g */
    public int f401226g;

    /* renamed from: h */
    public int f401227h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i06)) {
            return false;
        }
        i06 i06Var = (i06) fVar;
        return oy0.f.a(this.f401223d, i06Var.f401223d) && oy0.f.a(this.f401224e, i06Var.f401224e) && oy0.f.a(this.f401225f, i06Var.f401225f) && oy0.f.a(Integer.valueOf(this.f401226g), Integer.valueOf(i06Var.f401226g)) && oy0.f.a(Integer.valueOf(this.f401227h), Integer.valueOf(i06Var.f401227h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h06 h06Var = this.f401223d;
            if (h06Var != null) {
                aVar.i(1, h06Var.computeSize());
                this.f401223d.writeFields(aVar);
            }
            h06 h06Var2 = this.f401224e;
            if (h06Var2 != null) {
                aVar.i(2, h06Var2.computeSize());
                this.f401224e.writeFields(aVar);
            }
            h06 h06Var3 = this.f401225f;
            if (h06Var3 != null) {
                aVar.i(3, h06Var3.computeSize());
                this.f401225f.writeFields(aVar);
            }
            aVar.e(4, this.f401226g);
            aVar.e(5, this.f401227h);
            return 0;
        }
        if (i16 == 1) {
            h06 h06Var4 = this.f401223d;
            int i17 = h06Var4 != null ? 0 + gl5.a.i(1, h06Var4.computeSize()) : 0;
            h06 h06Var5 = this.f401224e;
            if (h06Var5 != null) {
                i17 += gl5.a.i(2, h06Var5.computeSize());
            }
            h06 h06Var6 = this.f401225f;
            if (h06Var6 != null) {
                i17 += gl5.a.i(3, h06Var6.computeSize());
            }
            return i17 + gl5.a.e(4, this.f401226g) + gl5.a.e(5, this.f401227h);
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
        i06 i06Var = (i06) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                h06 h06Var7 = new h06();
                if (bArr != null && bArr.length > 0) {
                    h06Var7.parseFrom(bArr);
                }
                i06Var.f401223d = h06Var7;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                h06 h06Var8 = new h06();
                if (bArr2 != null && bArr2.length > 0) {
                    h06Var8.parseFrom(bArr2);
                }
                i06Var.f401224e = h06Var8;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                i06Var.f401226g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            i06Var.f401227h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            h06 h06Var9 = new h06();
            if (bArr3 != null && bArr3.length > 0) {
                h06Var9.parseFrom(bArr3);
            }
            i06Var.f401225f = h06Var9;
        }
        return 0;
    }
}
