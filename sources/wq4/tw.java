package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tw extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411109d;

    /* renamed from: e, reason: collision with root package name */
    public ig f411110e;

    /* renamed from: f, reason: collision with root package name */
    public o7 f411111f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tw)) {
            return false;
        }
        tw twVar = (tw) fVar;
        return oy0.f.a(this.BaseResponse, twVar.BaseResponse) && oy0.f.a(this.f411109d, twVar.f411109d) && oy0.f.a(this.f411110e, twVar.f411110e) && oy0.f.a(this.f411111f, twVar.f411111f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f411109d;
            if (str != null) {
                aVar.j(2, str);
            }
            ig igVar = this.f411110e;
            if (igVar != null) {
                aVar.i(3, igVar.computeSize());
                this.f411110e.writeFields(aVar);
            }
            o7 o7Var = this.f411111f;
            if (o7Var != null) {
                aVar.i(4, o7Var.computeSize());
                this.f411111f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f411109d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            ig igVar2 = this.f411110e;
            if (igVar2 != null) {
                i17 += gl5.a.i(3, igVar2.computeSize());
            }
            o7 o7Var2 = this.f411111f;
            return o7Var2 != null ? i17 + gl5.a.i(4, o7Var2.computeSize()) : i17;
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
        tw twVar = (tw) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                twVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            twVar.f411109d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                ig igVar3 = new ig();
                if (bArr2 != null && bArr2.length > 0) {
                    igVar3.parseFrom(bArr2);
                }
                twVar.f411110e = igVar3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            o7 o7Var3 = new o7();
            if (bArr3 != null && bArr3.length > 0) {
                o7Var3.parseFrom(bArr3);
            }
            twVar.f411111f = o7Var3;
        }
        return 0;
    }
}
