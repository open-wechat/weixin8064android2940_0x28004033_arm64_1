package gu;

import com.tencent.pigeon.biz_base.OftenReadAccountInfo;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f255873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f255874e;

    public b3(di5.l lVar, List list) {
        this.f255873d = lVar;
        this.f255874e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Result.Companion companion = Result.INSTANCE;
        List list = this.f255874e;
        int iC = ph5.b1.c(ph5.d0.q(list, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Object obj : list) {
            String userName = (String) obj;
            kotlin.jvm.internal.o.g(userName, "userName");
            OftenReadAccountInfo oftenReadAccountInfo = new OftenReadAccountInfo(cv.w0.f206343a.f(userName), null, null, 6, null);
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(userName);
            if ((p3VarP != null ? p3VarP.g1() : 0) > 0) {
                oftenReadAccountInfo = OftenReadAccountInfo.copy$default(oftenReadAccountInfo, null, Boolean.TRUE, null, 5, null);
            }
            linkedHashMap.put(obj, oftenReadAccountInfo);
        }
        this.f255873d.invoke(Result.m310boximpl(Result.m311constructorimpl(ph5.c1.r(linkedHashMap))));
    }
}
