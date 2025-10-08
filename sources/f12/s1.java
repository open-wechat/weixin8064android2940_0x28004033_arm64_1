package f12;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import com.tencent.mm.plugin.finder.FinderLiveDNSParseService$mainUiIndexChangeListener$1;
import com.tencent.mm.plugin.finder.FinderLiveDNSParseService$networkChangeReceiver$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import f12.s1;
import java.net.InetAddress;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.o;
import pp2.a7;
import x52.nl;

@cv4.b
/* loaded from: classes12.dex */
public final class s1 extends bv4.w implements a7 {

    /* renamed from: e, reason: collision with root package name */
    public long f225579e;

    /* renamed from: o, reason: collision with root package name */
    public int f225586o;

    /* renamed from: r, reason: collision with root package name */
    public long f225589r;

    /* renamed from: t, reason: collision with root package name */
    public final FinderLiveDNSParseService$mainUiIndexChangeListener$1 f225591t;

    /* renamed from: d, reason: collision with root package name */
    public String f225578d = "";

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f225580f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f225581g = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f225582h = new ConcurrentHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f225583i = new AtomicBoolean(true);

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f225584m = new AtomicBoolean(false);

    /* renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f225585n = new AtomicBoolean(false);

    /* renamed from: p, reason: collision with root package name */
    public final q3 f225587p = new q3(Looper.getMainLooper(), new k1(this));

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f225588q = oh5.h.a(f1.f225484d);

    /* renamed from: s, reason: collision with root package name */
    public final FinderLiveDNSParseService$networkChangeReceiver$1 f225590s = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.finder.FinderLiveDNSParseService$networkChangeReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            this.f95986a.Ba("networkChangeReceiver");
        }
    };

    /* JADX WARN: Type inference failed for: r0v10, types: [com.tencent.mm.plugin.finder.FinderLiveDNSParseService$networkChangeReceiver$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.plugin.finder.FinderLiveDNSParseService$mainUiIndexChangeListener$1] */
    public s1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f225591t = new IListener<HomeUITabChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.FinderLiveDNSParseService$mainUiIndexChangeListener$1
            {
                this.__eventId = -1095690568;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HomeUITabChangeEvent event = (HomeUITabChangeEvent) iEvent;
                o.g(event, "event");
                int i16 = event.f51785g.f213766a;
                s1 s1Var = this.f95985d;
                if (i16 == 2) {
                    s1Var.f225585n.set(true);
                } else {
                    s1Var.f225585n.set(false);
                }
                s1Var.Ca("mainUiTabChange");
                return false;
            }
        };
    }

    public static final String aa(s1 s1Var, String str, String str2) {
        s1Var.getClass();
        if (str.length() == 0) {
            return "";
        }
        try {
            InetAddress byName = InetAddress.getByName(str);
            String hostAddress = byName.getHostAddress();
            if (hostAddress == null) {
                hostAddress = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "getLocalIP: success, source=" + str2 + ", host=" + str + ", ip=" + hostAddress + ", address=" + byName, null);
            return hostAddress;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderLiveDNSParseService", th6, "getLocalIP: source=" + str2, new Object[0]);
            return "";
        }
    }

    public void Ba(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        this.f225589r = SystemClock.elapsedRealtime();
        this.f225581g.clear();
        this.f225579e = 0L;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "reloadDNS: source=" + source + ", networkChangeTimestamp=" + this.f225589r, null);
        this.f225587p.removeCallbacksAndMessages(null);
        ah0.v.N("FinderLiveDNSParseService", new p1(this));
    }

    public final void Ca(String str) {
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.O0).getValue()).p()).intValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "triggerDNSTimer: switch is off, source=" + str, null);
            return;
        }
        boolean z16 = this.f225583i.get();
        q3 q3Var = this.f225587p;
        if (z16) {
            q3Var.removeCallbacksAndMessages(null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "triggerDNSTimer: isBackground, source=" + str, null);
            return;
        }
        AtomicBoolean atomicBoolean = this.f225585n;
        boolean z17 = atomicBoolean.get();
        AtomicBoolean atomicBoolean2 = this.f225584m;
        if (!z17 && !atomicBoolean2.get() && this.f225586o <= 0) {
            q3Var.removeCallbacksAndMessages(null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "triggerDNSTimer: source=" + str + ", remove message", null);
            return;
        }
        bv4.n0.c(bx.e.class);
        if (q3Var.hasMessages(999)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f225579e;
        Message messageObtainMessage = q3Var.obtainMessage(999, str);
        oh5.g gVar = this.f225588q;
        long jIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue() - jElapsedRealtime;
        if (jIntValue <= 0) {
            q3Var.sendMessage(messageObtainMessage);
        } else {
            long jIntValue2 = ((Number) ((oh5.n) gVar).getValue()).intValue();
            if (jIntValue <= jIntValue2) {
                jIntValue2 = jIntValue;
            }
            q3Var.sendMessageDelayed(messageObtainMessage, jIntValue2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "triggerDNSTimer: source=" + str + ", postDelay=" + jIntValue + ", isInFindTab=" + atomicBoolean + ", isInChatting=" + atomicBoolean2 + ", enterFinderUiCnt=" + this.f225586o, null);
    }

    public String da(String source, String url, long j16) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(url, "url");
        if (!ga(url)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "appendTimestampToIPUrl: is not ip url, source=" + source + ", url=" + url, null);
            return url;
        }
        Uri uri = Uri.parse(url);
        String queryParameter = uri.getQueryParameter("local_request_ts");
        boolean z16 = false;
        if (queryParameter != null) {
            if (queryParameter.length() > 0) {
                z16 = true;
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "appendTimestampToIPUrl: already has ts param, source=" + source + ", requestTimestamp=" + j16 + ", url=" + url, null);
            return url;
        }
        String string = uri.buildUpon().appendQueryParameter("local_request_ts", String.valueOf(j16)).build().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "appendTimestampToIPUrl: source=" + source + ", requestTimestamp=" + j16 + ", newUrl=" + string, null);
        return string;
    }

    public final String fa(String str) {
        String strSubstring;
        Uri uri = Uri.parse(str);
        boolean z16 = false;
        if (!(wk5.i0.w(str, "http://[", false) || wk5.i0.w(str, "https://[", false))) {
            return uri.getHost();
        }
        String host = uri.getHost();
        if (host != null && wk5.n0.y(host, "[", false)) {
            if (host != null && wk5.n0.y(host, "]", false)) {
                z16 = true;
            }
            if (z16) {
                return host;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "getIPHost: direct get host error, errorHost=" + host + ", originString=" + str, null);
        int iH = wk5.n0.H(str, '[', 0, false, 6, null);
        int iH2 = wk5.n0.H(str, ']', 0, false, 6, null) + 1;
        if (!(1 <= iH && iH < iH2) || iH2 >= str.length()) {
            strSubstring = null;
        } else {
            strSubstring = str.substring(iH, iH2);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "safeGetIPv6FromUri: host=" + strSubstring + ", originString=" + str, null);
        return strSubstring;
    }

    public final boolean ga(String str) {
        if (str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveDNSParseService", "isIPUrl: url is empty", null);
            return false;
        }
        if (wk5.i0.w(str, "http://[", false) || wk5.i0.w(str, "https://[", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "isIPUrl: isIPv6, url=".concat(str), null);
            return true;
        }
        String strFa = fa(str);
        boolean zA = com.tencent.mm.sdk.platformtools.a2.a(strFa);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "isIPUrl: isIPv4Addr=" + zA + ", host=" + strFa + ", url=" + str, null);
        return zA;
    }

    public boolean ma(String source, String ipUrl) {
        String str;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(ipUrl, "ipUrl");
        if ((ipUrl.length() == 0) || !ga(ipUrl)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "markIPUrlInvalid: url do not contain ip, source=" + source + ", ipUrl=" + ipUrl, null);
            return false;
        }
        String strFa = fa(ipUrl);
        str = "";
        if (strFa == null) {
            strFa = "";
        }
        if (strFa.length() > 0) {
            String strFa2 = fa(wk5.i0.r(ipUrl, strFa.concat("/"), "", false));
            str = strFa2 != null ? strFa2 : "";
            this.f225582h.put(strFa, str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "markIPUrlInvalid: source=" + source + ", ip=" + strFa + ", host=" + str + ", ipUrl=" + ipUrl, null);
        return strFa.length() > 0;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            a3.f181960a.registerReceiver(this.f225590s, intentFilter);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderLiveDNSParseService", e16, "registerNetworkChangeReceiver: ", new Object[0]);
        }
        alive();
        ProcessUIStartedStateOwner.INSTANCE.addLifecycleCallback(new n1(this));
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        try {
            a3.f181960a.unregisterReceiver(this.f225590s);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderLiveDNSParseService", e16, "unRegisterNetworkChangeReceiver: ", new Object[0]);
        }
        dead();
    }

    public void sa(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "onChattingChange: isEnterChatting=" + z16, null);
        this.f225584m.set(z16);
        Ca("onChattingChange");
    }

    public void ya(boolean z16) {
        if (z16) {
            this.f225586o++;
        } else {
            this.f225586o--;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "onFinderChange: isEnterFinder=" + z16 + ", curEnterFinderUICnt=" + this.f225586o, null);
        Ca("onFinderChange");
    }
}
