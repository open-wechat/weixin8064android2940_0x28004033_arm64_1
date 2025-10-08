package com.tencent.mm.plugin.appbrand.networking;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.InetAddress;
import java.net.UnknownHostException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f81163e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(String str, long j16, Continuation continuation) {
        super(2, continuation);
        this.f81162d = str;
        this.f81163e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f81162d, this.f81163e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws UnknownHostException {
        String str = this.f81162d;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        InetAddress inetAddress = null;
        try {
            InetAddress byName = InetAddress.getByName(str);
            long j16 = this.f81163e;
            StringBuilder sb6 = new StringBuilder("prefetchForUrl(");
            sb6.append(str);
            sb6.append(':');
            sb6.append(byName);
            sb6.append("), succeed, cost:");
            boolean z16 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime() - j16);
            m2.j("Luggage.WxaPrefetchDNSDomainsUtils", sb6.toString(), null);
            inetAddress = byName;
        } catch (Exception e16) {
            m2.j("Luggage.WxaPrefetchDNSDomainsUtils", "prefetchForUrl(" + str + "), failed with exception:" + e16, null);
        }
        return new oh5.l(str, inetAddress);
    }
}
