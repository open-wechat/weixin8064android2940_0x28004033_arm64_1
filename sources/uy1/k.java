package uy1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Looper;
import bv4.n0;
import bv4.w;
import com.tencent.mm.autogen.events.ExtAgentLifeEvent;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.pluginsdk.model.app.z;
import com.tencent.mm.pluginsdk.model.g2;
import com.tencent.mm.pluginsdk.model.i2;
import com.tencent.mm.pluginsdk.model.y2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.ca;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y8;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import cs.q0;
import eo.d0;
import ht4.o0;
import ht4.x0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import qd3.p;
import rg0.j1;
import s53.c0;
import sn0.g0;
import vn.r;

@cv4.b
/* loaded from: classes9.dex */
public class k extends w {

    /* renamed from: t */
    public static boolean f376859t;

    /* renamed from: d */
    public r2 f376860d;

    /* renamed from: e */
    public y8 f376861e;

    /* renamed from: f */
    public ca f376862f;

    /* renamed from: g */
    public vy1.a f376863g;

    /* renamed from: h */
    public final HashMap f376864h = new HashMap();

    /* renamed from: i */
    public final g2 f376865i = new e(this);

    /* renamed from: m */
    public final q3 f376866m = new f(this, Looper.getMainLooper());

    /* renamed from: n */
    public final LinkedList f376867n = new LinkedList();

    /* renamed from: o */
    public final q3 f376868o = new g(this, Looper.getMainLooper());

    /* renamed from: p */
    public final o0 f376869p = new h(this);

    /* renamed from: q */
    public final x0 f376870q = new i(this);

    /* renamed from: r */
    public boolean f376871r = true;

    /* renamed from: s */
    public boolean f376872s = false;

    static {
        int iA = r.a();
        try {
            if (!Build.CPU_ABI.contains("armeabi")) {
                m2.e("hakon SilkCodec", "x86 machines not supported.", null);
            } else if ((iA & 1024) != 0) {
                k.class.getClassLoader();
                d0.n("wechatvoicesilk");
            } else if ((iA & 512) != 0) {
                m2.e("hakon SilkCodec", "load library failed! silk don't support armv6!!!!", null);
            } else {
                m2.e("hakon SilkCodec", "load library failed! silk don't support armv5!!!!", null);
            }
        } catch (Exception unused) {
            m2.e("hakon SilkCodec", "load library failed!", null);
        }
        f376859t = false;
    }

    public static r2 da() {
        j1.b().c();
        if (ga().f376860d == null) {
            ga().f376860d = new r2(n8.b().t());
        }
        return ga().f376860d;
    }

    public static k ga() {
        return (k) n0.c(k.class);
    }

    public static vy1.a ma() {
        j1.b().c();
        if (ga().f376863g == null) {
            ga().f376863g = new vy1.a(n8.b().t());
        }
        return ga().f376863g;
    }

    public static y8 sa() {
        j1.b().c();
        if (ga().f376861e == null) {
            ga().f376861e = new y8(n8.b().t());
        }
        return ga().f376861e;
    }

    public static ca ya() {
        j1.b().c();
        if (ga().f376862f == null) {
            ga().f376862f = new ca(n8.b().t());
        }
        return ga().f376862f;
    }

    public final void Ba(boolean z16) {
        if (this.f376871r) {
            if (z16 && this.f376872s) {
                m2.j("MicroMsg.SubCoreExt", "fromStartApp and already try to init", null);
            } else if (z16 || f376859t) {
                m2.j("MicroMsg.SubCoreExt", "initLocalVoiceControl,fromStartApp:%s,hasTryToInit:%s,hasCallApi:%s", Boolean.valueOf(z16), Boolean.valueOf(this.f376872s), Boolean.valueOf(f376859t));
                this.f376871r = false;
                j1.e().k(new j(this), 10000L);
            }
        }
    }

    public void Ca(long j16) {
        boolean z16;
        if (j16 <= 0) {
            return;
        }
        try {
            k8 k8Var = (k8) n8.b().v();
            int i16 = 0;
            while (true) {
                List list = k8Var.f183571g;
                if (i16 >= ((LinkedList) list).size()) {
                    z16 = false;
                    break;
                } else {
                    if (((c0) ((LinkedList) list).get(i16)).c(j16)) {
                        z16 = true;
                        break;
                    }
                    i16++;
                }
            }
            if (z16) {
                ((k8) n8.b().v()).hb(g0.ch("talker-ignore", j16));
            } else {
                m2.e("MicroMsg.SubCoreExt", "msgId is out of range, " + j16, null);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.SubCoreExt", e16.getMessage(), null);
            m2.n("MicroMsg.SubCoreExt", e16, "", new Object[0]);
        }
    }

    public void aa(String str, LinkedList linkedList) {
        if (x8.K0(str) || linkedList == null || linkedList.size() <= 0) {
            return;
        }
        if (i2.f179043f == null) {
            i2.f179043f = new i2();
        }
        i2 i2Var = i2.f179043f;
        Context context = a3.f181960a;
        g2 g2Var = this.f376865i;
        i2Var.getClass();
        if (!i2.f179042e && j1.a()) {
            ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
            com.tencent.mm.pluginsdk.model.app.f fVarFa = p.fa();
            fVarFa.getClass();
            x3.h(new com.tencent.mm.pluginsdk.model.app.g(fVarFa, 14, i2Var));
            i2.f179042e = true;
        }
        if (!j1.a() || context == null || linkedList.size() == 0) {
            return;
        }
        i2Var.f179044d = g2Var;
        y2 y2Var = new y2(str, linkedList);
        l5.da().getClass();
        j1.n().f345592b.g(new com.tencent.mm.pluginsdk.model.app.q3(14, y2Var));
    }

    public d3 fa(long j16) {
        if (!j1.a() || j16 <= 0) {
            return null;
        }
        return ((o3) n8.b().r()).p(j16);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        z zVarGa = l5.ga();
        if (zVarGa != null) {
            zVarGa.add(this.f376869p);
        }
        SharedPreferences sharedPreferencesD = a3.d();
        this.f376872s = sharedPreferencesD.getBoolean("hasTryToInitVoiceControlData", false);
        f376859t = sharedPreferencesD.getBoolean("hasCallVoiceControlApi", false);
        m2.j("MicroMsg.SubCoreExt", "onAccountPostReset,hasTryToInit:%s,hasCallApi:%s", Boolean.valueOf(this.f376872s), Boolean.valueOf(f376859t));
        Ba(true);
        cz1.e.d();
        z7 z7VarA = z7.a(j1.u().e());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        z7 z7VarA2 = z7.a(j1.u().e() + "image/ext/pcm");
        String str2 = z7VarA2.f199965f;
        if (str2 != null) {
            String strK2 = e8.k(str2, false, false);
            if (!str2.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        z2 z2VarO3 = b3Var.o(z7VarA2, null);
        if (!(z2VarO3.a() ? z2VarO3.f199952a.B(z2VarO3.f199953b) : false)) {
            z2 z2VarO4 = b3Var.o(z7VarA2, z2VarO3);
            if (z2VarO4.a()) {
                z2VarO4.f199952a.t(z2VarO4.f199953b);
            }
        }
        String strE = j1.u().e();
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.SubCoreExt", "summerpcm accPath[%s] [%s]", strE, new c4());
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        z zVarGa = l5.ga();
        if (zVarGa != null) {
            zVarGa.remove(this.f376869p);
        }
        ExtAgentLifeEvent extAgentLifeEvent = new ExtAgentLifeEvent();
        extAgentLifeEvent.f51536g.getClass();
        if (!extAgentLifeEvent.e()) {
            m2.e("MicroMsg.SubCoreExt", "ExtAgentLifeEvent event fail in onAccountRelease", null);
        }
        if (i2.f179043f == null) {
            i2.f179043f = new i2();
        }
        i2 i2Var = i2.f179043f;
        i2Var.getClass();
        if (j1.a()) {
            i2.f179042e = false;
            l5.da().a(14, i2Var);
        }
        HashSet hashSet = cz1.e.f206997a;
    }
}
