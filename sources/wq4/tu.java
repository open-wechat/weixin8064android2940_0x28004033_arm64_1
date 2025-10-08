package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class tu extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411051d;

    /* renamed from: e, reason: collision with root package name */
    public String f411052e;

    /* renamed from: f, reason: collision with root package name */
    public int f411053f;

    /* renamed from: g, reason: collision with root package name */
    public pl3 f411054g;

    /* renamed from: h, reason: collision with root package name */
    public yh5 f411055h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tu)) {
            return false;
        }
        tu tuVar = (tu) fVar;
        return oy0.f.a(this.BaseResponse, tuVar.BaseResponse) && oy0.f.a(this.f411051d, tuVar.f411051d) && oy0.f.a(this.f411052e, tuVar.f411052e) && oy0.f.a(Integer.valueOf(this.f411053f), Integer.valueOf(tuVar.f411053f)) && oy0.f.a(this.f411054g, tuVar.f411054g) && oy0.f.a(this.f411055h, tuVar.f411055h);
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
            String str = this.f411051d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f411052e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f411053f);
            pl3 pl3Var = this.f411054g;
            if (pl3Var != null) {
                aVar.i(5, pl3Var.computeSize());
                this.f411054g.writeFields(aVar);
            }
            yh5 yh5Var = this.f411055h;
            if (yh5Var != null) {
                aVar.i(6, yh5Var.computeSize());
                this.f411055h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f411051d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f411052e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f411053f);
            pl3 pl3Var2 = this.f411054g;
            if (pl3Var2 != null) {
                iE += gl5.a.i(5, pl3Var2.computeSize());
            }
            yh5 yh5Var2 = this.f411055h;
            return yh5Var2 != null ? iE + gl5.a.i(6, yh5Var2.computeSize()) : iE;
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
        tu tuVar = (tu) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    tuVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                tuVar.f411051d = aVar3.k(iIntValue);
                return 0;
            case 3:
                tuVar.f411052e = aVar3.k(iIntValue);
                return 0;
            case 4:
                tuVar.f411053f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    pl3 pl3Var3 = new pl3();
                    if (bArr2 != null && bArr2.length > 0) {
                        pl3Var3.parseFrom(bArr2);
                    }
                    tuVar.f411054g = pl3Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    yh5 yh5Var3 = new yh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        yh5Var3.parseFrom(bArr3);
                    }
                    tuVar.f411055h = yh5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
