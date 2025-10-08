package wm4;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.plugin.xlabeffect.IWaveVideoModelResMgr;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import dl.s2;
import kotlin.jvm.internal.o;
import wm4.k2;

/* loaded from: classes.dex */
public final class k2 {

    /* renamed from: a */
    public static final k2 f393808a = new k2();

    /* renamed from: b */
    public static final String f393809b = (vj0.b.h() + "voip") + "/Models";

    /* renamed from: c */
    public static final IWaveVideoModelResMgr f393810c = new IWaveVideoModelResMgr();

    /* renamed from: d */
    public static final kotlinx.coroutines.x0 f393811d;

    /* renamed from: e */
    public static final IListener f393812e;

    /* renamed from: f */
    public static int f393813f;

    static {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f393811d = kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f393812e = new IListener<CheckResUpdateCacheFileEvent>(b0Var) { // from class: com.tencent.mm.plugin.xlabeffect.WaveVideoModelResMgr$checkResUpdateCacheFileEventListener$1
            {
                this.__eventId = 905296653;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
                o.g(event, "event");
                s2 s2Var = event.f51400g;
                int i16 = s2Var.f214046a;
                boolean z16 = s2Var.f214050e;
                if (i16 != 188 || !z16) {
                    return false;
                }
                int i17 = s2Var.f214047b;
                z7 z7VarA = z7.a(s2Var.f214048c);
                String str = z7VarA.f199965f;
                if (str != null) {
                    String strK = e8.k(str, false, false);
                    if (!str.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                    k2.f393808a.d(s2Var.f214048c, i17);
                } else {
                    m2.e("MicroMsg.WaveVideoModelResMgr", "file not exits :%s", s2Var.f214048c);
                }
                return true;
            }
        };
    }

    public final String a(int i16) {
        String str = f393809b;
        if (i16 == 1) {
            return str + "/roi_facetext.xnet";
        }
        if (i16 == 2) {
            return str + "/roi_saliencymap.xnet";
        }
        if (i16 != 3) {
            return null;
        }
        return str + "/finder_sr.xnet";
    }

    public final String b(int i16) {
        String strMa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).ma(188, i16);
        Integer numValueOf = strMa != null ? Integer.valueOf(strMa.length()) : null;
        if (numValueOf == null || !new ji5.k(7, 256).k(numValueOf.intValue())) {
            return "md5invalid";
        }
        String strSubstring = strMa.substring(numValueOf.intValue() - 7);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void c(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WaveVideoModelResMgr", "prepareConfig subtype=" + i16 + " exptSwitch=" + i17, null);
        IWaveVideoModelResMgr iWaveVideoModelResMgr = f393810c;
        if (i16 == 1) {
            iWaveVideoModelResMgr.setExptSwitch(1, i17);
        } else {
            if (i16 != 2) {
                return;
            }
            iWaveVideoModelResMgr.setExptSwitch(2, i17);
        }
    }

    public final boolean d(String str, int i16) {
        r6 r6Var = new r6(f393809b);
        if (!r6Var.m()) {
            try {
                r6Var.H();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WaveVideoModelResMgr", e16, "create modelPathDir failed:%s", r6Var);
                return false;
            }
        }
        String strA = a(i16);
        if (strA != null && str != null) {
            z = w6.d(str, strA, false) > 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WaveVideoModelResMgr", "saveModelToModelRoot: from " + str + " to " + strA + " results: " + z, null);
        }
        return z;
    }
}
