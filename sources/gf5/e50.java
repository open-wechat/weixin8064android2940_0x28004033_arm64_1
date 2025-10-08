package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes4.dex */
public class e50 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f239523d;

    /* renamed from: e, reason: collision with root package name */
    public d50 f239524e;

    /* renamed from: f, reason: collision with root package name */
    public String f239525f;

    /* renamed from: g, reason: collision with root package name */
    public e5 f239526g;

    /* renamed from: h, reason: collision with root package name */
    public int f239527h;

    /* renamed from: i, reason: collision with root package name */
    public x5 f239528i;

    /* renamed from: m, reason: collision with root package name */
    public String f239529m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayMap f239530n = new ArrayMap();

    static {
        new e50();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e50)) {
            return false;
        }
        e50 e50Var = (e50) fVar;
        return oy0.f.a(this.BaseResponse, e50Var.BaseResponse) && oy0.f.a(this.f239523d, e50Var.f239523d) && oy0.f.a(this.f239524e, e50Var.f239524e) && oy0.f.a(this.f239525f, e50Var.f239525f) && oy0.f.a(this.f239526g, e50Var.f239526g) && oy0.f.a(Integer.valueOf(this.f239527h), Integer.valueOf(e50Var.f239527h)) && oy0.f.a(this.f239528i, e50Var.f239528i) && oy0.f.a(this.f239529m, e50Var.f239529m);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return hasFieldNumber(1) ? this.BaseResponse : new wq4.kd();
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f239530n.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.BaseResponse != null && hasFieldNumber(1)) {
                aVar.i(1, this.BaseResponse.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            if (this.f239523d != null && hasFieldNumber(2)) {
                aVar.j(2, this.f239523d);
            }
            if (this.f239524e != null && hasFieldNumber(3)) {
                aVar.i(3, this.f239524e.computeSize());
                this.f239524e.writeFields(aVar);
            }
            if (this.f239525f != null && hasFieldNumber(4)) {
                aVar.j(4, this.f239525f);
            }
            if (this.f239526g != null && hasFieldNumber(5)) {
                aVar.i(5, this.f239526g.computeSize());
                this.f239526g.writeFields(aVar);
            }
            if (hasFieldNumber(6)) {
                aVar.e(6, this.f239527h);
            }
            if (this.f239528i != null && hasFieldNumber(8)) {
                aVar.i(8, this.f239528i.computeSize());
                this.f239528i.writeFields(aVar);
            }
            if (this.f239529m != null && hasFieldNumber(1000)) {
                aVar.j(1000, this.f239529m);
            }
            return 0;
        }
        if (i16 == 1) {
            if (this.BaseResponse != null && hasFieldNumber(1)) {
                i17 = 0 + gl5.a.i(1, this.BaseResponse.computeSize());
            }
            if (this.f239523d != null && hasFieldNumber(2)) {
                i17 += gl5.a.j(2, this.f239523d);
            }
            if (this.f239524e != null && hasFieldNumber(3)) {
                i17 += gl5.a.i(3, this.f239524e.computeSize());
            }
            if (this.f239525f != null && hasFieldNumber(4)) {
                i17 += gl5.a.j(4, this.f239525f);
            }
            if (this.f239526g != null && hasFieldNumber(5)) {
                i17 += gl5.a.i(5, this.f239526g.computeSize());
            }
            if (hasFieldNumber(6)) {
                i17 += gl5.a.e(6, this.f239527h);
            }
            if (this.f239528i != null && hasFieldNumber(8)) {
                i17 += gl5.a.i(8, this.f239528i.computeSize());
            }
            return (this.f239529m == null || !hasFieldNumber(1000)) ? i17 : i17 + gl5.a.j(1000, this.f239529m);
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
        ArrayMap arrayMap = this.f239530n;
        if (iIntValue == 8) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                x5 x5Var = new x5();
                if (bArr != null && bArr.length > 0) {
                    x5Var.parseFrom(bArr);
                }
                this.f239528i = x5Var;
            }
            arrayMap.put(8, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 1000) {
            this.f239529m = aVar3.k(iIntValue);
            arrayMap.put(1000, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    wq4.kd kdVar = new wq4.kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar.parseFrom(bArr2);
                    }
                    this.BaseResponse = kdVar;
                }
                arrayMap.put(1, Boolean.TRUE);
                return 0;
            case 2:
                this.f239523d = aVar3.k(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    d50 d50Var = new d50();
                    if (bArr3 != null && bArr3.length > 0) {
                        d50Var.parseFrom(bArr3);
                    }
                    this.f239524e = d50Var;
                }
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                this.f239525f = aVar3.k(iIntValue);
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    e5 e5Var = new e5();
                    if (bArr4 != null && bArr4.length > 0) {
                        e5Var.parseFrom(bArr4);
                    }
                    this.f239526g = e5Var;
                }
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                this.f239527h = aVar3.g(iIntValue);
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (e50) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f239530n.put(1, Boolean.TRUE);
        return this;
    }
}
