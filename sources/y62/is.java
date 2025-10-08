package y62;

import java.util.LinkedList;
import wq4.e02;
import wq4.f52;
import wq4.tx3;
import wq4.ux3;

/* loaded from: classes2.dex */
public final class is extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ js f430926b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is(js jsVar, Class cls) {
        super(cls);
        this.f430926b = jsVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        ux3 ux3Var;
        LinkedList list;
        tx3 tx3Var;
        ux3 ux3Var2;
        LinkedList list2;
        tx3 tx3Var2;
        ux3 ux3Var3;
        LinkedList list3;
        tx3 tx3Var3;
        LinkedList list4;
        tx3 tx3Var4;
        f52 result = (f52) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        LinkedList<e02> list5 = result.getList(0);
        if (list5 != null) {
            js jsVar = this.f430926b;
            for (e02 e02Var : list5) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSyncResourcePackageController", "#startPolling package_type=" + e02Var.getInteger(0), null);
                switch (e02Var.getInteger(0)) {
                    case 1:
                        LinkedList list6 = e02Var.getList(1);
                        if (list6 != null && (ux3Var = (ux3) ph5.n0.X(list6)) != null && (list = ux3Var.getList(4)) != null && (tx3Var = (tx3) ph5.n0.X(list)) != null) {
                            vi0.d0 d0Var = vi0.d0.f381965a;
                            String string = tx3Var.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            String string2 = tx3Var.getString(2);
                            d0Var.d(string, string2 != null ? string2 : "");
                            ld2.u.d(jsVar, null, null, new gs(null), 3, null);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        LinkedList list7 = e02Var.getList(1);
                        if (list7 != null && (ux3Var2 = (ux3) ph5.n0.X(list7)) != null && (list2 = ux3Var2.getList(4)) != null && (tx3Var2 = (tx3) ph5.n0.X(list2)) != null) {
                            vi0.i1 i1Var = vi0.i1.f382029a;
                            String string3 = tx3Var2.getString(1);
                            if (string3 == null) {
                                string3 = "";
                            }
                            String string4 = tx3Var2.getString(2);
                            i1Var.d(string3, string4 != null ? string4 : "");
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 3:
                        LinkedList list8 = e02Var.getList(1);
                        if (list8 != null && (ux3Var3 = (ux3) ph5.n0.X(list8)) != null && (list3 = ux3Var3.getList(4)) != null && (tx3Var3 = (tx3) ph5.n0.X(list3)) != null) {
                            vi0.t0 t0Var = vi0.t0.f382084a;
                            String string5 = tx3Var3.getString(1);
                            if (string5 == null) {
                                string5 = "";
                            }
                            String string6 = tx3Var3.getString(2);
                            t0Var.g(string5, string6 != null ? string6 : "");
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSyncResourcePackageController", "#startPolling MMFinderLiveResourcePackageType_StreamDecor done", null);
                        i92.c.f268578a.a(e02Var.getList(1));
                        break;
                    case 5:
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSyncResourcePackageController", "#startPolling MMFinderLiveResourcePackageType_VisionEffects done", null);
                        j92.c.f278649a.a(e02Var.getList(1));
                        break;
                    case 6:
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSyncResourcePackageController", "#startPolling MMFinderLiveResourcePackageType_GiftResource done", null);
                        LinkedList list9 = e02Var.getList(1);
                        kotlin.jvm.internal.o.f(list9, "getResource_list(...)");
                        ux3 ux3Var4 = (ux3) ph5.n0.X(list9);
                        if (ux3Var4 != null && (list4 = ux3Var4.getList(4)) != null && (tx3Var4 = (tx3) ph5.n0.X(list4)) != null) {
                            String string7 = tx3Var4.getString(1);
                            if (string7 == null) {
                                string7 = "";
                            }
                            String string8 = tx3Var4.getString(2);
                            ld2.u.d(jsVar, null, null, new hs(jsVar, string7, string8 != null ? string8 : "", null), 3, null);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
        }
    }
}
