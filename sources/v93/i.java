package v93;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.qqmusic.mediaplayer.CommonPlayer;
import dl.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;
import v55.n0;

/* loaded from: classes13.dex */
public class i {
    public static i W;
    public final HashMap A;
    public final rk.c B;
    public volatile boolean C;
    public volatile boolean D;
    public final n0 E;
    public long F;
    public final LinkedList G;
    public final LinkedList H;
    public final pk.b I;

    /* renamed from: J */
    public Handler f380388J;
    public Looper K;
    public b L;
    public a M;
    public final f N;
    public final Runnable O;
    public final Runnable P;
    public final rk.b Q;
    public final rk.k R;
    public final pk.g S;
    public volatile int T;
    public final Object U;
    public final yt0.e V;

    /* renamed from: a */
    public final LinkedList f380389a;

    /* renamed from: b */
    public final HashMap f380390b;

    /* renamed from: c */
    public final LinkedList f380391c;

    /* renamed from: d */
    public final HashMap f380392d;

    /* renamed from: e */
    public final LinkedList f380393e;

    /* renamed from: f */
    public final LinkedList f380394f;

    /* renamed from: g */
    public final HashMap f380395g;

    /* renamed from: h */
    public final HashMap f380396h;

    /* renamed from: i */
    public final HashMap f380397i;

    /* renamed from: j */
    public final HashMap f380398j;

    /* renamed from: k */
    public final LinkedList f380399k;

    /* renamed from: l */
    public final LinkedList f380400l;

    /* renamed from: m */
    public final HashMap f380401m;

    /* renamed from: n */
    public final LinkedList f380402n;

    /* renamed from: o */
    public volatile Set f380403o;

    /* renamed from: p */
    public final Object f380404p;

    /* renamed from: q */
    public boolean f380405q;

    /* renamed from: r */
    public boolean f380406r;

    /* renamed from: s */
    public long f380407s;

    /* renamed from: t */
    public long f380408t;

    /* renamed from: u */
    public w93.i f380409u;

    /* renamed from: v */
    public yt0.a f380410v;

    /* renamed from: w */
    public final x93.a f380411w;

    /* renamed from: x */
    public final l5[] f380412x;

    /* renamed from: y */
    public final ArrayList f380413y;

    /* renamed from: z */
    public final HashMap f380414z;

    public i() {
        LinkedList linkedList = new LinkedList();
        this.f380389a = linkedList;
        this.f380390b = new HashMap();
        LinkedList linkedList2 = new LinkedList();
        this.f380391c = linkedList2;
        this.f380392d = new HashMap();
        this.f380393e = new LinkedList();
        this.f380394f = new LinkedList();
        this.f380395g = new HashMap();
        this.f380396h = new HashMap();
        this.f380397i = new HashMap();
        this.f380398j = new HashMap();
        this.f380399k = new LinkedList();
        this.f380400l = new LinkedList();
        this.f380401m = new HashMap();
        this.f380402n = new LinkedList();
        this.f380403o = new HashSet();
        Object obj = new Object();
        this.f380404p = obj;
        this.f380405q = false;
        this.f380406r = false;
        this.f380407s = 0L;
        this.f380408t = 0L;
        this.f380410v = new yt0.a();
        this.f380411w = new x93.a();
        this.f380412x = new l5[]{null};
        this.f380413y = new ArrayList();
        this.f380414z = new HashMap();
        this.A = new HashMap();
        this.C = true;
        this.D = true;
        this.E = new n0(new i$$a());
        this.F = 0L;
        this.G = new LinkedList();
        this.H = new LinkedList();
        this.L = null;
        this.M = null;
        this.N = new l(this);
        this.O = new m(this);
        this.P = new n(this);
        this.Q = new p(this);
        this.R = new q(this);
        this.S = new s(this);
        this.T = 0;
        this.U = new Object();
        this.V = new j(this);
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "_release", null);
        linkedList.clear();
        synchronized (obj) {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                k(str, (d0) this.f380390b.remove(str));
            }
            this.f380391c.clear();
            this.f380390b.clear();
            Iterator it5 = this.f380393e.iterator();
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                k(str2, (d0) this.f380392d.remove(str2));
            }
            this.f380393e.clear();
            this.f380392d.clear();
            Iterator it6 = this.f380394f.iterator();
            while (it6.hasNext()) {
                LinkedList linkedList3 = (LinkedList) this.f380396h.remove((String) it6.next());
                if (linkedList3 != null) {
                    linkedList3.clear();
                }
            }
        }
        this.f380394f.clear();
        this.f380395g.clear();
        this.f380396h.clear();
        this.f380397i.clear();
        this.f380398j.clear();
        this.f380401m.clear();
        this.f380402n.clear();
        this.f380399k.clear();
        x3.l(this.O);
        x3.l(this.P);
        this.f380405q = false;
        this.f380406r = false;
        synchronized (this.f380412x) {
            l5 l5Var = this.f380412x[0];
            if (l5Var != null) {
                ((p5) bv4.n0.c(p5.class)).ga(l5Var);
                this.f380412x[0] = null;
            }
        }
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "removePhoneStatusWatcher", null);
        this.L = null;
        rk.c cVar = new rk.c(false);
        this.B = cVar;
        rk.b bVar = this.Q;
        rk.h hVar = cVar.f346676a;
        hVar.f346698j = bVar;
        hVar.f346700l = this.R;
        d dVar = new d();
        this.I = dVar;
        dVar.f327840e = this.S;
    }

    public static void b(i iVar, String str) {
        if (iVar.G.remove(str)) {
            iVar.f380397i.remove(str);
        }
    }

    public static void c(i iVar) {
        if (iVar.r() <= 0) {
            synchronized (iVar.f380404p) {
                iVar.f380406r = false;
            }
            x3.l(iVar.O);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!iVar.f380406r || jCurrentTimeMillis - iVar.f380408t >= 10000) {
            synchronized (iVar.f380404p) {
                iVar.f380406r = true;
            }
            iVar.f380408t = jCurrentTimeMillis;
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "stopAudioDelayIfPaused, delay_ms:%d", 600000);
            Runnable runnable = iVar.O;
            x3.l(runnable);
            x3.i(runnable, 600000);
        }
    }

    public static i s() {
        if (W == null) {
            W = new i();
        }
        return W;
    }

    public void A(String str) {
        if (t()) {
            yt0.b bVar = (yt0.b) this.f380397i.get(str);
            if (bVar != null && !TextUtils.isEmpty(bVar.f439315c) && this.B.e(bVar.f439315c)) {
                m2.j("MicroMsg.Audio.AudioPlayerMgr", "preloadMixCache cache done!", null);
                return;
            }
            synchronized (this.H) {
                if (!this.H.contains(str)) {
                    this.H.add(str);
                }
            }
            if (this.K == null || Looper.myQueue() == null) {
                m2.j("MicroMsg.Audio.AudioPlayerMgr", "Looper.myQueue() is null!", null);
            } else {
                Looper.myQueue().addIdleHandler(new o(this, str));
            }
        }
    }

    public final void B() {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "recycleStopPlayer", null);
        synchronized (this.f380404p) {
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(this.f380393e);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                d0 d0Var = (d0) this.f380392d.remove(str);
                this.f380393e.remove(str);
                if (d0Var != null) {
                    if (d0Var.f380367i) {
                        O(str, d0Var);
                        k(str, d0Var);
                    } else if (!d0Var.v()) {
                        O(str, d0Var);
                        k(str, d0Var);
                    }
                }
            }
        }
    }

    public final void C() {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "recyclePausedPlayer", null);
        synchronized (this.f380404p) {
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(this.f380393e);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                d0 d0Var = (d0) this.f380392d.get(str);
                if (d0Var != null && d0Var.v()) {
                    z(str, d0Var);
                }
            }
        }
    }

    public final void D(String str) {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "recyclePlayer", null);
        HashMap map = this.f380390b;
        int size = map.size();
        HashMap map2 = this.f380392d;
        int size2 = map2.size();
        int iR = r();
        if (size > 0 || size2 > 0 || iR > 0) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "start_player_count:%d, recycled_player_count:%d, paused_player_count:%d", Integer.valueOf(size), Integer.valueOf(size2), Integer.valueOf(iR));
        }
        if (size >= 10 || iR >= 6 || size + iR >= 8) {
            C();
        }
        String strM = m(str);
        int size3 = map.size();
        int size4 = map2.size();
        if (size3 > 0 || size4 > 0) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "start_player_count:%d, recycled_player_count:%d", Integer.valueOf(size3), Integer.valueOf(size4));
        }
        LinkedList linkedList = this.f380394f;
        if (size4 >= 50) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 != null && !str2.equalsIgnoreCase(strM)) {
                    E(str2);
                }
            }
        } else if (size4 + size3 >= 50) {
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                String str3 = (String) it5.next();
                if (str3 != null && !str3.equalsIgnoreCase(strM)) {
                    E(str3);
                }
            }
        } else {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "condition is not satisfy to do recycleStopPlayerByAppId", null);
        }
        int size5 = map2.size();
        if (size3 > 0 || size5 > 0) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "start_player_count:%d, recycled_player_count:%d", Integer.valueOf(size3), Integer.valueOf(size5));
        }
        if (size5 >= 50) {
            B();
        } else if (size3 + size5 >= 50) {
            B();
        } else {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "condition is not satisfy to do recycleAllStopPlayer", null);
        }
    }

    public final void E(String str) {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "recycleStoppedPlayerByAppId", null);
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "destroyAllStoppedAudioPlayersAndSaveStateByAppId, appId:%s", str);
        e(str);
        L();
        synchronized (this.f380404p) {
            LinkedList linkedList = (LinkedList) this.f380396h.get(str);
            if (linkedList != null && linkedList.size() != 0) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (this.B.f(str2)) {
                        this.B.r(str2);
                    }
                    d0 d0Var = (d0) this.f380392d.remove(str2);
                    this.f380393e.remove(str2);
                    if (d0Var != null) {
                        O(str2, d0Var);
                        m2.j("MicroMsg.Audio.AudioPlayerMgr", "destroy recycled player", null);
                        if (d0Var.f380367i) {
                            k(str2, d0Var);
                        } else {
                            k(str2, d0Var);
                        }
                    }
                }
                return;
            }
            m2.e("MicroMsg.Audio.AudioPlayerMgr", "there is no audioIds and players for this appId to stop", null);
        }
    }

    public void F(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.f380405q || jCurrentTimeMillis - this.f380407s >= 10000) {
            this.f380407s = jCurrentTimeMillis;
            synchronized (this.f380404p) {
                this.f380405q = true;
            }
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "releaseAudioDelayIfPaused, delay_ms:%d", Integer.valueOf(i16));
            x3.l(this.P);
            x3.i(this.P, i16);
        }
    }

    public final void G() {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "removeAndStopPlayingAudioPlayer", null);
        LinkedList linkedList = this.f380400l;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "need remove and stop player audioId : %s", str);
            R(str);
            J();
        }
        LinkedList linkedList2 = this.f380402n;
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            String str2 = (String) it5.next();
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "need remove and stop player for try audioId : %s", str2);
            R(str2);
            J();
        }
        linkedList.clear();
        linkedList2.clear();
    }

    public void H() {
        rk.c cVar = this.B;
        cVar.q(false);
        rk.h hVar = cVar.f346676a;
        hVar.getClass();
        Boolean bool = Boolean.FALSE;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "setIsOutputMixBuffer:%b", bool);
        hVar.f346711w = false;
        m2.j("MicroMsg.Mix.AudioMixPlayer", "forceMixPlay:%b", bool);
        cVar.f346682g = false;
        this.L = null;
        for (d0 d0Var : this.f380390b.values()) {
            if (d0Var != null) {
                d0Var.f380382x = null;
            }
        }
    }

    public final void I(yt0.b bVar, boolean z16, boolean z17) {
        long j16;
        w93.i iVar = (w93.i) ka3.b.c(w93.i.class);
        this.f380409u = iVar;
        if (iVar != null) {
            String str = bVar.f439313a;
            String str2 = bVar.f439314b;
            w93.h hVar = (w93.h) iVar;
            hVar.getClass();
            iv4.a.a(new w93.c(hVar, str, str2, z17));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        bVar.f439327o = jCurrentTimeMillis;
        if (z16) {
            j16 = bVar.f439331s;
            bVar.f439328p = bVar.f439330r;
        } else {
            j16 = bVar.f439333u;
            bVar.f439328p = bVar.f439332t;
        }
        if (j16 <= 0 || jCurrentTimeMillis <= j16) {
            bVar.f439329q = 0L;
        } else {
            bVar.f439329q = jCurrentTimeMillis - j16;
        }
    }

    public final void J() {
        w93.i iVar = (w93.i) ka3.b.c(w93.i.class);
        this.f380409u = iVar;
        if (iVar != null) {
            ((w93.h) iVar).getClass();
            synchronized (w93.h.f389973i) {
                w93.h.f389967c++;
            }
        }
    }

    public final void K(yt0.b bVar) {
        w93.i iVar = (w93.i) ka3.b.c(w93.i.class);
        this.f380409u = iVar;
        if (iVar != null) {
            String str = bVar.f439313a;
            String str2 = bVar.f439314b;
            w93.h hVar = (w93.h) iVar;
            hVar.getClass();
            iv4.a.a(new w93.b(hVar, str, str2));
        }
    }

    public void L() {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "resetSpeaker", null);
        if (!this.D && ((AudioManager) this.E.b()).getMode() == 3) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "set speaker on and reset mode to MODE_NORMAL", null);
            ((AudioManager) this.E.b()).setSpeakerphoneOn(true);
            ((AudioManager) this.E.b()).setMode(0);
        } else if (!this.D) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "set speaker on", null);
            ((AudioManager) this.E.b()).setSpeakerphoneOn(true);
        }
        this.D = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M(java.lang.String r12, yt0.b r13) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v93.i.M(java.lang.String, yt0.b):boolean");
    }

    public final void N(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "saveCreateId, appId:%s, audioId:%s", str, str2);
        if (!this.f380394f.contains(str)) {
            this.f380394f.add(str);
        }
        if (!this.f380389a.contains(str2)) {
            this.f380389a.add(str2);
        }
        synchronized (this.f380404p) {
            LinkedList linkedList = (LinkedList) this.f380396h.get(str);
            if (linkedList == null) {
                linkedList = new LinkedList();
            }
            if (!linkedList.contains(str2)) {
                linkedList.add(str2);
            }
            this.f380396h.put(str, linkedList);
        }
    }

    public final void O(String str, d0 d0Var) {
        this.f380398j.put(str, d0Var.s());
    }

    public void P(b bVar) {
        this.L = bVar;
        a aVar = new a(1, "0");
        bVar.c(aVar);
        this.M = aVar;
        rk.c cVar = this.B;
        cVar.q(true);
        rk.h hVar = cVar.f346676a;
        hVar.getClass();
        Boolean bool = Boolean.TRUE;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "setIsOutputMixBuffer:%b", bool);
        hVar.f346711w = true;
        m2.j("MicroMsg.Mix.AudioMixPlayer", "forceMixPlay:%b", bool);
        cVar.f346682g = true;
        synchronized (this.f380404p) {
            for (d0 d0Var : this.f380390b.values()) {
                if (d0Var != null) {
                    d0Var.f380382x = bVar;
                }
            }
        }
    }

    public final boolean Q(d0 d0Var) {
        if (d0Var == null) {
            return true;
        }
        return !(d0Var.i() || d0Var.v() || d0Var.x() || d0Var.w() || d0Var.g());
    }

    public boolean R(String str) {
        d0 d0VarO = o(str);
        if (d0VarO == null) {
            m2.e("MicroMsg.Audio.AudioPlayerMgr", "stopAudio, player is null", null);
            rk.c cVar = this.B;
            if (!cVar.f(str)) {
                return false;
            }
            cVar.r(str);
            return true;
        }
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "stopAudio, audioId:%s", str);
        d0VarO.stopPlay();
        yt0.b bVar = (yt0.b) this.f380397i.get(str);
        if (bVar != null) {
            bVar.f439316d = 0;
            bVar.f439319g = true;
        }
        O(str, d0VarO);
        w(str, d0VarO);
        return true;
    }

    public final void S(String str, d0 d0Var) {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "unmarkPlayer, unmark player by audioId:%s", str);
        synchronized (this.f380404p) {
            if (this.f380393e.contains(str)) {
                this.f380392d.remove(str);
                this.f380393e.remove(str);
            }
            if (this.f380391c.contains(str)) {
                this.f380391c.remove(str);
                this.f380390b.remove(str);
            }
        }
    }

    public final void T(String str) {
        yt0.b bVar = (yt0.b) this.f380397i.get(str);
        if (bVar == null || TextUtils.isEmpty(bVar.f439314b)) {
            return;
        }
        if ((bVar.f439314b.startsWith("http://") || bVar.f439314b.startsWith("https://")) && y93.j.a(bVar.f439314b)) {
            bVar.f439315c = pa3.c.d(bVar.f439314b);
            String str2 = bVar.f439314b;
            HashMap map = this.f380414z;
            if (map.containsKey(str2)) {
                return;
            }
            map.put(bVar.f439314b, bVar.f439315c);
        }
    }

    public final void U(yt0.b bVar) {
        if (TextUtils.isEmpty(bVar.f439315c)) {
            String str = bVar.f439314b;
            HashMap map = this.f380414z;
            if (map.containsKey(str)) {
                bVar.f439315c = (String) map.get(bVar.f439314b);
            }
        }
    }

    public void a() {
        x93.a aVar = this.f380411w;
        if (aVar.f421609b) {
            aVar.getClass();
            m2.j("MicroMsg.Music.MusicAudioFocusHelper", "abandonFocus", null);
            n0 n0Var = aVar.f421608a;
            if (n0Var.b() == null) {
                return;
            }
            ((AudioManager) n0Var.b()).abandonAudioFocus(aVar.f421610c);
            aVar.f421609b = false;
        }
    }

    public final boolean d(String str) {
        yt0.b bVar;
        int iF;
        String str2;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.f380404p) {
            int size = this.f380390b.size();
            boolean z16 = false;
            if (size < 10) {
                this.f380400l.clear();
                m2.j("MicroMsg.Audio.AudioPlayerMgr", "playerCount:%d is not need to remove", Integer.valueOf(size));
                return false;
            }
            Iterator it = this.f380391c.iterator();
            while (it.hasNext()) {
                yt0.b bVar2 = (yt0.b) this.f380397i.get((String) it.next());
                if (bVar2 != null && (str2 = bVar2.f439314b) != null) {
                    if (map.containsKey(str2)) {
                        map.put(bVar2.f439314b, Integer.valueOf(((Integer) map.get(bVar2.f439314b)).intValue() + 1));
                        ArrayList arrayList2 = (ArrayList) map2.get(bVar2.f439314b);
                        if (!arrayList2.contains(bVar2.f439313a)) {
                            arrayList2.add(bVar2.f439313a);
                        }
                        map2.put(bVar2.f439314b, arrayList2);
                    } else {
                        map.put(bVar2.f439314b, 1);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(bVar2.f439313a);
                        map2.put(bVar2.f439314b, arrayList3);
                    }
                    if (!arrayList.contains(bVar2.f439314b)) {
                        arrayList.add(bVar2.f439314b);
                    }
                }
            }
            String str3 = "";
            int i16 = y93.h.f433259i;
            if (i16 == 0) {
                if (y93.e.d()) {
                    ((ea3.e) ((y93.c) ka3.b.c(y93.c.class))).getClass();
                    iF = com.tencent.mm.plugin.music.model.cache.ipc.n.f(3);
                } else {
                    m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
                    iF = 3;
                }
                y93.h.f433259i = iF;
                m2.j("MicroMsg.Music.PieceCacheHelper", "sRemovePlayingAudioPlayerGroupCount:%d", Integer.valueOf(iF));
                if (y93.h.f433259i == 0) {
                    y93.h.f433259i = 3;
                }
                i16 = y93.h.f433259i;
            }
            Iterator it5 = arrayList.iterator();
            boolean z17 = false;
            int i17 = i16;
            while (it5.hasNext()) {
                String str4 = (String) it5.next();
                int iIntValue = ((Integer) map.get(str4)).intValue();
                if (iIntValue >= i16) {
                    if (i17 < iIntValue) {
                        str3 = str4;
                        i17 = iIntValue;
                    }
                    if (TextUtils.isEmpty(str3)) {
                        z17 = true;
                        str3 = str4;
                    } else {
                        z17 = true;
                    }
                }
            }
            if (!z17 || (bVar = (yt0.b) this.f380397i.get(str)) == null || str3 == null || !str3.equalsIgnoreCase(bVar.f439314b)) {
                z16 = z17;
            } else {
                m2.j("MicroMsg.Audio.AudioPlayerMgr", "srcUrl is same, not remove and don't play again", null);
            }
            if (z16) {
                m2.j("MicroMsg.Audio.AudioPlayerMgr", "need to remove player", null);
                ArrayList arrayList4 = (ArrayList) map2.get(str3);
                if (arrayList4 != null && arrayList4.size() > 0) {
                    LinkedList linkedList = new LinkedList();
                    Iterator it6 = arrayList4.iterator();
                    while (it6.hasNext()) {
                        yt0.b bVar3 = (yt0.b) this.f380397i.get((String) it6.next());
                        if (bVar3 != null) {
                            linkedList.add(bVar3);
                        }
                    }
                    Collections.sort(linkedList, new u(this));
                    LinkedList linkedList2 = new LinkedList();
                    Iterator it7 = linkedList.iterator();
                    while (it7.hasNext()) {
                        linkedList2.add(((yt0.b) it7.next()).f439313a);
                    }
                    int i18 = size - 10;
                    if (i18 > 0 && linkedList2.size() > i18) {
                        int i19 = i18 + 1;
                        m2.j("MicroMsg.Audio.AudioPlayerMgr", "removeCount should be %d", Integer.valueOf(i19));
                        int size2 = linkedList2.size() - i19;
                        this.f380400l.addAll(linkedList2.subList(size2 >= 0 ? size2 : 1, linkedList2.size()));
                    } else if (i18 <= 0 || linkedList2.size() >= i18) {
                        this.f380400l.add((String) linkedList2.get(linkedList2.size() - 1));
                    } else {
                        this.f380400l.addAll(linkedList2.subList(1, linkedList2.size()));
                    }
                    m2.j("MicroMsg.Audio.AudioPlayerMgr", "need remove and stop player count : %d", Integer.valueOf(this.f380400l.size()));
                }
            } else {
                m2.j("MicroMsg.Audio.AudioPlayerMgr", "not need to remove player", null);
                this.f380400l.clear();
            }
            return z16;
        }
    }

    public final void e(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.f380410v.f439312c) && !str.equalsIgnoreCase(this.f380410v.f439312c)) {
            yt0.a aVar = this.f380410v;
            aVar.f439310a = true;
            aVar.f439311b = true;
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "reset AudioContextParam, appId:%s", str);
        }
        yt0.a aVar2 = this.f380410v;
        aVar2.f439312c = str;
        this.C = aVar2.f439311b;
    }

    public void f() {
        Boolean boolValueOf = Boolean.valueOf(this.f380410v.f439310a);
        x93.a aVar = this.f380411w;
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "mixWithOther:%b, focus:%b", boolValueOf, Boolean.valueOf(aVar.f421609b));
        boolean z16 = this.f380410v.f439310a;
        if (z16 || aVar.f421609b) {
            if (z16 && aVar.f421609b) {
                m2.j("MicroMsg.Audio.AudioPlayerMgr", "abandonFocus()", null);
                a();
                return;
            }
            return;
        }
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "requestFocus()", null);
        if (aVar.f421609b) {
            return;
        }
        n0 n0Var = aVar.f421608a;
        boolean z17 = false;
        if (n0Var.b() != null) {
            int iRequestAudioFocus = ((AudioManager) n0Var.b()).requestAudioFocus(aVar.f421610c, 3, 2);
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(iRequestAudioFocus == 1);
            m2.j("MicroMsg.Music.MusicAudioFocusHelper", "request audio focus %b", objArr);
            if (iRequestAudioFocus == 1) {
                aVar.f421609b = true;
            }
            if (iRequestAudioFocus == 1) {
                z17 = true;
            }
        }
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "requestFocus focus:%b", Boolean.valueOf(z17));
    }

    public final void g(yt0.b bVar) {
        if (bVar == null || TextUtils.isEmpty(bVar.f439314b) || !bVar.f439314b.startsWith("http")) {
            return;
        }
        if (!TextUtils.isEmpty(bVar.f439315c) && this.B.e(bVar.f439315c)) {
            return;
        }
        if (this.f380388J == null) {
            this.f380388J = new Handler(Looper.myLooper());
        }
        y93.h.f(bVar.f439314b);
        boolean zA = y93.j.a(bVar.f439314b);
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "checkNeedDownloadSrc audioId:%s, cacheValid:%b, checkCount:%d", bVar.f439313a, Boolean.valueOf(zA), Integer.valueOf(this.T));
        this.T++;
        if (zA) {
            T(bVar.f439313a);
            U(bVar);
            A(bVar.f439313a);
            return;
        }
        pk.b bVar2 = this.I;
        bVar2.getClass();
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Audio.AudioDownloadMgr", "startDownload", null);
        if (TextUtils.isEmpty(bVar.f439314b)) {
            m2.e("MicroMsg.Audio.AudioDownloadMgr", "srcUrl is null", null);
            return;
        }
        if (bVar2.f327838c.contains(bVar.f439314b)) {
            m2.e("MicroMsg.Audio.AudioDownloadMgr", "srcUrl:%s is download finish", bVar.f439314b);
            return;
        }
        if (bVar2.f327836a.containsKey(bVar.f439314b)) {
            m2.e("MicroMsg.Audio.AudioDownloadMgr", "task is exit!", null);
            return;
        }
        m2.j("MicroMsg.Audio.AudioDownloadMgr", "download src:%s, audioId:%s", bVar.f439314b, bVar.f439313a);
        pk.d dVar = new pk.d(new pk.c(new pk.a(bVar2)), bVar.f439313a, 5);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String str = bVar.f439335w;
        if (str != null) {
            concurrentHashMap.put(bVar.f439314b, str);
        }
        dVar.f327847i = new e(new na3.a(concurrentHashMap), bVar);
        dVar.f320325f = System.currentTimeMillis();
        if (pk.e.f327848e == null) {
            synchronized (pk.e.class) {
                if (pk.e.f327848e == null) {
                    pk.e.f327848e = new pk.e();
                }
            }
        }
        pk.e eVar = pk.e.f327848e;
        synchronized (eVar.f327849a) {
            dVar.f327846h = false;
            eVar.f327851c.add(dVar);
            int i17 = eVar.f327852d;
            if (eVar.f327851c.size() > i17) {
                eVar.a(i17 + 2);
            }
        }
        eVar.f327850b.execute(dVar);
        synchronized (bVar2.f327839d) {
            bVar2.f327836a.put(bVar.f439314b, dVar);
            bVar2.f327837b.add(bVar.f439314b);
        }
    }

    public final d0 h() {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "createOrReusePlayer", null);
        synchronized (this.f380404p) {
            try {
                if (this.f380392d.size() == 0) {
                    return new d0();
                }
                String str = "";
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = this.f380393e.iterator();
                d0 d0Var = null;
                long j16 = 0;
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    d0 d0Var2 = (d0) this.f380392d.get(str2);
                    if (d0Var2 != null) {
                        if (!d0Var2.f380367i) {
                            CommonPlayer commonPlayer = d0Var2.f380363e;
                            if (!(commonPlayer != null && commonPlayer.getPlayerState() == 7)) {
                                CommonPlayer commonPlayer2 = d0Var2.f380363e;
                                if (!(commonPlayer2 != null && commonPlayer2.getPlayerState() == 6)) {
                                    CommonPlayer commonPlayer3 = d0Var2.f380363e;
                                    if (commonPlayer3 != null && commonPlayer3.getPlayerState() == 9) {
                                    }
                                }
                            }
                        }
                        if (j16 == 0 || d0Var2.f380380v < j16) {
                            j16 = d0Var2.f380380v;
                            str = str2;
                            d0Var = d0Var2;
                        }
                    }
                }
                if (d0Var == null || jCurrentTimeMillis - j16 <= 500) {
                    return new d0();
                }
                m2.j("MicroMsg.Audio.AudioPlayerMgr", "player is be reuse to play again with other audio", null);
                S(str, d0Var);
                return d0Var;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    public final boolean i(String str) {
        d0 d0VarO = o(str);
        if (d0VarO == null) {
            return false;
        }
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "destroyAndRemovePlayer, audioId:%s", str);
        k(str, d0VarO);
        synchronized (this.f380404p) {
            this.f380390b.remove(str);
            this.f380391c.remove(str);
            this.f380392d.remove(str);
            this.f380393e.remove(str);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v93.i.j(java.lang.String):boolean");
    }

    public final void k(String str, d0 d0Var) {
        if (d0Var == null) {
            m2.e("MicroMsg.Audio.AudioPlayerMgr", "destroyPlayer player is null for audioId:%s", str);
            return;
        }
        if (d0Var.i() || d0Var.g() || d0Var.x() || d0Var.w() || d0Var.v()) {
            d0Var.stopPlay();
        }
        m2.j("MicroMsg.Audio.QQAudioPlayer", "release", null);
        d0Var.f380429b = null;
        d0Var.f380382x = null;
        CommonPlayer commonPlayer = d0Var.f380363e;
        if (commonPlayer != null) {
            commonPlayer.release();
            d0Var.f380363e = null;
        }
        i iVarS = s();
        synchronized (iVarS.f380413y) {
            if (iVarS.f380413y.contains(d0Var)) {
                iVarS.f380413y.remove(d0Var);
            }
        }
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "destroyPlayer stop and release player by audioId:%s", str);
    }

    public void l() {
        if (this.f380410v.f439310a && !this.D) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "mixWithOther is true, useSpeakerOn is false, return", null);
            L();
            return;
        }
        if (this.f380410v.f439310a) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "mixWithOther is true, return", null);
            return;
        }
        if (this.C && ((AudioManager) this.E.b()).getMode() != 0) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "speaker is on and reset speaker", null);
            L();
            return;
        }
        if (this.C) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "speaker is on, do nothing", null);
            return;
        }
        if (p5.fa()) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "shiftSpeaker return when phone calling", null);
            return;
        }
        if (((AudioManager) this.E.b()).isBluetoothScoOn() || ((AudioManager) this.E.b()).isBluetoothA2dpOn()) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "shiftSpeaker return when isBluetoothScoOn:%b , isBluetoothA2dpOn:%b", Boolean.valueOf(((AudioManager) this.E.b()).isBluetoothScoOn()), Boolean.valueOf(((AudioManager) this.E.b()).isBluetoothA2dpOn()));
            return;
        }
        if (((AudioManager) this.E.b()).isWiredHeadsetOn()) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "shiftSpeaker return when wired headset on", null);
            return;
        }
        if (!this.D && ((AudioManager) this.E.b()).getMode() == 3 && !((AudioManager) this.E.b()).isSpeakerphoneOn()) {
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "shiftSpeaker return when wired headset on", null);
            return;
        }
        this.D = false;
        ((AudioManager) this.E.b()).setSpeakerphoneOn(false);
        ((AudioManager) this.E.b()).setMode(3);
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "set speaker off and change mode to MODE_IN_COMMUNICATION", null);
    }

    public final String m(String str) {
        Iterator it = this.f380394f.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            LinkedList linkedList = (LinkedList) this.f380396h.get(str2);
            if (linkedList != null && linkedList.contains(str)) {
                return str2;
            }
        }
        return "";
    }

    public yt0.b n(String str) {
        HashMap map = this.f380397i;
        if (map.containsKey(str)) {
            return (yt0.b) map.get(str);
        }
        return null;
    }

    public final d0 o(String str) {
        HashMap map = this.f380390b;
        if (map.containsKey(str)) {
            return (d0) map.get(str);
        }
        HashMap map2 = this.f380392d;
        if (map2.containsKey(str)) {
            return (d0) map2.get(str);
        }
        return null;
    }

    public int p(String str) {
        int size;
        int iR = r();
        synchronized (this.f380404p) {
            int size2 = this.f380389a.size();
            size = this.f380390b.size();
            int size3 = this.f380392d.size();
            LinkedList linkedList = (LinkedList) this.f380396h.get(str);
            m2.j("MicroMsg.Audio.AudioPlayerMgr", "getAudioPlayerCount, count:%d, player_count:%d, recycled_player_count:%d, audioIdsCount:%d, pause_count:%d", Integer.valueOf(size2), Integer.valueOf(size), Integer.valueOf(size3), Integer.valueOf(linkedList == null ? 0 : linkedList.size()), Integer.valueOf(iR));
        }
        return size;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public yt0.d q(java.lang.String r13) {
        /*
            r12 = this;
            v93.d0 r0 = r12.o(r13)
            if (r0 == 0) goto Lb
            yt0.d r13 = r0.s()
            return r13
        Lb:
            rk.c r0 = r12.B
            boolean r0 = r0.f(r13)
            if (r0 == 0) goto Lb6
            rk.c r0 = r12.B
            rk.h r0 = r0.f346676a
            java.util.HashMap r1 = r0.f346705q
            boolean r1 = r1.containsKey(r13)
            if (r1 == 0) goto L28
            java.util.HashMap r1 = r0.f346705q
            java.lang.Object r1 = r1.get(r13)
            yt0.d r1 = (yt0.d) r1
            goto L32
        L28:
            yt0.d r1 = new yt0.d
            r1.<init>()
            java.util.HashMap r2 = r0.f346705q
            r2.put(r13, r1)
        L32:
            int r2 = r0.d(r13)
            int r3 = r0.f(r13)
            boolean r4 = r0.j(r13)
            java.util.HashMap r5 = r0.f346701m
            boolean r5 = r5.containsKey(r13)
            r6 = 100
            r7 = 0
            if (r5 == 0) goto L6c
            java.util.HashMap r5 = r0.f346701m
            java.lang.Object r5 = r5.get(r13)
            yt0.b r5 = (yt0.b) r5
            java.lang.String r5 = r5.f439315c
            boolean r8 = android.text.TextUtils.isEmpty(r5)
            if (r8 == 0) goto L5a
            goto L6c
        L5a:
            lk.j r8 = lk.j.a()
            kk.d r5 = r8.b(r5)
            long r8 = r5.f290808d
            r10 = 0
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 <= 0) goto L6c
            r5 = r6
            goto L6d
        L6c:
            r5 = r7
        L6d:
            if (r5 >= 0) goto L70
            r5 = r7
        L70:
            r1.f439340b = r3
            r1.f439339a = r2
            r3 = 1
            r4 = r4 ^ r3
            r1.f439341c = r4
            java.util.HashMap r4 = r0.f346702n
            boolean r4 = r4.containsKey(r13)
            if (r4 == 0) goto L8f
            java.util.HashMap r4 = r0.f346702n
            java.lang.Object r4 = r4.get(r13)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L8f
            r7 = r3
        L8f:
            r1.f439342d = r7
            int r5 = r5 * r2
            int r5 = r5 / r6
            r1.f439343e = r5
            java.util.HashMap r2 = r0.f346701m
            boolean r2 = r2.containsKey(r13)
            if (r2 == 0) goto Lb2
            java.util.HashMap r0 = r0.f346701m
            java.lang.Object r0 = r0.get(r13)
            yt0.b r0 = (yt0.b) r0
            int r2 = r0.f439317e
            r1.f439345g = r2
            java.lang.String r2 = r0.f439314b
            r1.f439344f = r2
            java.lang.String r0 = r0.f439334v
            r1.f439346h = r0
            goto Lb3
        Lb2:
            r1 = 0
        Lb3:
            if (r1 == 0) goto Lb6
            return r1
        Lb6:
            java.util.HashMap r0 = r12.f380398j
            java.lang.Object r13 = r0.get(r13)
            yt0.d r13 = (yt0.d) r13
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: v93.i.q(java.lang.String):yt0.d");
    }

    public final int r() {
        int i16;
        boolean zV;
        synchronized (this.f380404p) {
            Iterator it = this.f380393e.iterator();
            i16 = 0;
            while (it.hasNext()) {
                String str = (String) it.next();
                d0 d0VarO = o(str);
                if (d0VarO == null) {
                    m2.e("MicroMsg.Audio.AudioPlayerMgr", "isPausedPlayer, player is null", null);
                    yt0.d dVarQ = q(str);
                    zV = dVarQ != null ? dVarQ.f439341c : false;
                } else {
                    zV = d0VarO.v();
                }
                if (zV) {
                    i16++;
                }
            }
        }
        return i16;
    }

    public final boolean t() {
        System.currentTimeMillis();
        yt0.a aVar = this.f380410v;
        return aVar.f439311b || aVar.f439310a;
    }

    public final boolean u(yt0.b bVar) {
        return (bVar == null || !bVar.f439314b.startsWith("wxblob://") || bVar.B == null) ? false : true;
    }

    public final void v(String str, d0 d0Var) {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "markPlayer, mark player by audioId:%s", str);
        synchronized (this.f380404p) {
            if (this.f380393e.contains(str)) {
                this.f380392d.remove(str);
                this.f380393e.remove(str);
            }
            if (!this.f380391c.contains(str)) {
                this.f380391c.add(str);
                this.f380390b.put(str, d0Var);
            }
        }
    }

    public final void w(String str, d0 d0Var) {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "markPlayerRecycled, mark player recycled by audioId:%s", str);
        synchronized (this.f380404p) {
            if (this.f380391c.contains(str)) {
                this.f380390b.remove(str);
                this.f380391c.remove(str);
            }
            if (!this.f380393e.contains(str)) {
                this.f380393e.add(str);
                this.f380392d.put(str, d0Var);
            }
        }
    }

    public void x(int i16, String str) {
        m2.e("MicroMsg.Audio.AudioPlayerMgr", "onErrorEvent with errCode:%d, audioId:%s", Integer.valueOf(i16), str);
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.Audio.AudioPlayerMgr", "audioId is empty", null);
            str = h.a();
        }
        AudioPlayerEvent audioPlayerEvent = new AudioPlayerEvent();
        g0 g0Var = audioPlayerEvent.f51336g;
        g0Var.f212877a = 4;
        g0Var.f212880d = "error";
        g0Var.f212882f = com.tencent.mm.plugin.music.player.base.m.b(i16);
        g0Var.f212883g = com.tencent.mm.plugin.music.player.base.m.a(i16);
        g0Var.f212879c = str;
        g0Var.f212881e = m(str);
        audioPlayerEvent.b(Looper.getMainLooper());
    }

    public void y(String str) {
        long size;
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "pauseAllAudioPlayers, appId:%s", str);
        this.B.l();
        ((t0) t0.f344539d).g(new k(this));
        a();
        LinkedList linkedList = (LinkedList) this.f380396h.get(str);
        rk.c cVar = this.B;
        long j16 = cVar.f346676a.f346697i.f337722u;
        long jC = cVar.c();
        this.B.getClass();
        lk.i iVarA = lk.i.a();
        synchronized (iVarA) {
            size = iVarA.f298521a.size() * 3536;
        }
        long j17 = jC + size;
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "mixAverageTime:%d, loadedCacheBufferSize:%d, remainingBufferSize:%d", Long.valueOf(j16), Long.valueOf(jC), Long.valueOf(size));
        this.f380409u = (w93.i) ka3.b.c(w93.i.class);
        if (linkedList == null || linkedList.size() == 0) {
            m2.e("MicroMsg.Audio.AudioPlayerMgr", "there is no audioIds and players for this appId to pause", null);
            return;
        }
        if (this.f380390b.isEmpty() && this.f380392d.isEmpty()) {
            m2.e("MicroMsg.Audio.AudioPlayerMgr", "there is no audioIds and players for this appId to pause", null);
            w93.i iVar = this.f380409u;
            if (iVar != null) {
                iv4.a.a(new w93.e((w93.h) iVar, str, j16, j17, jC));
                return;
            }
            return;
        }
        LinkedList linkedList2 = new LinkedList();
        synchronized (this.f380404p) {
            linkedList2.addAll(linkedList);
        }
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            d0 d0Var = (d0) this.f380392d.get(str2);
            if (d0Var != null) {
                z(str2, d0Var);
            }
        }
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "playing player count:%d", Integer.valueOf(this.f380390b.size()));
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            String str3 = (String) it5.next();
            d0 d0Var2 = (d0) this.f380390b.get(str3);
            if (d0Var2 != null) {
                z(str3, d0Var2);
                w(str3, d0Var2);
            }
        }
        w93.i iVar2 = this.f380409u;
        if (iVar2 != null) {
            iv4.a.a(new w93.e((w93.h) iVar2, str, j16, j17, jC));
        }
    }

    public final void z(String str, d0 d0Var) {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "pausePlayerOnBackground, pause player on background by audioId:%s", str);
        yt0.b bVar = (yt0.b) this.f380397i.get(str);
        if (bVar != null && d0Var.i() && d0Var.g()) {
            bVar.f439319g = true;
            bVar.f439316d = d0Var.a();
        } else if (bVar != null && d0Var.g()) {
            bVar.f439319g = true;
            bVar.f439316d = d0Var.a();
        } else if (bVar != null) {
            bVar.f439319g = true;
            bVar.f439316d = 0;
        }
        O(str, d0Var);
        yt0.d dVarQ = q(str);
        if (dVarQ != null && d0Var.i()) {
            dVarQ.f439341c = true;
        }
        if (d0Var.i() || d0Var.g() || d0Var.x() || d0Var.w() || d0Var.v()) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "pauseOnBackGround", null);
            d0Var.f380367i = true;
            d0Var.q();
        } else {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "setPauseOnBackground", null);
            d0Var.f380367i = true;
            d0Var.f380366h = true;
        }
    }
}
