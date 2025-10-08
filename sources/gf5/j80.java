package gf5;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class j80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241253d;

    /* renamed from: e, reason: collision with root package name */
    public g3 f241254e;

    /* renamed from: f, reason: collision with root package name */
    public String f241255f;

    /* renamed from: g, reason: collision with root package name */
    public String f241256g;

    /* renamed from: h, reason: collision with root package name */
    public long f241257h;

    /* renamed from: i, reason: collision with root package name */
    public int f241258i;

    /* renamed from: m, reason: collision with root package name */
    public c70 f241259m;

    /* renamed from: n, reason: collision with root package name */
    public x50 f241260n;

    /* renamed from: p, reason: collision with root package name */
    public String f241262p;

    /* renamed from: q, reason: collision with root package name */
    public long f241263q;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f241261o = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f241264r = new boolean[13];

    static {
        new j80();
    }

    public j80 b(c70 c70Var) {
        this.f241259m = c70Var;
        this.f241264r[8] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j80)) {
            return false;
        }
        j80 j80Var = (j80) fVar;
        return oy0.f.a(this.f241253d, j80Var.f241253d) && oy0.f.a(this.f241254e, j80Var.f241254e) && oy0.f.a(this.f241255f, j80Var.f241255f) && oy0.f.a(this.f241256g, j80Var.f241256g) && oy0.f.a(Long.valueOf(this.f241257h), Long.valueOf(j80Var.f241257h)) && oy0.f.a(Integer.valueOf(this.f241258i), Integer.valueOf(j80Var.f241258i)) && oy0.f.a(this.f241259m, j80Var.f241259m) && oy0.f.a(this.f241260n, j80Var.f241260n) && oy0.f.a(this.f241261o, j80Var.f241261o) && oy0.f.a(this.f241262p, j80Var.f241262p) && oy0.f.a(Long.valueOf(this.f241263q), Long.valueOf(j80Var.f241263q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241261o;
        boolean[] zArr = this.f241264r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241253d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            g3 g3Var = this.f241254e;
            if (g3Var != null && zArr[2]) {
                aVar.e(2, g3Var.f240207d);
            }
            String str2 = this.f241255f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f241256g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.h(5, this.f241257h);
            }
            if (zArr[7]) {
                aVar.e(7, this.f241258i);
            }
            c70 c70Var = this.f241259m;
            if (c70Var != null && zArr[8]) {
                aVar.e(8, c70Var.f238835d);
            }
            x50 x50Var = this.f241260n;
            if (x50Var != null && zArr[9]) {
                aVar.e(9, x50Var.f246023d);
            }
            LinkedList linkedList2 = new LinkedList();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                linkedList2.add(Integer.valueOf(((t3) it.next()).f244513d));
            }
            aVar.g(10, 2, linkedList2);
            String str4 = this.f241262p;
            if (str4 != null && zArr[11]) {
                aVar.j(11, str4);
            }
            if (!zArr[12]) {
                return 0;
            }
            aVar.h(12, this.f241263q);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f241253d;
            int iJ = (str5 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str5);
            g3 g3Var2 = this.f241254e;
            if (g3Var2 != null && zArr[2]) {
                iJ += gl5.a.e(2, g3Var2.f240207d);
            }
            String str6 = this.f241255f;
            if (str6 != null && zArr[3]) {
                iJ += gl5.a.j(3, str6);
            }
            String str7 = this.f241256g;
            if (str7 != null && zArr[4]) {
                iJ += gl5.a.j(4, str7);
            }
            if (zArr[5]) {
                iJ += gl5.a.h(5, this.f241257h);
            }
            if (zArr[7]) {
                iJ += gl5.a.e(7, this.f241258i);
            }
            c70 c70Var2 = this.f241259m;
            if (c70Var2 != null && zArr[8]) {
                iJ += gl5.a.e(8, c70Var2.f238835d);
            }
            x50 x50Var2 = this.f241260n;
            if (x50Var2 != null && zArr[9]) {
                iJ += gl5.a.e(9, x50Var2.f246023d);
            }
            LinkedList linkedList3 = new LinkedList();
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                linkedList3.add(Integer.valueOf(((t3) it5.next()).f244513d));
            }
            int iG = iJ + gl5.a.g(10, 2, linkedList3);
            String str8 = this.f241262p;
            if (str8 != null && zArr[11]) {
                iG += gl5.a.j(11, str8);
            }
            return zArr[12] ? iG + gl5.a.h(12, this.f241263q) : iG;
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
        g3 g3Var3 = null;
        t3 t3Var = null;
        x50 x50Var3 = null;
        c70 c70Var3 = null;
        switch (iIntValue) {
            case 1:
                this.f241253d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                int iG2 = aVar3.g(iIntValue);
                if (iG2 == 0) {
                    g3Var3 = g3.NotUseCommentType;
                } else if (iG2 == 1) {
                    g3Var3 = g3.Like;
                } else if (iG2 == 2) {
                    g3Var3 = g3.Comment;
                }
                this.f241254e = g3Var3;
                zArr[2] = true;
                return 0;
            case 3:
                this.f241255f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241256g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241257h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                this.f241258i = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                int iG3 = aVar3.g(iIntValue);
                if (iG3 == 0) {
                    c70Var3 = c70.NotUseReadType;
                } else if (iG3 == 1) {
                    c70Var3 = c70.Read;
                } else if (iG3 == 2) {
                    c70Var3 = c70.Unread;
                }
                this.f241259m = c70Var3;
                zArr[8] = true;
                return 0;
            case 9:
                int iG4 = aVar3.g(iIntValue);
                if (iG4 == 0) {
                    x50Var3 = x50.NotUseNotifyType;
                } else if (iG4 == 1) {
                    x50Var3 = x50.Notify;
                } else if (iG4 == 2) {
                    x50Var3 = x50.NotNotify;
                }
                this.f241260n = x50Var3;
                zArr[9] = true;
                return 0;
            case 10:
                int iG5 = aVar3.g(iIntValue);
                if (iG5 == 0) {
                    t3Var = t3.NormalState;
                } else if (iG5 == 1) {
                    t3Var = t3.ServerDelete;
                } else if (iG5 == 2) {
                    t3Var = t3.LocalDelete;
                } else if (iG5 == 3) {
                    t3Var = t3.Posting;
                } else if (iG5 == 4) {
                    t3Var = t3.Fail;
                } else if (iG5 == 5) {
                    t3Var = t3.Fail_Retry;
                }
                linkedList.add(t3Var);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241262p = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241263q = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (j80) super.parseFrom(bArr);
    }
}
