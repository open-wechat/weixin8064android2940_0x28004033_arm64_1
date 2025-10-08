package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class ix extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public o00 f241121d;

    /* renamed from: e, reason: collision with root package name */
    public ow f241122e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f241123f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayMap f241124g = new ArrayMap();

    static {
        new ix();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ix)) {
            return false;
        }
        ix ixVar = (ix) fVar;
        return oy0.f.a(this.BaseResponse, ixVar.BaseResponse) && oy0.f.a(this.f241121d, ixVar.f241121d) && oy0.f.a(this.f241122e, ixVar.f241122e) && oy0.f.a(this.f241123f, ixVar.f241123f);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return hasFieldNumber(1) ? this.BaseResponse : new wq4.kd();
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f241124g.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ix();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241123f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.BaseResponse != null && hasFieldNumber(1)) {
                aVar.i(1, this.BaseResponse.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            if (this.f241121d != null && hasFieldNumber(1001)) {
                aVar.i(1001, this.f241121d.computeSize());
                this.f241121d.writeFields(aVar);
            }
            if (this.f241122e != null && hasFieldNumber(1002)) {
                aVar.i(1002, this.f241122e.computeSize());
                this.f241122e.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            if (this.BaseResponse != null && hasFieldNumber(1)) {
                i17 = 0 + gl5.a.i(1, this.BaseResponse.computeSize());
            }
            if (this.f241121d != null && hasFieldNumber(1001)) {
                i17 += gl5.a.i(1001, this.f241121d.computeSize());
            }
            if (this.f241122e != null && hasFieldNumber(1002)) {
                i17 += gl5.a.i(1002, this.f241122e.computeSize());
            }
            return i17 + gl5.a.g(2, 8, linkedList);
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
        ArrayMap arrayMap = this.f241124g;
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
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                hx hxVar = new hx();
                if (bArr2 != null && bArr2.length > 0) {
                    hxVar.parseFrom(bArr2);
                }
                linkedList.add(hxVar);
            }
            arrayMap.put(2, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 1001) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                o00 o00Var = new o00();
                if (bArr3 != null && bArr3.length > 0) {
                    o00Var.parseFrom(bArr3);
                }
                this.f241121d = o00Var;
            }
            arrayMap.put(1001, Boolean.TRUE);
            return 0;
        }
        if (iIntValue != 1002) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            ow owVar = new ow();
            if (bArr4 != null && bArr4.length > 0) {
                owVar.parseFrom(bArr4);
            }
            this.f241122e = owVar;
        }
        arrayMap.put(1002, Boolean.TRUE);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ix) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f241124g.put(1, Boolean.TRUE);
        return this;
    }
}
