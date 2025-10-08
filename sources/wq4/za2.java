package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class za2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f415882d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public FinderContact f415883e;

    /* renamed from: f, reason: collision with root package name */
    public mh4 f415884f;

    /* renamed from: g, reason: collision with root package name */
    public j6 f415885g;

    /* renamed from: h, reason: collision with root package name */
    public gz5 f415886h;

    /* renamed from: i, reason: collision with root package name */
    public long f415887i;

    /* renamed from: m, reason: collision with root package name */
    public g81 f415888m;

    /* renamed from: n, reason: collision with root package name */
    public g81 f415889n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof za2)) {
            return false;
        }
        za2 za2Var = (za2) fVar;
        return oy0.f.a(this.BaseResponse, za2Var.BaseResponse) && oy0.f.a(this.f415882d, za2Var.f415882d) && oy0.f.a(this.f415883e, za2Var.f415883e) && oy0.f.a(this.f415884f, za2Var.f415884f) && oy0.f.a(this.f415885g, za2Var.f415885g) && oy0.f.a(this.f415886h, za2Var.f415886h) && oy0.f.a(Long.valueOf(this.f415887i), Long.valueOf(za2Var.f415887i)) && oy0.f.a(this.f415888m, za2Var.f415888m) && oy0.f.a(this.f415889n, za2Var.f415889n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415882d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            FinderContact finderContact = this.f415883e;
            if (finderContact != null) {
                aVar.i(3, finderContact.computeSize());
                this.f415883e.writeFields(aVar);
            }
            mh4 mh4Var = this.f415884f;
            if (mh4Var != null) {
                aVar.i(21, mh4Var.computeSize());
                this.f415884f.writeFields(aVar);
            }
            j6 j6Var = this.f415885g;
            if (j6Var != null) {
                aVar.i(22, j6Var.computeSize());
                this.f415885g.writeFields(aVar);
            }
            gz5 gz5Var = this.f415886h;
            if (gz5Var != null) {
                aVar.i(23, gz5Var.computeSize());
                this.f415886h.writeFields(aVar);
            }
            aVar.h(27, this.f415887i);
            g81 g81Var = this.f415888m;
            if (g81Var != null) {
                aVar.i(28, g81Var.computeSize());
                this.f415888m.writeFields(aVar);
            }
            g81 g81Var2 = this.f415889n;
            if (g81Var2 != null) {
                aVar.i(29, g81Var2.computeSize());
                this.f415889n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            FinderContact finderContact2 = this.f415883e;
            if (finderContact2 != null) {
                i17 += gl5.a.i(3, finderContact2.computeSize());
            }
            mh4 mh4Var2 = this.f415884f;
            if (mh4Var2 != null) {
                i17 += gl5.a.i(21, mh4Var2.computeSize());
            }
            j6 j6Var2 = this.f415885g;
            if (j6Var2 != null) {
                i17 += gl5.a.i(22, j6Var2.computeSize());
            }
            gz5 gz5Var2 = this.f415886h;
            if (gz5Var2 != null) {
                i17 += gl5.a.i(23, gz5Var2.computeSize());
            }
            int iH = i17 + gl5.a.h(27, this.f415887i);
            g81 g81Var3 = this.f415888m;
            if (g81Var3 != null) {
                iH += gl5.a.i(28, g81Var3.computeSize());
            }
            g81 g81Var4 = this.f415889n;
            return g81Var4 != null ? iH + gl5.a.i(29, g81Var4.computeSize()) : iH;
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
        za2 za2Var = (za2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                za2Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                FinderObject finderObject = new FinderObject();
                if (bArr3 != null && bArr3.length > 0) {
                    finderObject.parseFrom(bArr3);
                }
                za2Var.f415882d.add(finderObject);
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                FinderContact finderContact3 = new FinderContact();
                if (bArr4 != null && bArr4.length > 0) {
                    finderContact3.parseFrom(bArr4);
                }
                za2Var.f415883e = finderContact3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 21:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    mh4 mh4Var3 = new mh4();
                    if (bArr5 != null && bArr5.length > 0) {
                        mh4Var3.parseFrom(bArr5);
                    }
                    za2Var.f415884f = mh4Var3;
                }
                return 0;
            case 22:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    j6 j6Var3 = new j6();
                    if (bArr6 != null && bArr6.length > 0) {
                        j6Var3.parseFrom(bArr6);
                    }
                    za2Var.f415885g = j6Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    gz5 gz5Var3 = new gz5();
                    if (bArr7 != null && bArr7.length > 0) {
                        gz5Var3.parseFrom(bArr7);
                    }
                    za2Var.f415886h = gz5Var3;
                }
                return 0;
            default:
                switch (iIntValue) {
                    case 27:
                        za2Var.f415887i = aVar3.i(iIntValue);
                        return 0;
                    case 28:
                        LinkedList linkedListJ7 = aVar3.j(iIntValue);
                        int size7 = linkedListJ7.size();
                        for (int i36 = 0; i36 < size7; i36++) {
                            byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                            g81 g81Var5 = new g81();
                            if (bArr8 != null && bArr8.length > 0) {
                                g81Var5.parseFrom(bArr8);
                            }
                            za2Var.f415888m = g81Var5;
                        }
                        return 0;
                    case 29:
                        LinkedList linkedListJ8 = aVar3.j(iIntValue);
                        int size8 = linkedListJ8.size();
                        for (int i37 = 0; i37 < size8; i37++) {
                            byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                            g81 g81Var6 = new g81();
                            if (bArr9 != null && bArr9.length > 0) {
                                g81Var6.parseFrom(bArr9);
                            }
                            za2Var.f415889n = g81Var6;
                        }
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
