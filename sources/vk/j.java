package vk;

import android.app.Activity;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.modelbase.b1;
import com.tencent.mm.modelbase.c1;
import com.tencent.mm.modelbase.w0;
import com.tencent.mm.modelbase.x0;
import com.tencent.mm.modelbase.y0;
import com.tencent.mm.modelbase.z0;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceResumeIgnoreOther;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dw0.d1;
import dw0.e0;
import dw0.v0;
import ho4.g0;
import ho4.j0;
import ho4.k0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import p53.t0;
import v55.p;

/* loaded from: classes13.dex */
public class j implements c1 {

    /* renamed from: q */
    public static String f383659q;

    /* renamed from: a */
    public wk.h f383660a;

    /* renamed from: b */
    public final Context f383661b;

    /* renamed from: c */
    public boolean f383662c;

    /* renamed from: d */
    public final int f383663d;

    /* renamed from: e */
    public z0 f383664e;

    /* renamed from: f */
    public b1 f383665f;

    /* renamed from: g */
    public w0 f383666g;

    /* renamed from: h */
    public String f383667h;

    /* renamed from: i */
    public boolean f383668i;

    /* renamed from: j */
    public boolean f383669j;

    /* renamed from: k */
    public final float f383670k;

    /* renamed from: l */
    public final List f383671l;

    /* renamed from: m */
    public final ik.a f383672m;

    /* renamed from: n */
    public final boolean f383673n;

    /* renamed from: o */
    public y0 f383674o;

    /* renamed from: p */
    public x0 f383675p;

    public j(Context context, int i16, float f16) {
        this(context, i16);
        this.f383670k = f16;
    }

    public boolean a() {
        wk.h hVar = this.f383660a;
        return hVar != null && hVar.getStatus() == 2;
    }

    public boolean b() {
        wk.h hVar = this.f383660a;
        if (hVar == null) {
            return false;
        }
        return hVar.isPlaying();
    }

    public boolean c(boolean z16) {
        z0 z0Var;
        w0 w0Var;
        if (this.f383660a == null) {
            return false;
        }
        w0 w0Var2 = this.f383666g;
        ik.a aVar = this.f383672m;
        if (w0Var2 != null) {
            boolean zC = aVar.C(z16, false);
            m2.j("MicroMsg.SceneVoicePlayer", "back pause ret:%s", Boolean.valueOf(zC));
            if (zC && (w0Var = this.f383666g) != null) {
                ((com.tencent.mm.ui.chatting.w0) w0Var).q(true);
            }
            m2.j("MicroMsg.SceneVoicePlayer", "backplay Player abandonFocus focus helper, needFocusOnPlay: %s, hasAudioFocus: %s", Boolean.valueOf(this.f383668i), Boolean.FALSE);
            return zC;
        }
        boolean zC2 = aVar.C(z16, true);
        m2.j("MicroMsg.SceneVoicePlayer", "pause ret:%s", Boolean.valueOf(zC2));
        if (zC2 && (z0Var = this.f383664e) != null) {
            z0Var.k(z16);
        }
        m2.j("MicroMsg.SceneVoicePlayer", "jacks Player abandonFocus focus helper, needFocusOnPlay: %s, hasAudioFocus: %s", Boolean.valueOf(this.f383668i), Boolean.FALSE);
        return zC2;
    }

    public boolean d() {
        if (this.f383660a == null) {
            return false;
        }
        m2.j("MicroMsg.SceneVoicePlayer", "resume", null);
        ik.a aVar = this.f383672m;
        wk.h hVar = aVar.f270554q;
        boolean zResume = hVar != null ? hVar.resume() : false;
        if (zResume) {
            aVar.q("music", 2);
            if (nf1.f.f310832h.i()) {
                aVar.f270553p = false;
            }
            aVar.z(aVar.f270553p);
        }
        if (!aVar.f270552o) {
            if (js4.d.g()) {
                m2.j("MicroMsg.SceneVoiceAudioManager", "resumePlaying set mute false", null);
                wk.h hVar2 = aVar.f270554q;
                if (hVar2 != null) {
                    hVar2.setMute(false);
                }
            } else {
                j0 j0VarIg = ((k0) n0.c(k0.class)).ig(g0.f263796c, aVar.f270548k);
                aVar.f270549l = j0VarIg;
                aVar.f270552o = j0VarIg != null ? ((io4.e) j0VarIg).f271784c : false;
            }
        }
        w0 w0Var = this.f383666g;
        if (w0Var != null) {
            ((com.tencent.mm.ui.chatting.w0) w0Var).q(false);
        }
        m2.j("MicroMsg.SceneVoicePlayer", "jacks Player requestFocus focus helper, needFocusOnPlay: %s, hasAudioFocus: %s", Boolean.valueOf(this.f383668i), Boolean.FALSE);
        return zResume;
    }

    public void e(boolean z16) {
        this.f383672m.a(z16);
    }

    public boolean f(String filepath, boolean z16, boolean z17, int i16) {
        wk.h hVar;
        Boolean boolValueOf = Boolean.valueOf(z16);
        Boolean boolValueOf2 = Boolean.valueOf(z17);
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = this.f383663d;
        m2.j("MicroMsg.SceneVoicePlayer", "start file name:[%s] speakerOn:[%b], isFullPath: %s, type: %s, userType: %s", filepath, boolValueOf, boolValueOf2, numValueOf, Integer.valueOf(i17));
        nh5.a.g(null, filepath.length() > 0);
        f383659q = this.f383667h;
        this.f383667h = filepath;
        if (!w6.k(z17 ? filepath : ((y40.b) ((t0) n0.c(t0.class))).vb(p.f378949j, filepath, false))) {
            Object[] objArr = new Object[2];
            objArr[0] = filepath;
            if (!z17) {
                filepath = ((y40.b) ((t0) n0.c(t0.class))).vb(p.f378949j, filepath, false);
            }
            objArr[1] = filepath;
            m2.e("MicroMsg.SceneVoicePlayer", "start, file %s not exist!, fullPath: %s", objArr);
            return false;
        }
        if (i16 == -1) {
            i16 = x8.K0(filepath) ? -1 : v0.d(p.f378949j, filepath, i17, z17) ? 0 : v0.e(filepath, i17, z17) ? 2 : 1;
        }
        Context context = this.f383661b;
        if (i16 == 0) {
            if (context != null) {
                this.f383660a = new d1(context);
            } else {
                this.f383660a = new d1();
            }
        } else if (i16 == 1) {
            if (context != null) {
                this.f383660a = new dw0.k0(context);
            } else {
                this.f383660a = new dw0.k0();
            }
        } else if (i16 == 2) {
            float f16 = this.f383670k;
            if (context != null) {
                this.f383660a = new e0(context, f16);
            } else {
                this.f383660a = new e0(f16);
            }
            this.f383660a.i(new b(this));
        }
        wk.h hVar2 = this.f383660a;
        ik.a aVar = this.f383672m;
        if (hVar2 != null) {
            m2.j("MicroMsg.SceneVoicePlayer", "init player success %s", Integer.valueOf(hashCode()));
            aVar.f270554q = this.f383660a;
        } else {
            m2.e("MicroMsg.SceneVoicePlayer", "init player failed %s", Integer.valueOf(hashCode()));
        }
        wk.h hVar3 = aVar.f270554q;
        if (hVar3 != null) {
            hVar3.h(false);
        }
        if (aVar.f270550m) {
            j0 j0VarIg = ((k0) n0.c(k0.class)).ig(g0.f263796c, aVar.f270548k);
            aVar.f270549l = j0VarIg;
            aVar.f270552o = j0VarIg != null ? ((io4.e) j0VarIg).f271784c : false;
        }
        aVar.f270551n = true;
        if (nf1.f.f310832h.j()) {
            aVar.q("music", 1);
        } else {
            aVar.q("music", 2);
        }
        aVar.f270553p = z16;
        if (nf1.f.sa() || nf1.f.ma()) {
            m2.j("MicroMsg.SceneVoicePlayer", "headset plugged: %b, bluetoothon: %b", Boolean.valueOf(nf1.f.sa()), Boolean.valueOf(nf1.f.ma()));
            aVar.f270553p = false;
        }
        aVar.z(aVar.f270553p);
        i iVar = new i(this);
        wk.h hVar4 = this.f383660a;
        if (hVar4 != null) {
            hVar4.b(iVar);
        }
        d dVar = new d(this);
        wk.h hVar5 = this.f383660a;
        if (hVar5 != null) {
            hVar5.a(dVar);
        }
        if (!z17) {
            filepath = i17 == 0 ? ((y40.b) ((t0) n0.c(t0.class))).vb(p.f378949j, filepath, false) : null;
        }
        o.g(filepath, "filepath");
        if (aVar.f270550m && (hVar = aVar.f270554q) != null) {
            hVar.setMute(!aVar.f270552o);
        }
        wk.h hVar6 = aVar.f270554q;
        o.d(hVar6);
        if (!hVar6.d(filepath, aVar.f270553p, 0)) {
            m2.j("MicroMsg.SceneVoiceAudioManager", "start play error fileName[" + filepath + "], [" + aVar.f270553p + ']', null);
            aVar.p("music");
        }
        m2.j("MicroMsg.SceneVoicePlayer", "jacks Player requestFocus focus helper, needFocusOnPlay: %s", Boolean.valueOf(this.f383668i));
        return true;
    }

    public void g(boolean z16) {
        b1 b1Var;
        wk.h hVar = this.f383660a;
        if (hVar == null) {
            m2.e("MicroMsg.SceneVoicePlayer", "stop player failed cause player is null %s", Integer.valueOf(hashCode()));
            return;
        }
        hVar.stop();
        this.f383660a.b(null);
        this.f383660a.i(null);
        m2.j("MicroMsg.SceneVoicePlayer", "stop player abandon focus, needFocusOnPlay: %s, hasAudioFocus: %s, abandonFocusOnStop: %s", Boolean.valueOf(this.f383668i), Boolean.FALSE, Boolean.valueOf(this.f383669j));
        ik.a aVar = this.f383672m;
        aVar.u();
        if (aVar.f270552o && aVar.f270551n) {
            j0 j0Var = aVar.f270549l;
            if (j0Var != null) {
                ((k0) n0.c(k0.class)).nh(j0Var);
            }
            aVar.f270549l = null;
            aVar.f270552o = false;
        }
        if (z16 || (b1Var = this.f383665f) == null) {
            return;
        }
        b1Var.onStop();
    }

    public j(Context context, int i16) {
        this.f383660a = null;
        this.f383661b = null;
        this.f383662c = false;
        this.f383663d = 0;
        this.f383667h = null;
        this.f383668i = true;
        this.f383669j = true;
        this.f383670k = 1.0f;
        this.f383671l = new ArrayList();
        this.f383673n = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ta(new RepairerConfigVoiceResumeIgnoreOther()) == 1;
        this.f383674o = null;
        this.f383661b = context instanceof Activity ? a3.f181960a : context;
        this.f383663d = i16;
        this.f383672m = new ik.a(new a(this));
    }
}
