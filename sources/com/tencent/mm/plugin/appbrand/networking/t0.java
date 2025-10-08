package com.tencent.mm.plugin.appbrand.networking;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.InetAddress;
import java.net.UnknownHostException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f81156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f81157e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(String str, Continuation continuation) {
        super(2, continuation);
        this.f81157e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f81157e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws UnknownHostException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f81156d;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f81157e;
            this.f81156d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                m2.j("Luggage.WxaPrefetchDNSDomainsUtils", "prefetchForDomain(" + str + "):" + InetAddress.getByName(str) + " cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
            } catch (Exception e16) {
                m2.j("Luggage.WxaPrefetchDNSDomainsUtils", "prefetchForDomain(" + str + "):failed with exception:" + e16, null);
                z16 = false;
            }
            rVar.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
            obj = rVar.i();
            uh5.a aVar2 = uh5.a.f373049d;
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
