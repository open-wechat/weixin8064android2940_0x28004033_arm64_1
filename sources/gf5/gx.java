package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class gx extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public int f240463e;

    /* renamed from: f, reason: collision with root package name */
    public int f240464f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f240465g;

    /* renamed from: h, reason: collision with root package name */
    public ow f240466h;

    /* renamed from: i, reason: collision with root package name */
    public jx f240467i;

    /* renamed from: m, reason: collision with root package name */
    public jx f240468m;

    /* renamed from: n, reason: collision with root package name */
    public jx f240469n;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f240462d = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayMap f240470o = new ArrayMap();

    static {
        new gx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gx parseFrom(byte[] bArr) {
        return (gx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gx)) {
            return false;
        }
        gx gxVar = (gx) fVar;
        return oy0.f.a(this.BaseResponse, gxVar.BaseResponse) && oy0.f.a(this.f240462d, gxVar.f240462d) && oy0.f.a(Integer.valueOf(this.f240463e), Integer.valueOf(gxVar.f240463e)) && oy0.f.a(Integer.valueOf(this.f240464f), Integer.valueOf(gxVar.f240464f)) && oy0.f.a(Boolean.valueOf(this.f240465g), Boolean.valueOf(gxVar.f240465g)) && oy0.f.a(this.f240466h, gxVar.f240466h) && oy0.f.a(this.f240467i, gxVar.f240467i) && oy0.f.a(this.f240468m, gxVar.f240468m) && oy0.f.a(this.f240469n, gxVar.f240469n);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return hasFieldNumber(1) ? this.BaseResponse : new wq4.kd();
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f240470o.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240462d;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.BaseResponse != null && hasFieldNumber(1)) {
                aVar.i(1, this.BaseResponse.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            if (hasFieldNumber(4)) {
                aVar.e(4, this.f240463e);
            }
            if (hasFieldNumber(5)) {
                aVar.e(5, this.f240464f);
            }
            if (hasFieldNumber(6)) {
                aVar.a(6, this.f240465g);
            }
            if (this.f240466h != null && hasFieldNumber(7)) {
                aVar.i(7, this.f240466h.computeSize());
                this.f240466h.writeFields(aVar);
            }
            if (this.f240467i != null && hasFieldNumber(102)) {
                aVar.i(102, this.f240467i.computeSize());
                this.f240467i.writeFields(aVar);
            }
            if (this.f240468m != null && hasFieldNumber(103)) {
                aVar.i(103, this.f240468m.computeSize());
                this.f240468m.writeFields(aVar);
            }
            if (this.f240469n != null && hasFieldNumber(104)) {
                aVar.i(104, this.f240469n.computeSize());
                this.f240469n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            if (this.BaseResponse != null && hasFieldNumber(1)) {
                i17 = 0 + gl5.a.i(1, this.BaseResponse.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList);
            if (hasFieldNumber(4)) {
                iG += gl5.a.e(4, this.f240463e);
            }
            if (hasFieldNumber(5)) {
                iG += gl5.a.e(5, this.f240464f);
            }
            if (hasFieldNumber(6)) {
                iG += gl5.a.a(6, this.f240465g);
            }
            if (this.f240466h != null && hasFieldNumber(7)) {
                iG += gl5.a.i(7, this.f240466h.computeSize());
            }
            if (this.f240467i != null && hasFieldNumber(102)) {
                iG += gl5.a.i(102, this.f240467i.computeSize());
            }
            if (this.f240468m != null && hasFieldNumber(103)) {
                iG += gl5.a.i(103, this.f240468m.computeSize());
            }
            return (this.f240469n == null || !hasFieldNumber(104)) ? iG : iG + gl5.a.i(104, this.f240469n.computeSize());
        }
        if (i16 == 2) {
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
        ArrayMap arrayMap = this.f240470o;
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                wq4.kd kdVar = new wq4.kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar.parseFrom(bArr);
                }
                this.BaseResponse = kdVar;
            }
            arrayMap.put(1, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                jx jxVar = new jx();
                if (bArr2 != null && bArr2.length > 0) {
                    jxVar.parseFrom(bArr2);
                }
                linkedList.add(jxVar);
            }
            arrayMap.put(3, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 4) {
            this.f240463e = aVar3.g(iIntValue);
            arrayMap.put(4, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 5) {
            this.f240464f = aVar3.g(iIntValue);
            arrayMap.put(5, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 6) {
            this.f240465g = aVar3.c(iIntValue);
            arrayMap.put(6, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 7) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                ow owVar = new ow();
                if (bArr3 != null && bArr3.length > 0) {
                    owVar.parseFrom(bArr3);
                }
                this.f240466h = owVar;
            }
            arrayMap.put(7, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 102:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    jx jxVar2 = new jx();
                    if (bArr4 != null && bArr4.length > 0) {
                        jxVar2.parseFrom(bArr4);
                    }
                    this.f240467i = jxVar2;
                }
                arrayMap.put(102, Boolean.TRUE);
                return 0;
            case 103:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    jx jxVar3 = new jx();
                    if (bArr5 != null && bArr5.length > 0) {
                        jxVar3.parseFrom(bArr5);
                    }
                    this.f240468m = jxVar3;
                }
                arrayMap.put(103, Boolean.TRUE);
                return 0;
            case 104:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    jx jxVar4 = new jx();
                    if (bArr6 != null && bArr6.length > 0) {
                        jxVar4.parseFrom(bArr6);
                    }
                    this.f240469n = jxVar4;
                }
                arrayMap.put(104, Boolean.TRUE);
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f240470o.put(1, Boolean.TRUE);
        return this;
    }
}
