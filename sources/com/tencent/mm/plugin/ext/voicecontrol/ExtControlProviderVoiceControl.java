package com.tencent.mm.plugin.ext.voicecontrol;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.ext.provider.ExtContentProviderBase;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.vfs.w6;
import eo.h;
import fz1.c;
import fz1.e;
import fz1.f;
import java.util.LinkedList;
import mb.d;
import nt0.n8;
import oq4.l;
import wq4.j9;
import wq4.l9;
import wq4.m9;
import wq4.n9;
import wq4.o9;
import wq4.p9;
import wq4.q9;
import xo4.a;
import xo4.b;

/* loaded from: classes9.dex */
public class ExtControlProviderVoiceControl extends ExtContentProviderBase implements u0 {

    /* renamed from: z */
    public static final /* synthetic */ int f94381z = 0;

    /* renamed from: o */
    public final String[] f94382o;

    /* renamed from: p */
    public final int f94383p;

    /* renamed from: q */
    public final Context f94384q;

    /* renamed from: s */
    public long f94386s;

    /* renamed from: t */
    public long f94387t;

    /* renamed from: u */
    public long f94388u;

    /* renamed from: x */
    public boolean f94391x;

    /* renamed from: r */
    public int f94385r = 4;

    /* renamed from: v */
    public final b f94389v = new b();

    /* renamed from: w */
    public long f94390w = 0;

    /* renamed from: y */
    public final d f94392y = new e(this);

    public ExtControlProviderVoiceControl(String[] strArr, int i16, Context context) {
        this.f94382o = null;
        this.f94383p = -1;
        this.f94382o = strArr;
        this.f94383p = i16;
        this.f94384q = context;
    }

    public boolean n(int i16, String str, g gVar) {
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] getVoiceControlResult voiceId=%s, appId=%s", Integer.valueOf(i16), str);
        if (this.f94387t == 0) {
            this.f94387t = System.currentTimeMillis();
        }
        this.f94388u = System.currentTimeMillis();
        j9 j9Var = new j9();
        j9Var.f402185d = gVar;
        n8.e().g(new fz1.g(2, i16, str, 1, null, j9Var, this.f94387t));
        return true;
    }

    public final void o(String str) {
        d3 d3VarN = ((o3) n8.b().r()).n(str, true);
        b bVar = this.f94389v;
        if (d3VarN == null || !d3VarN.u2()) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] username is not contact, countDown", null);
            this.f94385r = 3505;
            bVar.a();
        } else {
            f fVar = new f(this, str);
            if (h.c(11)) {
                fVar.a();
            }
            this.f94385r = 1;
            m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] jump to chattingUI : %s, countDown", str);
            bVar.a();
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        boolean z16;
        com.tencent.mm.protobuf.f fVar;
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] onSceneEnd errType=%s, errCode=%s, errMsg=%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        b bVar = this.f94389v;
        if (n1Var == null) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] scene null, countDown", null);
            this.f94385r = 3506;
            bVar.a();
            return;
        }
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] errType\u3001errCode not ok, countDown", null);
            this.f94385r = 3507;
            bVar.a();
            return;
        }
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] scene.getType()=%s", Integer.valueOf(n1Var.getType()));
        if (n1Var.getType() == 985) {
            if (this.f94391x) {
                m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] localVoiceControlSucess, no need to process", null);
                return;
            }
            fz1.g gVar = (fz1.g) n1Var;
            o oVar = gVar.f234283e;
            l9 l9Var = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (l9) fVar;
            if (l9Var == null) {
                m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] resp null, countDown", null);
                this.f94385r = 3508;
                bVar.a();
                return;
            }
            gVar.f234287i = l9Var.f403855f;
            Object[] objArr = new Object[2];
            int i18 = gVar.f234284f;
            objArr[0] = Integer.valueOf(i18);
            g gVar2 = l9Var.f403855f;
            objArr[1] = gVar2 == null ? "null" : new String(gVar2.f181696a);
            m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] opCode=%s, resp.Cookies=%s", objArr);
            if (i18 == 1) {
                if (l9Var.f403856g == null) {
                    m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] resp.UploadCtx is null", null);
                    this.f94385r = 3508;
                    bVar.a();
                    return;
                }
                m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] uploadMode resp: Interval=%s, Timeout=%s, StartPos=%s, DataLen=%s", Integer.valueOf(l9Var.f403853d), Integer.valueOf(l9Var.f403854e), Integer.valueOf(l9Var.f403856g.f408137e), Integer.valueOf(l9Var.f403856g.f408138f));
                int i19 = l9Var.f403856g.f408137e;
                int i26 = gVar.f234289n;
                if (i19 >= i26) {
                    x3.i(new fz1.b(this, gVar, l9Var), l9Var.f403853d);
                    return;
                }
                m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] continue upload voice", null);
                q9 q9Var = l9Var.f403856g;
                int i27 = q9Var.f408137e;
                if (i27 != 0 && i27 == gVar.f234288m) {
                    m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] avoid duplicate doscene", null);
                    return;
                }
                gVar.f234288m = i27;
                int i28 = q9Var.f408138f;
                if (i27 + i28 < i26) {
                    if (p(gVar, i27, i28)) {
                        return;
                    }
                    m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] uploadVoiceContinue fail1, countDown", null);
                    this.f94385r = 3510;
                    bVar.a();
                    return;
                }
                if (p(gVar, i27, i26 - i27)) {
                    return;
                }
                m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] uploadVoiceContinue fail2, countDown", null);
                this.f94385r = 3510;
                bVar.a();
                return;
            }
            if (i18 == 2) {
                m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "", null);
                long jCurrentTimeMillis = System.currentTimeMillis() - gVar.f234295t;
                if (jCurrentTimeMillis > gVar.f234294s) {
                    m2.s("MicroMsg.ext.NetSceneAppVoiceControl", "[voiceControl] isGetResultTimeOut %s, %s", Long.valueOf(jCurrentTimeMillis), Integer.valueOf(gVar.f234294s));
                    z16 = true;
                } else {
                    m2.j("MicroMsg.ext.NetSceneAppVoiceControl", "[voiceControl] time %s, %s", Long.valueOf(jCurrentTimeMillis), Integer.valueOf(gVar.f234294s));
                    z16 = false;
                }
                if (z16) {
                    this.f94385r = 3509;
                    bVar.a();
                    return;
                }
                m9 m9Var = l9Var.f403857h;
                if (m9Var != null) {
                    m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] getResultMode resp VoiceId=%s, RecognizeRet=%s", Integer.valueOf(m9Var.f404767d), Integer.valueOf(l9Var.f403857h.f404769f));
                }
                m9 m9Var2 = l9Var.f403857h;
                if (m9Var2 == null || m9Var2.f404769f != 0) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f94388u;
                    int i29 = l9Var.f403853d;
                    if (jCurrentTimeMillis2 >= i29) {
                        x3.h(new c(this, gVar));
                        return;
                    }
                    long jCurrentTimeMillis3 = i29 - (System.currentTimeMillis() - this.f94388u);
                    int i36 = l9Var.f403853d;
                    if (jCurrentTimeMillis3 > i36) {
                        jCurrentTimeMillis3 = i36;
                    }
                    x3.i(new fz1.d(this, gVar), jCurrentTimeMillis3);
                    return;
                }
                n9 n9Var = m9Var2.f404770g;
                if (n9Var == null) {
                    m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] SearchContactResultInfo null, countDown", null);
                    this.f94385r = 3511;
                    bVar.a();
                    return;
                }
                LinkedList linkedList = n9Var.f405514d;
                if (linkedList == null || linkedList.size() <= 0) {
                    m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] SearchContactResultInfo.Items null, countDown", null);
                    this.f94385r = 3511;
                    bVar.a();
                    return;
                }
                if (l9Var.f403857h.f404770g.f405514d.size() == 0) {
                    this.f94385r = 3511;
                    bVar.a();
                    return;
                }
                if (l9Var.f403857h.f404770g.f405514d.size() == 1) {
                    o(((o9) l9Var.f403857h.f404770g.f405514d.get(0)).f406380d);
                    return;
                }
                int size = l9Var.f403857h.f404770g.f405514d.size();
                String[] strArr = new String[size];
                for (int i37 = 0; i37 < size; i37++) {
                    String str2 = ((o9) l9Var.f403857h.f404770g.f405514d.get(i37)).f406380d;
                    strArr[i37] = str2;
                    m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] resp result item: %s", str2);
                }
                Intent intent = new Intent();
                intent.putExtra("VoiceSearchResultUI_Resultlist", strArr);
                intent.putExtra("VoiceSearchResultUI_VoiceId", gVar.f234286h);
                intent.putExtra("VoiceSearchResultUI_IsVoiceControl", true);
                intent.setFlags(67108864);
                intent.putExtra("VoiceSearchResultUI_ShowType", 1);
                l.u(this.f94384q, ".ui.voicesearch.VoiceSearchResultUI", intent, null);
                m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] scene end countDown", null);
                this.f94385r = 1;
                bVar.a();
            }
        }
    }

    public boolean p(fz1.g gVar, int i16, int i17) throws Throwable {
        if (gVar == null) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] uploadVoiceContinue netscene null", null);
            return false;
        }
        p9 p9Var = gVar.f234292q;
        if (p9Var == null) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] uploadVoiceContinue uploadCmd null", null);
            return false;
        }
        if (p9Var.f407190e == null) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] uploadVoiceContinue UploadCtx null", null);
            return false;
        }
        new p9();
        q9 q9Var = p9Var.f407190e;
        q9Var.f408137e = i16;
        q9Var.f408138f = i17;
        String str = gVar.f234291p;
        byte[] bArrO = w6.O(str, i16, i17);
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] uploadVoiceContinue %s, startPos=%s, dataLen=%s", Integer.valueOf(gVar.f234286h), Integer.valueOf(i16), Integer.valueOf(i17));
        if (bArrO == null || bArrO.length <= 0) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] buf empty, %s", str);
            return false;
        }
        p9Var.f407191f = g.b(bArrO);
        fz1.g gVar2 = new fz1.g(1, gVar.f234286h, gVar.f234285g, 1, gVar.f234289n, gVar.f234291p, p9Var, null);
        gVar2.f234288m = gVar.f234288m;
        n8.e().g(gVar2);
        return true;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i16 = this.f94383p;
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] query(), ApiId=%s", Integer.valueOf(i16));
        this.f94386s = 0L;
        this.f94387t = 0L;
        e(uri, this.f94384q, i16, this.f94382o);
        if (uri == null) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "uri == null", null);
            l(3, 5);
            return a.a(5);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (x8.K0(this.f94337g)) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "AppID == null", null);
            l(3, 7);
            return a.a(7);
        }
        if (x8.K0(d())) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "PkgName == null", null);
            l(3, 6);
            return a.a(6);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis3 = System.currentTimeMillis() - System.currentTimeMillis();
        int iH = h();
        if (iH != 1) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "invalid appid ! return code = " + iH, null);
            l(2, iH);
            return a.a(iH);
        }
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[extApiCost][voiceControl] getAppIdAndPkg = %s, checkIsLogin = %s", Long.valueOf(jCurrentTimeMillis2), Long.valueOf(jCurrentTimeMillis3));
        if (i16 != 29) {
            l(3, 15);
            return a.a(15);
        }
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "voiceControl", null);
        if (strArr2 == null || strArr2.length < 4) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] wrong args", null);
            l(3, 3501);
            this.f94385r = 3501;
            return a.a(3501);
        }
        String str3 = strArr2[0];
        String str4 = strArr2[1];
        String str5 = strArr2[2];
        String str6 = strArr2[3];
        String str7 = strArr2[4];
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] args: %s, %s, %s, %s %s", str3, str4, str5, str6, str7);
        if (x8.K0(str3) || x8.K0(str4) || x8.K0(str5) || x8.K0(str6) || x8.K0(str7)) {
            l(3, 3502);
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] wrong args", null);
            return a.a(3502);
        }
        if (!w6.k(str7)) {
            m2.e("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] speex file not exist", null);
            l(3, 3503);
            return a.a(3503);
        }
        this.f94386s = System.currentTimeMillis();
        n8.e().a(985, this);
        this.f94389v.b(13000L, new fz1.a(this, str3, str7, str4, str5, str6));
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[extApiCost][voiceControl] finish uploadVoice = %s, getResult = %s", Long.valueOf(this.f94387t - this.f94386s), Long.valueOf(System.currentTimeMillis() - this.f94387t));
        n8.e().s(985, this);
        j(10, 0, 1);
        if (1 != this.f94385r) {
            j(11, 4, 1);
        } else {
            j(10, 0, 1);
        }
        k(0);
        return a.a(this.f94385r);
    }
}
