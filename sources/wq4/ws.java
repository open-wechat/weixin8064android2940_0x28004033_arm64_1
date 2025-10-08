package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ws extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413666d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f413667e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f413668f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public w35 f413669g;

    /* renamed from: h, reason: collision with root package name */
    public w35 f413670h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ws)) {
            return false;
        }
        ws wsVar = (ws) fVar;
        return oy0.f.a(this.BaseResponse, wsVar.BaseResponse) && oy0.f.a(this.f413666d, wsVar.f413666d) && oy0.f.a(Boolean.valueOf(this.f413667e), Boolean.valueOf(wsVar.f413667e)) && oy0.f.a(this.f413668f, wsVar.f413668f) && oy0.f.a(this.f413669g, wsVar.f413669g) && oy0.f.a(this.f413670h, wsVar.f413670h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413668f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f413666d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f413667e);
            aVar.g(4, 8, linkedList);
            w35 w35Var = this.f413669g;
            if (w35Var != null) {
                aVar.i(5, w35Var.computeSize());
                this.f413669g.writeFields(aVar);
            }
            w35 w35Var2 = this.f413670h;
            if (w35Var2 != null) {
                aVar.i(6, w35Var2.computeSize());
                this.f413670h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f413666d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iA = i17 + gl5.a.a(3, this.f413667e) + gl5.a.g(4, 8, linkedList);
            w35 w35Var3 = this.f413669g;
            if (w35Var3 != null) {
                iA += gl5.a.i(5, w35Var3.computeSize());
            }
            w35 w35Var4 = this.f413670h;
            return w35Var4 != null ? iA + gl5.a.i(6, w35Var4.computeSize()) : iA;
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
        ws wsVar = (ws) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    wsVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                wsVar.f413666d = aVar3.k(iIntValue);
                return 0;
            case 3:
                wsVar.f413667e = aVar3.c(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    g45 g45Var = new g45();
                    if (bArr3 != null && bArr3.length > 0) {
                        g45Var.parseFrom(bArr3);
                    }
                    wsVar.f413668f.add(g45Var);
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    w35 w35Var5 = new w35();
                    if (bArr4 != null && bArr4.length > 0) {
                        w35Var5.parseFrom(bArr4);
                    }
                    wsVar.f413669g = w35Var5;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    w35 w35Var6 = new w35();
                    if (bArr5 != null && bArr5.length > 0) {
                        w35Var6.parseFrom(bArr5);
                    }
                    wsVar.f413670h = w35Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
