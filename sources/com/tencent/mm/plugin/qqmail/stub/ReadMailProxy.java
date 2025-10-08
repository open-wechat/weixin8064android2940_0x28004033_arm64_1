package com.tencent.mm.plugin.qqmail.stub;

import ah3.a;
import ah3.c;
import ah3.d;
import android.content.Intent;
import android.os.Bundle;
import bh3.s4;
import bv4.n0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.tools.j6;
import com.tencent.mm.pluginsdk.ui.tools.o6;
import com.tencent.mm.pluginsdk.ui.tools.p6;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import eo4.e;
import gx.v1;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Map;
import oq4.l;
import or4.b;
import or4.k;
import or4.m;
import rg0.j1;
import rj.v;
import ug3.j;
import ug3.s;
import xg3.t;

/* loaded from: classes6.dex */
public class ReadMailProxy extends b {

    /* renamed from: f, reason: collision with root package name */
    public final j f145595f;

    /* renamed from: g, reason: collision with root package name */
    public final j f145596g;

    /* renamed from: h, reason: collision with root package name */
    public final o6 f145597h;

    public ReadMailProxy(k kVar, j jVar) {
        super(kVar);
        this.f145597h = new a(this);
        this.f145595f = jVar;
        this.f145596g = new ah3.b(this);
    }

    @m
    public void cancel(long j16) {
        new q3().post(new d(this, j16));
    }

    @m
    public long downloadQQMailApp(String str, String str2) throws MalformedURLException {
        try {
            URL url = new URL(str);
            new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toURL();
            Intent intent = new Intent();
            intent.putExtra("rawUrl", "https://wx.mail.qq.com/list/readtemplate?name=wxplugin_push.html");
            l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
            return -1L;
        } catch (Exception e16) {
            m2.e("MicroMsg.ReadMailProxy", "dz[download qq mail error:%s]", e16.toString());
            m2.n("MicroMsg.ReadMailProxy", e16, "", new Object[0]);
            return -1L;
        }
    }

    @m
    public long get(String str, Map map, Bundle bundle) {
        ug3.k kVar = new ug3.k();
        kVar.f372891a = bundle.getBoolean("qqmail_httpoptions_expired");
        kVar.f372892b = bundle.getBoolean("qqmail_httpoptions_needcache");
        kVar.f372893c = bundle.getBoolean("qqmail_httpoptions_needparse");
        return ((s) ((t) n0.c(t.class))).aa().g(str, 0, map, null, kVar, this.f145596g);
    }

    @m
    public String getBindUin() {
        return new v(x8.q1((Integer) j1.u().d().l(9, null))).toString();
    }

    @m
    public double getMailAppDownloadProgress(long j16) {
        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
        long j17 = r0.i().p(j16).f91607n;
        if (j17 <= 0) {
            return 0.0d;
        }
        return (r5.f91606m * 1.0d) / j17;
    }

    @m
    public Integer getMailAppDownloadStatus(long j16) {
        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
        return Integer.valueOf(r0.i().p(j16).f91602f);
    }

    @m
    public String getMailAppEnterUlAndroid() {
        return ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).a().b(1, "MailApp", "MailAppEnterMailAppUrlAndroid");
    }

    @m
    public String getMailAppRedirectUrlAndroid() {
        return ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).a().b(1, "MailApp", "MailAppRedirectUrAndroid");
    }

    @m
    public Object getUneradMailCountFromConfig() {
        return j1.u().d().m(y2.USERINFO_QQMAIL_UNREAD_COUNT_INT, -1);
    }

    @m
    public void getUnreadMailCount() {
        o6 o6Var = this.f145597h;
        String str = p6.f181385a;
        ot4.d.b(new j6(o6Var), "QQMailUnreadHelper");
    }

    @m
    public String getUserBindEmail() {
        j1.i();
        String str = (String) j1.u().d().l(5, null);
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @m
    public boolean isSDCardAvailable() {
        return j1.u().l();
    }

    @or4.l
    public void onComplete() {
        j jVar = this.f145595f;
        if (jVar != null) {
            jVar.a();
        }
    }

    @or4.l
    public void onError(int i16, String str) {
        j jVar = this.f145595f;
        if (jVar != null) {
            jVar.b(i16, str);
        }
    }

    @or4.l
    public boolean onReady() {
        j jVar = this.f145595f;
        if (jVar == null) {
            return true;
        }
        return jVar.c();
    }

    @or4.l
    public void onSuccess(String str, Map<String, String> map) {
        j jVar = this.f145595f;
        if (jVar != null) {
            jVar.d(str, map);
        }
    }

    @m
    public long post(String str, Map map, Bundle bundle) {
        ug3.k kVar = new ug3.k();
        kVar.f372891a = bundle.getBoolean("qqmail_httpoptions_expired");
        kVar.f372892b = bundle.getBoolean("qqmail_httpoptions_needcache");
        kVar.f372893c = bundle.getBoolean("qqmail_httpoptions_needparse");
        return ((s) ((t) n0.c(t.class))).aa().g(str, 1, map, null, kVar, this.f145596g);
    }

    @m
    public int removeDownloadQQMailAppTask(long j16) {
        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
        return r0.i().t(j16);
    }

    @m
    public void reportKvState(int i16, int i17) {
        g0.INSTANCE.c(i16, Integer.valueOf(i17));
    }

    @m
    public void reportKvStates(int i16, int i17, int i18) {
        g0.INSTANCE.c(i16, Integer.valueOf(i17), Integer.valueOf(i18));
    }

    @m
    public Integer showMailAppRecommend() {
        if (a0.f181947b == 1) {
            return 0;
        }
        return Integer.valueOf(x8.O(((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).a().b(1, "MailApp", "ShowMailAppRecommend"), 0));
    }

    public ReadMailProxy(k kVar, j jVar, s4 s4Var) {
        super(kVar);
        this.f145597h = new a(this);
        this.f145595f = jVar;
        this.f145596g = new c(this);
    }
}
