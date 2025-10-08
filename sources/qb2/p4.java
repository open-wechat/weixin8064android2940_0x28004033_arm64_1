package qb2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f334769d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f334770e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(long j16, List list) {
        super(0);
        this.f334769d = j16;
        this.f334770e = list;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList;
        oh5.f0 f0Var;
        t4 t4Var = t4.f334939a;
        com.tencent.mm.sdk.platformtools.m2.j("Micro.FinderLiveCommentTemporaryStorage", "[addComments] liveId=" + this.f334769d, null);
        t4 t4Var2 = t4.f334939a;
        rj.l lVarB = t4Var2.b();
        long j16 = this.f334769d;
        List list = this.f334770e;
        synchronized (lVarB) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("Micro.FinderLiveCommentTemporaryStorage", "[addComments-enter] liveId=" + j16, null);
                t4Var2.b().remove(Long.valueOf(j16));
                if (!(!list.isEmpty())) {
                    list = null;
                }
                if (list != null) {
                    List listJ0 = ph5.n0.J0(list, 500);
                    arrayList = new ArrayList();
                    for (Object obj : listJ0) {
                        if (!ph5.z.E(u8.f335000i, ((fd) obj).t())) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ^ true ? arrayList : null;
                if (arrayList2 != null) {
                    t4 t4Var3 = t4.f334939a;
                    com.tencent.mm.sdk.platformtools.m2.j("Micro.FinderLiveCommentTemporaryStorage", "[addComments-internal] liveId=" + j16 + ", size = " + arrayList2.size(), null);
                    t4 t4Var4 = t4.f334939a;
                    t4Var4.b().put(Long.valueOf(j16), new o4(j16, arrayList2, nt0.kc.c()));
                    t4.f334942d = nt0.kc.c();
                    t4.a(t4Var4, j16);
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    t4 t4Var5 = t4.f334939a;
                    com.tencent.mm.sdk.platformtools.m2.j("Micro.FinderLiveCommentTemporaryStorage", "[addComments] empty", null);
                }
            } catch (Exception e16) {
                t4 t4Var6 = t4.f334939a;
                com.tencent.mm.sdk.platformtools.m2.e("Micro.FinderLiveCommentTemporaryStorage", "err: " + e16.getMessage(), null);
            }
        }
        return oh5.f0.f319900a;
    }
}
