package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.xx6;
import wq4.yx6;

/* loaded from: classes.dex */
public final class b1 {

    /* renamed from: k */
    public static final z0 f175687k = new z0(null);

    /* renamed from: l */
    public static b1 f175688l;

    /* renamed from: a */
    public final Context f175689a;

    /* renamed from: b */
    public xx6 f175690b;

    /* renamed from: c */
    public String f175691c = "";

    /* renamed from: d */
    public String f175692d = "";

    /* renamed from: e */
    public final y3 f175693e;

    /* renamed from: f */
    public final IListener f175694f;

    /* renamed from: g */
    public final e4 f175695g;

    /* renamed from: h */
    public int f175696h;

    /* renamed from: i */
    public String f175697i;

    /* renamed from: j */
    public String f175698j;

    public b1(Context context, kotlin.jvm.internal.i iVar) {
        r4 r4VarH = r4.H("__web_music_slot_mmkv_key__");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        this.f175693e = new y3(r4VarH, 15552000L);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f175694f = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.media.WebViewMusicAlbumHelper$musicPlayerListener$1
            {
                this.__eventId = -1155728636;
            }

            /* JADX WARN: Removed duplicated region for block: B:62:0x0146 A[Catch: all -> 0x01dc, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x000e, B:6:0x0014, B:11:0x0024, B:13:0x002c, B:14:0x003f, B:22:0x0086, B:23:0x0089, B:30:0x0096, B:32:0x009e, B:33:0x00ce, B:43:0x00e3, B:44:0x00ee, B:45:0x00f8, B:46:0x0102, B:47:0x010d, B:24:0x008c, B:27:0x0091, B:50:0x0118, B:53:0x0125, B:56:0x0130, B:59:0x013b, B:62:0x0146), top: B:105:0x000e }] */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r14) {
                /*
                    Method dump skipped, instructions count: 492
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.media.WebViewMusicAlbumHelper$musicPlayerListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f175695g = new e4("MicroMsg.MusicAlbumHelper", (d4) new a1(this), true);
        this.f175696h = 1;
        this.f175697i = "";
        this.f175698j = "";
        this.f175689a = context;
    }

    public final String a(String str, String str2) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return "album_" + str2 + '_' + str + '}';
    }

    public final void b(yx6 yx6Var, int i16) {
        if (yx6Var == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        String str = yx6Var.f415619i;
        Long lValueOf = Long.valueOf(yx6Var.f415620m);
        Integer numValueOf = Integer.valueOf(yx6Var.f415621n);
        String str2 = yx6Var.f415617g;
        String str3 = yx6Var.f415616f;
        Integer numValueOf2 = Integer.valueOf(yx6Var.f415618h);
        Long lValueOf2 = Long.valueOf(yx6Var.f415626s);
        String str4 = yx6Var.f415622o;
        Integer numValueOf3 = Integer.valueOf(yx6Var.f415627t);
        Integer numValueOf4 = Integer.valueOf(yx6Var.f415628u);
        String str5 = this.f175697i;
        Integer numValueOf5 = Integer.valueOf(yx6Var.f415614d);
        Integer numValueOf6 = Integer.valueOf(yx6Var.f415615e);
        Long lValueOf3 = Long.valueOf(jCurrentTimeMillis);
        Integer numValueOf7 = Integer.valueOf(i16);
        Integer numValueOf8 = Integer.valueOf(this.f175696h);
        String str6 = yx6Var.f415623p;
        m6 m6Var = z8.f181549a;
        String strA = ba.a(str6);
        Integer numValueOf9 = Integer.valueOf(yx6Var.f415629v);
        String str7 = yx6Var.f415624q;
        String strR = str7 == null || wk5.n0.K(str7) ? "" : wk5.i0.r(str7, ",", "", false);
        String str8 = yx6Var.f415625r;
        g0Var.c(19839, str, lValueOf, numValueOf, str2, str3, numValueOf2, lValueOf2, str4, numValueOf3, numValueOf4, str5, numValueOf5, numValueOf6, lValueOf3, numValueOf7, numValueOf8, strA, numValueOf9, strR, str8 == null || wk5.n0.K(str8) ? "" : wk5.i0.r(str8, ",", "", false));
    }

    public final synchronized String c(String str, String str2) {
        LinkedList<String> linkedList;
        xx6 xx6Var;
        this.f175692d = str2;
        if (x8.K0(str)) {
            return null;
        }
        g();
        if (!x8.D0(str, this.f175691c) || (xx6Var = this.f175690b) == null) {
            xx6 xx6VarD = d(str, str2);
            if (xx6VarD != null) {
                this.f175690b = xx6VarD;
                this.f175691c = str;
                linkedList = xx6VarD.f414729e;
            } else {
                linkedList = null;
            }
        } else {
            kotlin.jvm.internal.o.d(xx6Var);
            linkedList = xx6Var.f414729e;
        }
        if (x8.L0(linkedList)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("albumId", str);
            xx6 xx6Var2 = this.f175690b;
            Object obj = xx6Var2 != null ? xx6Var2.f414728d : null;
            if (obj == null) {
                obj = 0;
            }
            jSONObject.put("audioId", obj);
            if (linkedList != null) {
                for (String str3 : linkedList) {
                    if (!(str3 == null || wk5.n0.K(str3))) {
                        kotlin.jvm.internal.o.d(str);
                        yx6 yx6VarE = e(f(str3, str, str2));
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("currentTime", (yx6VarE != null ? yx6VarE.f415615e : 0) / 1000);
                        jSONObject2.put("duration", (yx6VarE != null ? yx6VarE.f415614d : 0) / 1000);
                        jSONObject2.put("playbackRate", Float.valueOf(yx6VarE != null ? yx6VarE.f415631x : 1.0f));
                        jSONObject.put(str3, jSONObject2);
                    }
                }
            }
            return jSONObject.toString();
        } catch (Exception e16) {
            m2.s("MicroMsg.MusicAlbumHelper", "getAudioListState ex:%s", e16.getMessage());
            return null;
        }
    }

    public final xx6 d(String str, String str2) throws IllegalAccessException, InstantiationException {
        byte[] bArrJ;
        Object obj = null;
        if (str == null || wk5.n0.K(str)) {
            return null;
        }
        if (str2 == null || wk5.n0.K(str2)) {
            return null;
        }
        y3 y3Var = this.f175693e;
        String strA = a(str, str2);
        r4 r4Var = (r4) y3Var.d(strA);
        if (r4Var != null && r4Var.f(strA) && (bArrJ = r4Var.j(strA)) != null) {
            if (!(bArrJ.length == 0)) {
                try {
                    Object objNewInstance = xx6.class.newInstance();
                    ((com.tencent.mm.protobuf.f) objNewInstance).parseFrom(bArrJ);
                    obj = (com.tencent.mm.protobuf.f) objNewInstance;
                } catch (Exception e16) {
                    m2.n("MultiProcessMMKV.decodeProtoBuffer", e16, "decode ProtoBuffer", new Object[0]);
                }
            }
        }
        return (xx6) obj;
    }

    public final yx6 e(String str) {
        byte[] bArrJ;
        Object obj = null;
        if (str == null || wk5.n0.K(str)) {
            return null;
        }
        y3 y3Var = this.f175693e;
        kotlin.jvm.internal.o.g(str, "<this>");
        String str2 = "audioInfo_" + str + '}';
        r4 r4Var = (r4) y3Var.d(str2);
        if (r4Var != null && r4Var.f(str2) && (bArrJ = r4Var.j(str2)) != null) {
            if (true ^ (bArrJ.length == 0)) {
                try {
                    Object objNewInstance = yx6.class.newInstance();
                    ((com.tencent.mm.protobuf.f) objNewInstance).parseFrom(bArrJ);
                    obj = (com.tencent.mm.protobuf.f) objNewInstance;
                } catch (Exception e16) {
                    m2.n("MultiProcessMMKV.decodeProtoBuffer", e16, "decode ProtoBuffer", new Object[0]);
                }
            }
        }
        return (yx6) obj;
    }

    public final String f(String str, String albumId, String str2) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(albumId, "albumId");
        return str2 + '_' + albumId + '_' + str;
    }

    public final synchronized void g() {
        iv0.r rVarB = iv0.m.b();
        if (rVarB != null) {
            if (rVarB.f272608e == null) {
                return;
            }
            iv0.o oVarA = iv0.m.a();
            if (oVarA != null) {
                r4 r4Var = (r4) this.f175693e.i();
                yx6 yx6VarE = e(rVarB.f272608e);
                if (yx6VarE != null && yx6VarE.f415615e > -1) {
                    int i16 = oVarA.f272600b;
                    if (i16 > 0) {
                        yx6VarE.f415615e = i16;
                    }
                    yx6VarE.f415614d = Math.max(0, oVarA.f272599a);
                    i(rVarB.f272608e, yx6VarE);
                    yx6 yx6VarE2 = e(rVarB.f272608e);
                    String str = yx6VarE2 != null ? yx6VarE2.f415617g : null;
                    yx6 yx6VarE3 = e(rVarB.f272608e);
                    String str2 = yx6VarE3 != null ? yx6VarE3.f415616f : null;
                    yx6 yx6VarE4 = e(rVarB.f272608e);
                    String str3 = yx6VarE4 != null ? yx6VarE4.f415630w : null;
                    if (!x8.K0(str) && !x8.K0(str2)) {
                        r4Var.A("currentAlbumIdKey_" + this.f175692d + '}', str);
                        xx6 xx6VarD = d(str, str3);
                        if (xx6VarD != null) {
                            xx6 xx6Var = this.f175690b;
                            if (xx6Var != null) {
                                xx6Var.f414728d = str2;
                            }
                            xx6VarD.f414728d = str2;
                            h(str, str3, xx6VarD);
                        }
                    }
                }
            }
        }
    }

    public final void h(String str, String str2, xx6 xx6Var) {
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        if (str2 == null || wk5.n0.K(str2)) {
            return;
        }
        try {
            ((r4) this.f175693e.i()).D(a(str, str2), xx6Var.toByteArray());
        } catch (Exception e16) {
            m2.e("MicroMsg.MusicAlbumHelper", "saveWebViewAlbumInfoInfo ex " + e16.getMessage(), null);
        }
    }

    public final void i(String str, yx6 yx6Var) {
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        try {
            r4 r4Var = (r4) this.f175693e.i();
            kotlin.jvm.internal.o.g(str, "<this>");
            r4Var.D("audioInfo_" + str + '}', yx6Var.toByteArray());
        } catch (Exception e16) {
            m2.e("MicroMsg.MusicAlbumHelper", "saveWebViewAudioInfo ex " + e16.getMessage(), null);
        }
    }
}
