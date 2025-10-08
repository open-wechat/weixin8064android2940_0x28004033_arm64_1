package ca3;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.mmdata.rpt.MusicPlayReportStruct;
import com.tencent.mm.plugin.music.model.notification.MMMusicPlayerService;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import da3.o2;
import dl.ik;
import eo.r0;
import ho4.j0;
import ho4.k0;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rg0.j1;

/* loaded from: classes9.dex */
public class z extends o implements i, k {

    /* renamed from: d */
    public int f21338d;

    /* renamed from: i */
    public j f21343i;

    /* renamed from: j */
    public fa3.b f21344j;

    /* renamed from: k */
    public fa3.a f21345k;

    /* renamed from: l */
    public fa3.c f21346l;

    /* renamed from: m */
    public fa3.d f21347m;

    /* renamed from: n */
    public boolean f21348n;

    /* renamed from: c */
    public int f21337c = 1;

    /* renamed from: e */
    public final List f21339e = new ArrayList();

    /* renamed from: f */
    public final com.tencent.mm.plugin.music.model.notification.g f21340f = new com.tencent.mm.plugin.music.model.notification.g();

    /* renamed from: g */
    public final Object f21341g = new Object();

    /* renamed from: h */
    public final boolean f21342h = true;

    /* renamed from: o */
    public j0 f21349o = null;

    public ia3.a A(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ia3.a aVarX0 = o2.da().x0(str);
        if (aVarX0 != null) {
            ((ArrayList) this.f21339e).add(str);
            m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "getMusicByDBMusicId, music data exist in db , id:%s", str);
        } else {
            m2.e("MicroMsg.Music.MusicWechatPrivateLogic", "getMusicByDBMusicId, music data not exist in db , id:%s", str);
        }
        return aVarX0;
    }

    public final g B() {
        ((o2) ((u93.e) n0.c(u93.e.class))).requireAccountInitialized();
        return this.f21319a;
    }

    public void C() {
        if (this.f21337c == 1) {
            return;
        }
        int i16 = this.f21338d + 1;
        this.f21338d = i16;
        this.f21338d = i16 % ((ArrayList) this.f21339e).size();
        ((t) B()).m(true);
        ((t) B()).n(null);
    }

    public void D() {
        if (this.f21337c == 1) {
            return;
        }
        int i16 = this.f21338d;
        List list = this.f21339e;
        int size = (i16 + ((ArrayList) list).size()) - 1;
        this.f21338d = size;
        this.f21338d = size % ((ArrayList) list).size();
        ((t) B()).m(true);
        ((t) B()).n(null);
    }

    public void E(ia3.a aVar, boolean z16, boolean z17) {
        if (aVar == null) {
            return;
        }
        if (this.f21344j != null) {
            j1.n().f345592b.d(this.f21344j);
            this.f21344j = null;
        }
        if (aVar.field_songId > 0 || !TextUtils.isEmpty(aVar.field_songMId)) {
            this.f21344j = new fa3.b(aVar, z16, z17);
            j1.n().f345592b.g(this.f21344j);
        } else {
            m2.e("MicroMsg.Music.MusicWechatPrivateLogic", "can't get songId and mid is empty", null);
            g0.INSTANCE.kvStat(10911, "1");
        }
    }

    @Override // ca3.o, ca3.e
    public void a() {
        if (!this.f21342h) {
            m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "abandonFocus: not support AudioFocusService", null);
            super.a();
            return;
        }
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "abandonFocus: support AudioFocusService", null);
        if (this.f21349o != null) {
            ((k0) n0.c(k0.class)).nh(this.f21349o);
            this.f21349o = null;
        }
    }

    @Override // ca3.o, ca3.e
    public void b(iv0.r rVar) {
        ha3.c.d();
        la3.a.c();
        if (this.f21337c == 2) {
            if (this.f21338d < ((ArrayList) this.f21339e).size() - 1 || rVar.A) {
                MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
                ik ikVar = musicPlayerEvent.f51857g;
                ikVar.f213155a = 15;
                ikVar.f213159e = "";
                musicPlayerEvent.b(Looper.getMainLooper());
                C();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0018  */
    @Override // ca3.o, ca3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String c(java.lang.String r4) {
        /*
            r3 = this;
            com.tencent.mm.sdk.platformtools.u2 r0 = ea3.d.f220030a
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L9
            goto L18
        L9:
            com.tencent.mm.sdk.platformtools.u2 r0 = ea3.d.f220030a
            boolean r1 = r0.k(r4)
            if (r1 == 0) goto L18
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            goto L19
        L18:
            r0 = 0
        L19:
            if (r0 != 0) goto L1c
            goto L1d
        L1c:
            r4 = r0
        L1d:
            java.lang.Object[] r0 = new java.lang.Object[]{r4}
            java.lang.String r1 = "MicroMsg.Music.MusicWechatPrivateLogic"
            java.lang.String r2 = "contain shake tag playUrl:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            boolean r0 = ea3.d.a(r4)
            if (r0 == 0) goto L3e
            java.lang.String r0 = "wxshakemusic"
            int r0 = r4.lastIndexOf(r0)
            r1 = 1
            if (r0 <= r1) goto L3e
            r2 = 0
            int r0 = r0 - r1
            java.lang.String r4 = r4.substring(r2, r0)
        L3e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ca3.z.c(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:168:0x00f8, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:182:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0148  */
    @Override // ca3.o, ca3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(iv0.r r15) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ca3.z.d(iv0.r):boolean");
    }

    @Override // ca3.e
    public String e() {
        String strI = w6.i("wcf://QQMusicCache/", true);
        w6.v("wcf://QQMusicCache/");
        return strI;
    }

    @Override // ca3.o, ca3.e
    public boolean f(int i16) {
        int i17 = ga3.a.f236974a;
        return true;
    }

    @Override // ca3.o, ca3.e
    public void g(iv0.r rVar) {
        ha3.c.f260258d = System.currentTimeMillis();
    }

    @Override // ca3.o, ca3.e
    public void h(iv0.r rVar) {
        if (rVar == null) {
            m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "shake music item is null", null);
            return;
        }
        synchronized (this.f21341g) {
            ((ArrayList) this.f21339e).clear();
            ((ArrayList) this.f21339e).add(pa3.c.a(rVar));
        }
        this.f21338d = 0;
        o2.da().R0(rVar);
    }

    @Override // ca3.o, ca3.e
    public void i(iv0.r rVar) {
        if (la3.a.f297021a == null) {
            return;
        }
        la3.a.f297021a.p(la3.a.b(new String[]{String.valueOf(Long.valueOf(System.currentTimeMillis())), la3.a.f297022b, "seekEnd", "1.0", String.valueOf(iv0.m.a().f272600b)}));
        la3.a.a();
    }

    @Override // ca3.o, ca3.e
    public void init() {
        this.f21340f.a();
    }

    @Override // ca3.o, ca3.e
    public void j(iv0.r rVar) {
        if (ha3.c.f260258d > 0) {
            ha3.c.f260257c = (int) (ha3.c.f260257c + ((System.currentTimeMillis() - ha3.c.f260258d) / 1000));
            ha3.c.f260258d = 0L;
        }
        if (la3.a.f297021a == null) {
            return;
        }
        la3.a.f297021a.p(la3.a.b(new String[]{String.valueOf(Long.valueOf(System.currentTimeMillis())), la3.a.f297022b, "paused", "1.0", String.valueOf(iv0.m.a().f272600b)}));
        la3.a.a();
    }

    @Override // ca3.o, ca3.e
    public void k(iv0.r rVar) {
        ha3.c.d();
        ha3.c.f260258d = System.currentTimeMillis();
        ia3.a aVarZ = z();
        synchronized (ha3.c.class) {
            ha3.c.f260259e = aVarZ;
        }
        MusicPlayReportStruct musicPlayReportStruct = la3.a.f297021a;
        if (musicPlayReportStruct == null) {
            return;
        }
        musicPlayReportStruct.f56525i = iv0.m.a().f272599a;
        la3.a.f297021a.p(la3.a.b(new String[]{String.valueOf(Long.valueOf(System.currentTimeMillis())), la3.a.f297022b, "playing", "1.0", "0"}));
        la3.a.a();
    }

    @Override // ca3.o, ca3.e
    public iv0.r l(iv0.r rVar) {
        if (rVar == null && ((ArrayList) this.f21339e).size() == 0) {
            m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "musicWrapper is null && musicList's size is 0", null);
            return null;
        }
        if (rVar == null) {
            return p();
        }
        synchronized (this.f21341g) {
            ((ArrayList) this.f21339e).clear();
            ((ArrayList) this.f21339e).add(pa3.c.a(rVar));
        }
        this.f21338d = 0;
        o2.da().R0(rVar);
        if (this.f21337c != 2) {
            return rVar;
        }
        ot4.d.b(new x(this, null), "music_get_list_task");
        return rVar;
    }

    @Override // ca3.o, ca3.e
    public void m(iv0.r rVar) {
        ha3.c.d();
        la3.a.c();
    }

    @Override // ca3.o, ca3.e
    public void n(iv0.r rVar) {
        if (la3.a.f297021a == null) {
            return;
        }
        la3.a.f297021a.p(la3.a.b(new String[]{String.valueOf(Long.valueOf(System.currentTimeMillis())), la3.a.f297022b, "seeking", "1.0", String.valueOf(iv0.m.a().f272600b)}));
        la3.a.a();
    }

    @Override // ca3.o, ca3.e
    public void o(iv0.r rVar) {
        super.o(rVar);
        o2.da().R0(rVar);
    }

    @Override // ca3.o, ca3.e
    public iv0.r p() {
        synchronized (this.f21341g) {
            if (((ArrayList) this.f21339e).size() == 0) {
                return null;
            }
            int size = ((ArrayList) this.f21339e).size();
            int i16 = this.f21338d;
            if (size <= i16) {
                return null;
            }
            ia3.a aVarX0 = o2.da().x0((String) ((ArrayList) this.f21339e).get(i16));
            if (aVarX0 == null) {
                return null;
            }
            return aVarX0.D0();
        }
    }

    @Override // ca3.o, ca3.e
    public void q(iv0.r rVar) {
        if (la3.a.f297021a == null) {
            return;
        }
        la3.a.f297021a.p(la3.a.b(new String[]{String.valueOf(Long.valueOf(System.currentTimeMillis())), la3.a.f297022b, "readyToPlay", "1.0", "0"}));
        la3.a.a();
    }

    @Override // ca3.o, ca3.e
    public void r(iv0.r rVar) {
        if (rVar != null) {
            MusicPlayReportStruct musicPlayReportStruct = new MusicPlayReportStruct();
            la3.a.f297021a = musicPlayReportStruct;
            musicPlayReportStruct.f56520d = musicPlayReportStruct.b("SessionId", String.valueOf(System.currentTimeMillis()), true);
            MusicPlayReportStruct musicPlayReportStruct2 = la3.a.f297021a;
            musicPlayReportStruct2.f56527k = musicPlayReportStruct2.b("Appid", rVar.f272620t, true);
            try {
                MusicPlayReportStruct musicPlayReportStruct3 = la3.a.f297021a;
                String str = rVar.f272614n;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                musicPlayReportStruct3.f56524h = musicPlayReportStruct3.b("DataUrl", r0.b(str, rv.f32703b), true);
                MusicPlayReportStruct musicPlayReportStruct4 = la3.a.f297021a;
                String str3 = rVar.f272611h;
                if (str3 == null) {
                    str3 = "";
                }
                musicPlayReportStruct4.f56522f = musicPlayReportStruct4.b("Singer", r0.b(str3, rv.f32703b), true);
                MusicPlayReportStruct musicPlayReportStruct5 = la3.a.f297021a;
                String str4 = rVar.f272610g;
                if (str4 == null) {
                    str4 = "";
                }
                musicPlayReportStruct5.f56521e = musicPlayReportStruct5.b("SongName", r0.b(str4, rv.f32703b), true);
                MusicPlayReportStruct musicPlayReportStruct6 = la3.a.f297021a;
                String str5 = rVar.f272616p;
                if (str5 != null) {
                    str2 = str5;
                }
                musicPlayReportStruct6.f56523g = musicPlayReportStruct6.b("WebUrl", r0.b(str2, rv.f32703b), true);
            } catch (UnsupportedEncodingException e16) {
                m2.n("MicroMsg.MusicPlayerReporter", e16, "encode properties", new Object[0]);
            }
        }
        if (la3.a.f297021a != null) {
            la3.a.f297021a.p(la3.a.b(new String[]{String.valueOf(Long.valueOf(System.currentTimeMillis())), la3.a.f297022b, "preparing", "1.0", "0"}));
            la3.a.a();
        }
        if (la3.a.f297021a == null) {
            return;
        }
        la3.a.f297021a.p(la3.a.b(new String[]{String.valueOf(Long.valueOf(System.currentTimeMillis())), la3.a.f297022b, "buffering", "1.0", String.valueOf(iv0.m.a().f272600b)}));
        la3.a.a();
    }

    @Override // ca3.e
    public void release() {
        ((ArrayList) this.f21339e).clear();
        com.tencent.mm.plugin.music.model.notification.g gVar = this.f21340f;
        gVar.getClass();
        m2.j("MicroMsg.Music.MMMusicNotificationHelper", "uninitMusicPlayerService", null);
        Intent intent = new Intent();
        intent.setClass(a3.f181960a, MMMusicPlayerService.class);
        a3.f181960a.stopService(intent);
        gVar.f141830a = null;
        gVar.f141832c.dead();
    }

    @Override // ca3.o, ca3.e
    public boolean requestFocus() {
        if (!this.f21342h) {
            m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "requestFocus: not support AudioFocusService", null);
            return super.requestFocus();
        }
        if (this.f21349o != null) {
            ((k0) n0.c(k0.class)).nh(this.f21349o);
            this.f21349o = null;
        }
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "requestFocus: support AudioFocusService", null);
        j0 j0VarIg = ((k0) n0.c(k0.class)).ig(ho4.s.f263810c, new w(this));
        this.f21349o = j0VarIg;
        if (j0VarIg == null || !((io4.e) j0VarIg).f271784c) {
            m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "getGainFocus fail", null);
            return true;
        }
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "getGainFocus success", null);
        return true;
    }

    @Override // ca3.o, ca3.e
    public void s(iv0.r rVar, int i16) {
        ha3.c.d();
    }

    @Override // ca3.o, ca3.e
    public iv0.r t(List list, int i16) {
        if (list == null || list.size() == 0 || i16 >= list.size()) {
            m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "music wrapper list error", null);
            return null;
        }
        synchronized (this.f21341g) {
            ((ArrayList) this.f21339e).clear();
            for (int i17 = 0; i17 < list.size(); i17++) {
                iv0.r rVar = (iv0.r) list.get(i17);
                ((ArrayList) this.f21339e).add(pa3.c.a(rVar));
                o2.da().R0(rVar);
            }
        }
        this.f21338d = i16;
        this.f21337c = 2;
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "startPlayNewMusicList:%d", Integer.valueOf(i16));
        iv0.r rVarP = p();
        if (rVarP.D > 0) {
            String strA = pa3.c.a(rVarP);
            ia3.b bVarDa = o2.da();
            bVarDa.getClass();
            ContentValues contentValues = new ContentValues();
            contentValues.put("startTime", (Integer) 0);
            bVarDa.f268928e.e("Music", contentValues, "musicId=?", new String[]{strA});
            ia3.a aVar = (ia3.a) ((on0.f) bVarDa.f268927d).get(strA);
            if (aVar != null) {
                aVar.field_startTime = 0;
            }
        }
        return rVarP;
    }

    @Override // ca3.o, ca3.e
    public synchronized void u(List list, boolean z16) {
        if (list != null) {
            if (list.size() != 0) {
                synchronized (this.f21341g) {
                    if (z16) {
                        ((ArrayList) this.f21339e).clear();
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        iv0.r rVar = (iv0.r) it.next();
                        ((ArrayList) this.f21339e).add(pa3.c.a(rVar));
                        o2.da().R0(rVar);
                    }
                }
                return;
            }
        }
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "appendMusicList error", null);
    }

    @Override // ca3.o, ca3.e
    public iv0.r v(iv0.r rVar) {
        boolean z16;
        String strA = pa3.c.a(rVar);
        synchronized (this.f21341g) {
            if (this.f21339e != null) {
                int i16 = 0;
                while (true) {
                    if (i16 >= ((ArrayList) this.f21339e).size()) {
                        z16 = false;
                        break;
                    }
                    if (strA.equals(((ArrayList) this.f21339e).get(i16))) {
                        this.f21338d = i16;
                        z16 = true;
                        break;
                    }
                    i16++;
                }
                if (((ArrayList) this.f21339e).size() > 1 && rVar.A) {
                    this.f21337c = 2;
                }
            } else {
                z16 = false;
            }
        }
        if (z16) {
            return p();
        }
        synchronized (this.f21341g) {
            ((ArrayList) this.f21339e).clear();
            ((ArrayList) this.f21339e).add(pa3.c.a(rVar));
        }
        this.f21338d = 0;
        o2.da().R0(rVar);
        if (this.f21337c != 2) {
            return rVar;
        }
        ot4.d.b(new x(this, null), "music_get_list_task");
        return rVar;
    }

    @Override // ca3.o, ca3.e
    public URL w(String str) {
        return new com.tencent.mm.network.m(str).f67936b;
    }

    @Override // ca3.o, ca3.e
    public boolean x(int i16) {
        if (i16 != 0 && i16 != 1 && i16 != 4 && i16 != 5 && i16 != 12 && i16 != 14) {
            switch (i16) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public boolean y() {
        return ((ArrayList) this.f21339e).size() > 0 && this.f21337c == 2;
    }

    public ia3.a z() {
        synchronized (this.f21341g) {
            if (((ArrayList) this.f21339e).size() == 0) {
                return null;
            }
            int size = ((ArrayList) this.f21339e).size();
            int i16 = this.f21338d;
            if (size <= i16) {
                return null;
            }
            return o2.da().x0((String) ((ArrayList) this.f21339e).get(i16));
        }
    }
}
