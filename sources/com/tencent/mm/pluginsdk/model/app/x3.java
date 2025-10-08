package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.autogen.events.AppBrandOuterMenuClickReportEvent;
import com.tencent.mm.autogen.events.WebviewReportPublisherIdEvent;
import com.tencent.mm.autogen.events.WebviewReportTmplTransferEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.net.NetError;
import wq4.bm5;
import wq4.cm5;

/* loaded from: classes7.dex */
public class x3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, hs.d0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f178897d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f178898e;

    /* renamed from: f */
    public i8 f178899f;

    /* renamed from: g */
    public final long f178900g;

    /* renamed from: h */
    public final String f178901h;

    /* renamed from: i */
    public final String f178902i;

    /* renamed from: m */
    public final String f178903m;

    /* renamed from: n */
    public final int f178904n;

    /* renamed from: o */
    public final a f178905o;

    /* renamed from: p */
    public long f178906p;

    /* renamed from: q */
    public String f178907q;

    /* renamed from: r */
    public WebviewReportPublisherIdEvent f178908r;

    /* renamed from: s */
    public WebviewReportTmplTransferEvent f178909s;

    /* renamed from: t */
    public AppBrandOuterMenuClickReportEvent f178910t;

    /* renamed from: u */
    public long f178911u;

    /* renamed from: v */
    public final dm.j f178912v;

    public x3(String str, long j16, String str2, String str3) {
        this.f178899f = null;
        this.f178900g = 0L;
        this.f178901h = "";
        this.f178904n = 0;
        this.f178906p = 0L;
        this.f178907q = "";
        this.f178911u = 0L;
        this.f178912v = new w3(this);
        this.f178900g = j16;
        this.f178901h = str;
        this.f178902i = str2;
        this.f178903m = str3;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bm5();
        lVar.f66575b = new cm5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendappmsg";
        lVar.f66577d = 222;
        lVar.f66578e = 107;
        lVar.f66579f = 1000000107;
        this.f178897d = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsg", "summersafecdn NetSceneSendAppMsg msgid[%d], sessionid[%s], signature[%s], stack[%s]", Long.valueOf(j16), str2, x8.G1(str3), new com.tencent.mm.sdk.platformtools.c4());
        ((ConcurrentHashMap) l5.ma().f178706e).put(Integer.valueOf(hashCode()), new Object());
    }

    @Override // hs.d0
    public long a() {
        return this.f178900g;
    }

    /* JADX WARN: Removed duplicated region for block: B:303:0x02f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0381  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r30, com.tencent.mm.modelbase.u0 r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1603
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.x3.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getDispatchInterceptRet(com.tencent.mm.network.s sVar, com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        return dv0.d1.a(new g73.a(this.f178900g, this.f178901h), this) ? NetError.ERR_SSL_BAD_RECORD_MAC_ALERT : super.getDispatchInterceptRet(sVar, v0Var, l0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 222;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0318  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r23, int r24, int r25, java.lang.String r26, com.tencent.mm.network.v0 r27, byte[] r28) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 1084
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.x3.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    public x3(String str, long j16, String str2, String str3, int i16, a aVar) {
        this(str, j16, str2, str3);
        this.f178904n = i16;
        this.f178905o = aVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsg", "NetSceneSendAppMsg directShare[%d]", Integer.valueOf(i16));
        if (aVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsg", "NetSceneSendAppMsg tokenValid[%d], pkgName[%s]", Integer.valueOf(aVar.f178584a), aVar.f178585b);
        }
    }
}
