package c71;

import android.content.Context;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes8.dex */
public class v1 implements q1 {

    /* renamed from: h */
    public static v1 f19977h;

    /* renamed from: d */
    public boolean f19978d = false;

    /* renamed from: e */
    public boolean f19979e = true;

    /* renamed from: f */
    public boolean f19980f = false;

    /* renamed from: g */
    public final h71.i f19981g = new t1(this);

    public v1() {
        ((u1) bv4.n0.c(u1.class)).ie(this);
    }

    public static v1 n() {
        if (f19977h == null) {
            synchronized (v1.class) {
                if (f19977h == null) {
                    f19977h = new v1();
                }
            }
        }
        return f19977h;
    }

    @Override // c71.q1
    public void K4(String str) {
        if (this.f19979e) {
            return;
        }
        p71.h.o().K4(str);
    }

    @Override // c71.q1
    public String Q6(String str) {
        if (!this.f19979e) {
            p71.h.o().getClass();
            return str;
        }
        if (!x8.K0(str)) {
            if (!(!x8.K0(str) && str.startsWith("http://127.0.0.1"))) {
                try {
                    return h71.l.b().f259576a.b(str, true, true, MimeTypes.VIDEO_MP4, 90);
                } catch (Exception e16) {
                    j71.g.p(6, "MicroMsg.SameLayer.VideoCore", "getProxyUrl exception", e16);
                }
            }
        }
        return str;
    }

    @Override // c71.q1
    public h9.j W3() {
        if (this.f19979e) {
            return null;
        }
        return p71.h.o().f325580e;
    }

    public void b(String str, long j16, long j17) {
        if (!this.f19979e) {
            p71.h.o().n(str, j16, j17);
            return;
        }
        try {
            h71.l.b().d(str, j17);
        } catch (Exception e16) {
            j71.g.p(6, "MicroMsg.SameLayer.VideoCore", "preload exception", e16);
        }
    }

    public final String f(String str) {
        com.tencent.mm.vfs.x1 x1VarM;
        String strD = vj0.b.D();
        if (!strD.endsWith("/")) {
            strD = strD.concat("/");
        }
        String str2 = strD + str + "/";
        try {
            if (!w6.v(str2)) {
                m2.s("MicroMsg.SameLayer.VideoCore", "mkdirs fail 1, maybe dir exist:%s", str2);
                z7 z7VarA = z7.a(str2);
                boolean z16 = false;
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null && x1VarM.f199922f) {
                    z16 = true;
                }
                if (!z16) {
                    m2.s("MicroMsg.SameLayer.VideoCore", "mkdirs fail 2, not dir:%s", str2);
                    w6.h(str2);
                    if (!w6.v(str2)) {
                        m2.s("MicroMsg.SameLayer.VideoCore", "mkdirs fail 3, no space? dir:%s", str2);
                        return null;
                    }
                }
            }
            m2.j("MicroMsg.SameLayer.VideoCore", "ensureDir %s:%s", str, str2);
            return str2;
        } catch (Throwable th6) {
            m2.e("MicroMsg.SameLayer.VideoCore", "mkdirs exception:%s", th6);
            return null;
        }
    }

    @Override // c71.q1
    public long i0(String str, long j16, long j17) {
        if (!this.f19979e) {
            return p71.h.o().i0(str, j16, j17);
        }
        try {
            return h71.l.b().a(str);
        } catch (Exception e16) {
            j71.g.p(6, "MicroMsg.SameLayer.VideoCore", "getCachedBytes exception", e16);
            return 0L;
        }
    }

    public String l(String str) {
        Uri uri = Uri.parse(str);
        String string = uri.toString();
        if (str != null) {
            try {
                if (uri.getHost().equals("mpvideo.qpic.cn") && uri.getQueryParameter(TPReportKeys.Common.COMMON_VID) != null) {
                    string = uri.getPath() + "_" + uri.getQueryParameter(TPReportKeys.Common.COMMON_VID);
                    String queryParameter = uri.getQueryParameter("format_id");
                    if (queryParameter != null) {
                        string = string + "_" + queryParameter;
                    }
                    m2.j("MicroMsg.SameLayer.VideoCore", "[TRACE_VIDEO_PRELOAD] cachekey = %s", string);
                }
            } catch (Exception unused) {
            }
        }
        return string;
    }

    public void o(Context context, boolean z16, boolean z17, i71.a aVar, h71.d dVar) {
        if (this.f19978d) {
            m2.j("MicroMsg.SameLayer.VideoCore", "init already, current enableProxy:%s", Boolean.valueOf(this.f19979e));
            return;
        }
        m2.j("MicroMsg.SameLayer.VideoCore", "init, enableProxy:%s, enableHlsProxy:%s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        boolean z18 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f19978d = true;
        this.f19980f = z17;
        this.f19979e = z16;
        if (z16) {
            String strF = f("wxvideocache");
            if (x8.K0(strF)) {
                this.f19979e = false;
                m2.j("MicroMsg.SameLayer.VideoCore", "init, disableProxy for cache dir make fail", null);
                ((bf1.c) aVar).g(-1);
            } else {
                Context applicationContext = context.getApplicationContext();
                if (e71.a.f219491r == null) {
                    synchronized (e71.a.class) {
                        if (e71.a.f219491r == null) {
                            e71.a.f219491r = new e71.a(applicationContext);
                        }
                    }
                }
                e71.a aVarA = e71.a.a();
                String str = z.f182616a;
                aVarA.f219493b = false;
                e71.a.a().f219502k = 1048576L;
                e71.a.a().f219501j = 536870912L;
                e71.a.a().f219494c = true;
                e71.a.a().f219495d = true;
                e71.a.a().f219496e = true;
                e71.a.a().f219497f = z17;
                e71.a.a().f219498g = false;
                e71.a.a().f219503l = 3;
                e71.a.a().f219504m = new w1();
                e71.a.a().f219507p = new f71.j();
                e71.a.a().f219505n = aVar;
                e71.a.a().f219508q = dVar;
                e71.a.a().f219506o = this.f19981g;
                e71.a.a().f219500i = strF;
                e71.a.a().f219499h = f("wxvideotmp");
                if (h71.l.f259575c == null) {
                    synchronized (h71.l.class) {
                        if (h71.l.f259575c == null) {
                            h71.l.f259575c = new h71.l();
                        }
                    }
                }
            }
        }
        m2.j("MicroMsg.SameLayer.VideoCore", "init, costTimeMs:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
