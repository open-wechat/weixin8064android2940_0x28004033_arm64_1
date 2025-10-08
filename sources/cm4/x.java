package cm4;

import android.webkit.ConsoleMessage;
import bv4.n0;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.plugin.game.luggage.e0;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.xweb.WebView;
import com.tencent.xweb.y0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class x implements ec0.h {

    /* renamed from: u */
    public static final Pattern f25344u = Pattern.compile(".*#.*wechat_redirect");

    /* renamed from: a */
    public String f25345a;

    /* renamed from: c */
    public String f25347c;

    /* renamed from: e */
    public com.tencent.mm.plugin.wepkg.model.s f25349e;

    /* renamed from: f */
    public WepkgVersion f25350f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.wepkg.event.c f25351g;

    /* renamed from: h */
    public GameWebPerformanceInfo f25352h;

    /* renamed from: i */
    public final com.tencent.mm.plugin.wepkg.model.m f25353i;

    /* renamed from: l */
    public com.tencent.mm.plugin.wepkg.event.d f25356l;

    /* renamed from: o */
    public long f25359o;

    /* renamed from: q */
    public String f25361q;

    /* renamed from: r */
    public e4 f25362r;

    /* renamed from: s */
    public boolean f25363s;

    /* renamed from: b */
    public long f25346b = 0;

    /* renamed from: d */
    public boolean f25348d = false;

    /* renamed from: j */
    public boolean f25354j = false;

    /* renamed from: k */
    public boolean f25355k = false;

    /* renamed from: m */
    public boolean f25357m = false;

    /* renamed from: n */
    public final Set f25358n = new HashSet();

    /* renamed from: p */
    public boolean f25360p = true;

    /* renamed from: t */
    public boolean f25364t = false;

    public x() {
        Map map = s.f25336a;
        if (!com.tencent.mm.ipcinvoker.d0.g(a3.f181961b)) {
            com.tencent.mm.plugin.wepkg.utils.n.a("", new p());
        }
        this.f25353i = new com.tencent.mm.plugin.wepkg.model.m();
        if (s.f25338c == 0) {
            b.b();
        }
        s.f25338c++;
        t tVar = new t(this);
        this.f25351g = tVar;
        com.tencent.mm.plugin.wepkg.event.h.f178116a.add(new WeakReference(tVar));
    }

    public final void a() {
        this.f25360p = false;
        ((e0) ((bv2.k) n0.c(bv2.k.class))).da(this.f25347c);
    }

    public String b() {
        return b.a();
    }

    public boolean c() {
        return this.f25348d;
    }

    public boolean d(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (f25344u.matcher(str).find()) {
            return false;
        }
        return this.f25348d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean e(String str, boolean z16, boolean z17) {
        this.f25363s = z17;
        this.f25345a = str;
        Object obj = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
        this.f25347c = ec0.i.a(str);
        com.tencent.mm.plugin.wepkg.model.s sVarB = s.b(str, z16);
        int i16 = sVarB.f178179a;
        if ((i16 == 0) == true) {
            this.f25349e = sVarB;
            this.f25348d = true;
            WepkgVersion wepkgVersion = sVarB.f178246d;
            this.f25350f = wepkgVersion;
            com.tencent.mm.plugin.wepkg.utils.a.c("WepkgUsed", this.f25345a, this.f25347c, wepkgVersion.f178160f, 2L, 0L, null);
            com.tencent.mm.plugin.wepkg.utils.a.c("EnterWeb", this.f25345a, this.f25347c, this.f25350f.f178160f, 1L, 0L, null);
        } else {
            com.tencent.mm.plugin.wepkg.utils.a.c("WepkgUsed", this.f25345a, this.f25347c, sVarB.f178181c, 3L, 0L, com.tencent.mm.plugin.wepkg.utils.a.d(i16));
        }
        if (sVarB.f178180b) {
            com.tencent.mm.plugin.wepkg.utils.a.c("WepkgUsed", this.f25345a, this.f25347c, sVarB.f178181c, 1L, 0L, null);
        }
        String str2 = this.f25345a;
        String str3 = this.f25347c;
        WepkgVersion wepkgVersion2 = this.f25350f;
        com.tencent.mm.plugin.wepkg.utils.a.c("WepkgUsed", str2, str3, wepkgVersion2 != null ? wepkgVersion2.f178160f : "", 0L, 0L, null);
        if (this.f25348d && !x8.K0(this.f25347c)) {
            boolean z18 = ((ud0.i) ((ud0.l) n0.c(ud0.l.class))).aa(iw1.d0.clicfg_game_open_page_cache, 0) == 1;
            m2.j("MicroMsg.Wepkg.WePkgPlugin", "isOpenPageCache:%b", Boolean.valueOf(z18));
            if (z18) {
                bv2.k kVar = (bv2.k) n0.c(bv2.k.class);
                String str4 = this.f25347c;
                ((e0) kVar).getClass();
                String strB = xi4.c.c().b(str4);
                this.f25361q = strB;
                if (strB != null && strB.length() < 8) {
                    this.f25361q = null;
                }
            }
        }
        m2.j("MicroMsg.Wepkg.WePkgPlugin", "wepkgAvailable:%s, pkgId:%s", Boolean.valueOf(this.f25348d), this.f25347c);
        if (this.f25352h == null) {
            GameWebPerformanceInfo gameWebPerformanceInfoB = GameWebPerformanceInfo.b(str);
            this.f25352h = gameWebPerformanceInfoB;
            gameWebPerformanceInfoB.f64186q = ec0.i.a(str);
            GameWebPerformanceInfo gameWebPerformanceInfo = this.f25352h;
            gameWebPerformanceInfo.f64179g = this.f25348d ? 1 : 0;
            gameWebPerformanceInfo.M = b.a();
            GameWebPerformanceInfo gameWebPerformanceInfo2 = this.f25352h;
            WepkgVersion wepkgVersion3 = this.f25350f;
            gameWebPerformanceInfo2.N = wepkgVersion3 != null ? wepkgVersion3.f178160f : "";
        }
        return this.f25348d;
    }

    public void f(ConsoleMessage consoleMessage) {
        this.f25355k = true;
        String strMessage = consoleMessage != null ? consoleMessage.message() : null;
        if (x8.K0(strMessage) || !strMessage.equalsIgnoreCase("weixin://whiteScreenEnd")) {
            return;
        }
        m2.j("MicroMsg.Wepkg.WePkgPlugin", "mIsReceivedWhiteScreenEnd: true", null);
        this.f25354j = true;
    }

    public void g(boolean z16) {
        e4 e4Var = this.f25362r;
        if (e4Var != null) {
            e4Var.d();
        }
        if (z16 && !x8.K0(this.f25347c)) {
            ((HashMap) s.f25336a).remove(this.f25347c);
            com.tencent.mm.plugin.wepkg.model.i.c().e(this.f25347c, 2, 1);
        }
        int i16 = s.f25338c - 1;
        s.f25338c = i16;
        if (i16 == 0) {
            ((HashMap) s.f25336a).clear();
            b.b();
        }
        com.tencent.mm.plugin.wepkg.event.h.b(this.f25351g);
    }

    public void h(WebView webView, String str) throws IOException {
        boolean z16;
        WepkgVersion wepkgVersion;
        if (this.f25346b != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f25346b;
            Object obj = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
            String strA = ec0.i.a(str);
            if (x8.K0(strA)) {
                com.tencent.mm.plugin.wepkg.utils.a.c("PageLoadTime", str, "", null, 2L, jCurrentTimeMillis, null);
            } else if (!this.f25348d || (wepkgVersion = this.f25350f) == null) {
                com.tencent.mm.plugin.wepkg.utils.a.c("PageLoadTime", str, strA, null, 0L, jCurrentTimeMillis, null);
            } else {
                com.tencent.mm.plugin.wepkg.utils.a.c("PageLoadTime", str, wepkgVersion.f178158d, wepkgVersion.f178160f, 1L, jCurrentTimeMillis, null);
            }
            this.f25346b = 0L;
        }
        if (!this.f25348d || this.f25349e == null || this.f25363s) {
            return;
        }
        if (x8.K0(this.f25361q)) {
            com.tencent.mm.plugin.wepkg.model.s sVar = this.f25349e;
            sVar.getClass();
            Object obj2 = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
            y0 y0VarA = sVar.a(ec0.i.b(str));
            if (y0VarA != null) {
                InputStream inputStream = y0VarA.f204628f;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                z16 = true;
            } else {
                z16 = false;
            }
            if (!z16) {
                return;
            }
        }
        m2.j("MicroMsg.Wepkg.WePkgPlugin", "startTimer", null);
        if (this.f25362r == null) {
            this.f25362r = new e4(new w(this), false);
        }
        this.f25362r.c(1000L, 1000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.xweb.y0 i(com.tencent.xweb.WebView r18, java.lang.String r19, com.tencent.xweb.x0 r20) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cm4.x.i(com.tencent.xweb.WebView, java.lang.String, com.tencent.xweb.x0):com.tencent.xweb.y0");
    }
}
