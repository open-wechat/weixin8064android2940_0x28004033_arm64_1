package bg2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.rq0;
import wq4.s71;
import wq4.t71;

/* loaded from: classes2.dex */
public final class b extends qp2.o {

    /* renamed from: w */
    public static boolean f15488w;

    /* renamed from: x */
    public static t71 f15489x;

    /* renamed from: t */
    public final l f15490t;

    /* renamed from: u */
    public final a f15491u;

    /* renamed from: v */
    public g f15492v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b(bg2.l r19, bg2.a r20, bg2.g r21, wq4.al2 r22) {
        /*
            Method dump skipped, instructions count: 993
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.b.<init>(bg2.l, bg2.a, bg2.g, wq4.al2):void");
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        t71 resp = (t71) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList<FinderObject> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        rq0 rq0Var;
        com.tencent.mm.protobuf.f fVar = this.f66557f.f66620a.f66594a;
        s71 s71Var = fVar instanceof s71 ? (s71) fVar : null;
        if (s71Var == null || (rq0Var = (rq0) s71Var.getCustom(1)) == null) {
            return 0L;
        }
        return rq0Var.getLong(5);
    }

    @Override // com.tencent.mm.modelbase.i, c65.a
    public void dead() {
        super.dead();
        this.f15492v = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:337:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x067e A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0688 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0582 A[SYNTHETIC] */
    @Override // qp2.o, qp2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(int r37, int r38, java.lang.String r39, com.tencent.mm.protobuf.f r40, com.tencent.mm.modelbase.n1 r41) {
        /*
            Method dump skipped, instructions count: 1936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.b.z(int, int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.modelbase.n1):void");
    }
}
