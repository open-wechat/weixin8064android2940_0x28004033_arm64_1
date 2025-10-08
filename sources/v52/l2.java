package v52;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jp1;

/* loaded from: classes4.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f378556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f378557e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jp1 f378558f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f378559g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(m2 m2Var, String str, jp1 jp1Var, String str2, Continuation continuation) {
        super(2, continuation);
        this.f378556d = m2Var;
        this.f378557e = str;
        this.f378558f = jp1Var;
        this.f378559g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l2(this.f378556d, this.f378557e, this.f378558f, this.f378559g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        HttpURLConnection httpURLConnection;
        oh5.f0 f0Var = oh5.f0.f319900a;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2 m2Var = this.f378556d;
        String str = m2Var.f378564d;
        StringBuilder sb6 = new StringBuilder("start preload key:");
        String str2 = this.f378557e;
        sb6.append(str2);
        sb6.append(", liveId:");
        sb6.append(ah0.v.t(this.f378558f.getLong(0)));
        sb6.append(", streamUrl:");
        String str3 = this.f378559g;
        sb6.append(str3);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str3).openConnection();
            httpURLConnection = uRLConnectionOpenConnection instanceof HttpURLConnection ? (HttpURLConnection) uRLConnectionOpenConnection : null;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnection = null;
        }
        if (httpURLConnection == null) {
            com.tencent.mm.sdk.platformtools.m2.j(m2Var.f378564d, "preload disconnect, key:" + str2, null);
            m2Var.f378566f.remove(str2);
            return f0Var;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.setReadTimeout(3000);
            int responseCode = httpURLConnection.getResponseCode();
            com.tencent.mm.sdk.platformtools.m2.j(m2Var.f378564d, "preload connected, key:" + str2 + ", respCode:" + responseCode, null);
            if (responseCode == 200) {
                m2Var.f378565e.add(str2);
            }
            com.tencent.mm.sdk.platformtools.m2.j(m2Var.f378564d, "preload disconnect, key:" + str2, null);
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.n(m2Var.f378564d, th7, "Disconnect Exception", new Object[0]);
            }
        } catch (Throwable th8) {
            th = th8;
            try {
                com.tencent.mm.sdk.platformtools.m2.n(m2Var.f378564d, th, "Preload Exception", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.j(m2Var.f378564d, "preload disconnect, key:" + str2, null);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th9) {
                        com.tencent.mm.sdk.platformtools.m2.n(m2Var.f378564d, th9, "Disconnect Exception", new Object[0]);
                    }
                }
                m2Var.f378566f.remove(str2);
                return f0Var;
            } catch (Throwable th10) {
                com.tencent.mm.sdk.platformtools.m2.j(m2Var.f378564d, "preload disconnect, key:" + str2, null);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th11) {
                        com.tencent.mm.sdk.platformtools.m2.n(m2Var.f378564d, th11, "Disconnect Exception", new Object[0]);
                    }
                }
                m2Var.f378566f.remove(str2);
                throw th10;
            }
        }
        m2Var.f378566f.remove(str2);
        return f0Var;
    }
}
