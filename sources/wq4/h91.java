package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h91 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f400622d;

    /* renamed from: e */
    public String f400623e;

    /* renamed from: f */
    public FinderContact f400624f;

    /* renamed from: g */
    public int f400625g;

    /* renamed from: h */
    public int f400626h;

    /* renamed from: i */
    public long f400627i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h91)) {
            return false;
        }
        h91 h91Var = (h91) fVar;
        return oy0.f.a(this.f400622d, h91Var.f400622d) && oy0.f.a(this.f400623e, h91Var.f400623e) && oy0.f.a(this.f400624f, h91Var.f400624f) && oy0.f.a(Integer.valueOf(this.f400625g), Integer.valueOf(h91Var.f400625g)) && oy0.f.a(Integer.valueOf(this.f400626h), Integer.valueOf(h91Var.f400626h)) && oy0.f.a(Long.valueOf(this.f400627i), Long.valueOf(h91Var.f400627i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400622d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400623e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            FinderContact finderContact = this.f400624f;
            if (finderContact != null) {
                aVar.i(3, finderContact.computeSize());
                this.f400624f.writeFields(aVar);
            }
            aVar.e(4, this.f400625g);
            aVar.e(5, this.f400626h);
            aVar.h(6, this.f400627i);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f400622d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f400623e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            FinderContact finderContact2 = this.f400624f;
            if (finderContact2 != null) {
                iJ += gl5.a.i(3, finderContact2.computeSize());
            }
            return iJ + gl5.a.e(4, this.f400625g) + gl5.a.e(5, this.f400626h) + gl5.a.h(6, this.f400627i);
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
        h91 h91Var = (h91) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                h91Var.f400622d = aVar3.k(iIntValue);
                return 0;
            case 2:
                h91Var.f400623e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    FinderContact finderContact3 = new FinderContact();
                    if (bArr != null && bArr.length > 0) {
                        finderContact3.parseFrom(bArr);
                    }
                    h91Var.f400624f = finderContact3;
                }
                return 0;
            case 4:
                h91Var.f400625g = aVar3.g(iIntValue);
                return 0;
            case 5:
                h91Var.f400626h = aVar3.g(iIntValue);
                return 0;
            case 6:
                h91Var.f400627i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
