package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414839d;

    /* renamed from: e, reason: collision with root package name */
    public int f414840e;

    /* renamed from: f, reason: collision with root package name */
    public long f414841f;

    /* renamed from: g, reason: collision with root package name */
    public int f414842g;

    /* renamed from: h, reason: collision with root package name */
    public String f414843h;

    /* renamed from: i, reason: collision with root package name */
    public int f414844i;

    /* renamed from: m, reason: collision with root package name */
    public int f414845m;

    /* renamed from: n, reason: collision with root package name */
    public w16 f414846n;

    /* renamed from: o, reason: collision with root package name */
    public String f414847o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f414848p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f414849q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y16)) {
            return false;
        }
        y16 y16Var = (y16) fVar;
        return oy0.f.a(this.f414839d, y16Var.f414839d) && oy0.f.a(Integer.valueOf(this.f414840e), Integer.valueOf(y16Var.f414840e)) && oy0.f.a(Long.valueOf(this.f414841f), Long.valueOf(y16Var.f414841f)) && oy0.f.a(Integer.valueOf(this.f414842g), Integer.valueOf(y16Var.f414842g)) && oy0.f.a(this.f414843h, y16Var.f414843h) && oy0.f.a(Integer.valueOf(this.f414844i), Integer.valueOf(y16Var.f414844i)) && oy0.f.a(Integer.valueOf(this.f414845m), Integer.valueOf(y16Var.f414845m)) && oy0.f.a(this.f414846n, y16Var.f414846n) && oy0.f.a(this.f414847o, y16Var.f414847o) && oy0.f.a(Boolean.valueOf(this.f414848p), Boolean.valueOf(y16Var.f414848p)) && oy0.f.a(this.f414849q, y16Var.f414849q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414849q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414839d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f414840e);
            aVar.h(3, this.f414841f);
            aVar.e(4, this.f414842g);
            String str2 = this.f414843h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f414844i);
            aVar.e(7, this.f414845m);
            w16 w16Var = this.f414846n;
            if (w16Var != null) {
                aVar.i(8, w16Var.computeSize());
                this.f414846n.writeFields(aVar);
            }
            String str3 = this.f414847o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.a(10, this.f414848p);
            aVar.g(11, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f414839d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f414840e) + gl5.a.h(3, this.f414841f) + gl5.a.e(4, this.f414842g);
            String str5 = this.f414843h;
            if (str5 != null) {
                iJ += gl5.a.j(5, str5);
            }
            int iE = iJ + gl5.a.e(6, this.f414844i) + gl5.a.e(7, this.f414845m);
            w16 w16Var2 = this.f414846n;
            if (w16Var2 != null) {
                iE += gl5.a.i(8, w16Var2.computeSize());
            }
            String str6 = this.f414847o;
            if (str6 != null) {
                iE += gl5.a.j(9, str6);
            }
            return iE + gl5.a.a(10, this.f414848p) + gl5.a.g(11, 1, linkedList);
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
        y16 y16Var = (y16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y16Var.f414839d = aVar3.k(iIntValue);
                return 0;
            case 2:
                y16Var.f414840e = aVar3.g(iIntValue);
                return 0;
            case 3:
                y16Var.f414841f = aVar3.i(iIntValue);
                return 0;
            case 4:
                y16Var.f414842g = aVar3.g(iIntValue);
                return 0;
            case 5:
                y16Var.f414843h = aVar3.k(iIntValue);
                return 0;
            case 6:
                y16Var.f414844i = aVar3.g(iIntValue);
                return 0;
            case 7:
                y16Var.f414845m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    w16 w16Var3 = new w16();
                    if (bArr2 != null && bArr2.length > 0) {
                        w16Var3.parseFrom(bArr2);
                    }
                    y16Var.f414846n = w16Var3;
                }
                return 0;
            case 9:
                y16Var.f414847o = aVar3.k(iIntValue);
                return 0;
            case 10:
                y16Var.f414848p = aVar3.c(iIntValue);
                return 0;
            case 11:
                y16Var.f414849q.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }
}
