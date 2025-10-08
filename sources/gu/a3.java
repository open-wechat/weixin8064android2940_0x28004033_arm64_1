package gu;

import com.tencent.pigeon.biz_base.OftenReadAccountInfo;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f255863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f255864e;

    public a3(di5.l lVar, String str) {
        this.f255863d = lVar;
        this.f255864e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Result.Companion companion = Result.INSTANCE;
        String userName = this.f255864e;
        kotlin.jvm.internal.o.g(userName, "userName");
        OftenReadAccountInfo oftenReadAccountInfo = new OftenReadAccountInfo(cv.w0.f206343a.f(userName), null, null, 6, null);
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(userName);
        if ((p3VarP != null ? p3VarP.g1() : 0) > 0) {
            oftenReadAccountInfo = OftenReadAccountInfo.copy$default(oftenReadAccountInfo, null, Boolean.TRUE, null, 5, null);
        }
        this.f255863d.invoke(Result.m310boximpl(Result.m311constructorimpl(oftenReadAccountInfo)));
    }
}
