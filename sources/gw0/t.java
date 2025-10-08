package gw0;

import bv4.n0;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInputNewCgi;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import ho4.h0;
import ho4.k0;
import io.flutter.embedding.android.KeyboardMap;
import java.util.HashMap;
import vn.v1;

/* loaded from: classes13.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f256579d;

    public t(v vVar, q qVar) {
        this.f256579d = vVar;
    }

    public void a() {
        String userName;
        v vVar = this.f256579d;
        vVar.E = vVar.f256584h >= 15;
        vVar.F = qy1.d.g().c(new RepairerConfigVoiceInputNewCgi()) == 1;
        int i16 = vVar.f256584h;
        vVar.G = i16 == 15 || i16 == 17;
        m2.j("MicroMsg.SceneVoiceInputAddr", "initDeviceInLock time %s removeVad:%s", Long.valueOf(System.currentTimeMillis()), Boolean.TRUE);
        vVar.f256593t = ((k0) n0.c(k0.class)).ig(h0.f263798c, new s(this));
        long jNanoTime = System.nanoTime() & KeyboardMap.kValueMask;
        if (jNanoTime < 0) {
            jNanoTime = Math.abs(jNanoTime);
        }
        String strValueOf = String.valueOf(jNanoTime);
        try {
            String str = v.C;
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = a3.f199467a;
            z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            r6 r6Var = new r6(z7.a(str));
            if (!r6Var.m()) {
                r6Var.k();
            }
            r6Var.l();
        } catch (Exception e16) {
            m2.n("MicroMsg.SceneVoiceInputAddr", e16, "delete file failed", new Object[0]);
        }
        wk.w wVar = new wk.w(16000, 1, 3);
        vVar.f256592s = wVar;
        wVar.f392685m = -19;
        wVar.i(false);
        bl.f fVar = new bl.f(16000, 23900);
        vVar.f256594u = fVar;
        String str3 = v.C;
        if (!fVar.b(str3)) {
            m2.e("MicroMsg.SceneVoiceInputAddr", "init speex writer failed", null);
            vVar.f256594u.d();
            vVar.f256594u = null;
            vVar.b(5, -1, -1);
            return;
        }
        if (vVar.f256584h == 13 && !x8.K0(vVar.f256588o)) {
            bl.f fVar2 = new bl.f(16000, 23900);
            vVar.f256595v = fVar2;
            if (!fVar2.b(vVar.f256588o)) {
                m2.e("MicroMsg.SceneVoiceInputAddr", "init mVoiceWriter speex writer failed", null);
                vVar.f256595v.d();
                vVar.f256595v = null;
                return;
            }
        }
        int i17 = v1.f384945m.f384863i;
        if (i17 > 0) {
            vVar.f256592s.h(i17, true);
        } else {
            vVar.f256592s.h(5, false);
        }
        vVar.f256592s.g(50);
        vVar.f256592s.j(false);
        g gVar = new g(str3, strValueOf, String.valueOf(0), vVar.f256590q, vVar.f256584h, vVar.f256585i, true);
        vVar.f256597x = gVar;
        boolean z16 = vVar.E;
        String str4 = vVar.f256587n;
        if (z16 && vVar.F) {
            m2.j("MicroMsg.SceneVoiceInputAddr", "init VoiceInputController", null);
            userName = str4;
            f0 f0Var = new f0(null, vVar.f256591r, str3, new z(strValueOf), vVar.f256584h, vVar.f256585i);
            vVar.f256598y = f0Var;
            try {
                f0Var.f256504r = System.currentTimeMillis();
                if (d3.E4(userName) || d3.h4(userName)) {
                    vVar.f256598y.f256506t = userName;
                }
                z zVar = vVar.f256598y.f256487a;
                String strB = zVar != null ? zVar.b() : null;
                if (strB == null) {
                    strB = "";
                }
                vVar.f256599z = strB;
                f0 f0Var2 = vVar.f256598y;
                if (f0Var2 != null) {
                    m2.j("MicroMsg.VoiceInputController", "setSendEmpty voiceId:".concat(strB), null);
                    f0Var2.f256500n = strB;
                    f0Var2.f256499m = true;
                    vVar.f256598y.f();
                }
                if (!vVar.f256594u.c()) {
                    vVar.b(5, -1, -1);
                    return;
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.SceneVoiceInputAddr", e17, "init VoiceInputController failed", new Object[0]);
                vVar.b(6, -1, -1);
            }
        } else {
            userName = str4;
            if (gVar instanceof g) {
                try {
                    gVar.f256523q = Long.valueOf(System.currentTimeMillis());
                    vVar.f256599z = ((g) vVar.f256597x).f256517h.b();
                    if (!vVar.f256594u.c()) {
                        vVar.b(5, -1, -1);
                        return;
                    }
                } catch (Exception e18) {
                    m2.n("MicroMsg.SceneVoiceInputAddr", e18, "createShortSentence error", new Object[0]);
                    vVar.b(6, -1, -1);
                }
            }
        }
        wk.w wVar2 = vVar.f256592s;
        wVar2.f392697y = vVar.A;
        if (!wVar2.k()) {
            m2.e("MicroMsg.SceneVoiceInputAddr", "start record failed", null);
            vVar.b(8, -1, -1);
            return;
        }
        if (vVar.G) {
            jw0.j jVar = jw0.j.f284401a;
            String voiceId = vVar.f256599z;
            kotlin.jvm.internal.o.g(userName, "userName");
            kotlin.jvm.internal.o.g(voiceId, "voiceId");
            int i18 = vVar.f256585i;
            m2.j("MicroMsg.VoiceInputReporter", "reportStartVoiceInput startScene:%s, userName:%s, voiceId:%s", Integer.valueOf(i18), userName, voiceId);
            jw0.j.f284404d = userName;
            HashMap map = new HashMap();
            map.put("view_id", "speech_to_text_button");
            map.put("stt_trig_scenes", Integer.valueOf(i18));
            map.put("chat_username", userName);
            map.put("voiceid", voiceId);
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("trigger_voice_input", map, 35268);
        }
        b bVar = vVar.f256591r;
        if (bVar != null) {
            bVar.d();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f256579d) {
            a();
        }
    }
}
