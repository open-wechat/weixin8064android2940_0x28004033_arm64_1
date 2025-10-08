package com.tencent.mm.sdk.platformtools;

import android.net.ConnectivityManager;
import java.util.Set;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f182594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Set f182595e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f182596f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w7 f182597g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f182598h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(long j16, Set set, ConnectivityManager connectivityManager, w7 w7Var, kotlinx.coroutines.q qVar) {
        super(0);
        this.f182594d = j16;
        this.f182595e = set;
        this.f182596f = connectivityManager;
        this.f182597g = w7Var;
        this.f182598h = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        String strConcat;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f182594d;
        StringBuilder sb6 = new StringBuilder();
        Set set = this.f182595e;
        String str = (String) ph5.n0.W(set);
        String str2 = "";
        if (str == null || (strConcat = "firstIp:".concat(str)) == null) {
            strConcat = "";
        }
        sb6.append(strConcat);
        if (set.size() > 1) {
            str2 = " lastIp:" + ((String) ph5.n0.f0(set));
        }
        sb6.append(str2);
        m2.j("MicroMsg.SimCardUtil", "getSimCardIPAddresses end cost:" + jCurrentTimeMillis + " ipList:[size:" + set.size() + ' ' + sb6.toString() + ']', null);
        this.f182596f.unregisterNetworkCallback(this.f182597g);
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f182598h).resumeWith(Result.m311constructorimpl(ph5.n0.Q0(set)));
        return oh5.f0.f319900a;
    }
}
