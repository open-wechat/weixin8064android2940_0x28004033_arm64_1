package com.tencent.mm.plugin.game.model.silent_download;

import bv4.n0;
import com.tencent.mm.app.k2;
import com.tencent.mm.autogen.events.GameSilentDownloadEvent;
import com.tencent.mm.autogen.events.GameSilentDownloadNotifyEvent;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import dl.xe;
import gx.v1;
import hx.q1;
import rg0.j1;
import vt2.s1;

/* loaded from: classes9.dex */
public class s extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public static r f132022d = null;

    /* renamed from: e, reason: collision with root package name */
    public static p f132023e = null;

    /* renamed from: f, reason: collision with root package name */
    public static int f132024f = -1;

    /* renamed from: g, reason: collision with root package name */
    public static final k2 f132025g = new o();

    /* renamed from: h, reason: collision with root package name */
    public static final IListener f132026h;

    /* renamed from: i, reason: collision with root package name */
    public static final IListener f132027i;

    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f132026h = new IListener<GameSilentDownloadNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.model.silent_download.GameSilentDownloadListener$2
            {
                this.__eventId = 1248113810;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                xe xeVar = ((GameSilentDownloadNotifyEvent) iEvent).f51716g;
                int i16 = xeVar.f214572a;
                if (i16 == 2) {
                    r2 r2VarD = j1.u().d();
                    y2 y2Var = y2.USERINFO_GAME_SILENT_DOWNLOAD_TIME_LONG;
                    if (x8.H1(Long.valueOf(x8.r1((Long) r2VarD.m(y2Var, 0L))).longValue()) > 600) {
                        j1.u().d().x(y2Var, Long.valueOf(x8.i1()));
                        vu2.c.b().a("game_silent_download", new x(b0.f132011a, false));
                    }
                    ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                    r0.i().u();
                } else if (i16 == 3) {
                    String str = xeVar.f214573b;
                    if (x8.K0(str)) {
                        v vVarCa = ((p1) ((s1) n0.c(s1.class))).Ca();
                        vVarCa.getClass();
                        m2.j("MicroMsg.GameSilentDownloadStorage", "deleteAllItem ret:%b", Boolean.valueOf(vVarCa.execSQL("GameSilentDownload", String.format("delete from %s", "GameSilentDownload"))));
                    } else {
                        n nVar = new n();
                        nVar.field_appId = str;
                        ((p1) ((s1) n0.c(s1.class))).Ca().delete(nVar, new String[0]);
                        m2.j("MicroMsg.GameSilentDownloadListener", "delete silent download, appid:%s", str);
                    }
                } else if (i16 == 4) {
                    String str2 = xeVar.f214573b;
                    if (!x8.K0(str2)) {
                        ((gx.p1) ((q1) n0.c(q1.class))).getClass();
                        os1.a aVarD = m0.d(str2);
                        if (aVarD != null) {
                            long j16 = aVarD.field_downloadId;
                            ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                            r0.i().t(j16);
                            q1 q1Var = (q1) n0.c(q1.class);
                            long j17 = aVarD.field_downloadId;
                            ((gx.p1) q1Var).getClass();
                            m0.h(j17);
                            m2.j("MicroMsg.GameSilentDownload.GameDownloadHelper", "delete downloadInfo in DB. appId:%s", str2);
                        }
                    }
                }
                return false;
            }
        };
        f132027i = new IListener<GameSilentDownloadEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.model.silent_download.GameSilentDownloadListener$3
            {
                this.__eventId = 1688812315;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str = ((GameSilentDownloadEvent) iEvent).f51715g.f214466a;
                if (x8.K0(str)) {
                    m2.j("MicroMsg.GameSilentDownloadListener", "GameSilentDownloadEvent, appid is null!", null);
                } else {
                    u.c(str, 7, 0);
                    n nVar = new n();
                    nVar.field_appId = str;
                    m2.j("MicroMsg.GameSilentDownloadListener", "cancel silentDownloadTask, appid:%s, ret:%b", str, Boolean.valueOf(((p1) ((s1) n0.c(s1.class))).Ca().delete(nVar, new String[0])));
                }
                return false;
            }
        };
    }

    public s() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (iEvent instanceof GameSilentDownloadEvent) {
            f132027i.callback((GameSilentDownloadEvent) iEvent);
            return false;
        }
        if (!(iEvent instanceof GameSilentDownloadNotifyEvent)) {
            return false;
        }
        f132026h.callback((GameSilentDownloadNotifyEvent) iEvent);
        return false;
    }
}
