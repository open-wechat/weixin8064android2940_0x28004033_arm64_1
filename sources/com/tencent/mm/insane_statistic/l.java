package com.tencent.mm.insane_statistic;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import dl.dq;
import iw1.c0;
import p53.t0;
import v55.t;
import wq4.kh6;
import wq4.oh5;

/* loaded from: classes4.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final long f64301a;

    /* renamed from: b, reason: collision with root package name */
    public final i8 f64302b;

    /* renamed from: c, reason: collision with root package name */
    public final o f64303c;

    /* renamed from: d, reason: collision with root package name */
    public final int f64304d;

    /* renamed from: e, reason: collision with root package name */
    public e0 f64305e;

    /* renamed from: f, reason: collision with root package name */
    public String f64306f;

    /* renamed from: h, reason: collision with root package name */
    public String f64308h;

    /* renamed from: j, reason: collision with root package name */
    public dm.g f64310j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f64311k;

    /* renamed from: l, reason: collision with root package name */
    public final String f64312l;

    /* renamed from: m, reason: collision with root package name */
    public final IListener f64313m;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f64314n;

    /* renamed from: g, reason: collision with root package name */
    public boolean f64307g = false;

    /* renamed from: i, reason: collision with root package name */
    public int f64309i = 0;

    public l(long j16, i8 i8Var, o oVar, boolean z16, int i16, String str) {
        this.f64302b = null;
        this.f64311k = false;
        final b0 b0Var = b0.f50648d;
        this.f64313m = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.insane_statistic.OnNetSceneUploadMsgImgEndService$ProcessOnNetSceneUploadMsgImgEnd$1
            {
                this.__eventId = 812146647;
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r12) throws java.io.UnsupportedEncodingException {
                /*
                    Method dump skipped, instructions count: 441
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.insane_statistic.OnNetSceneUploadMsgImgEndService$ProcessOnNetSceneUploadMsgImgEnd$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f64314n = new IListener<RecogQBarOfImageFileFailedEvent>(b0Var) { // from class: com.tencent.mm.insane_statistic.OnNetSceneUploadMsgImgEndService$ProcessOnNetSceneUploadMsgImgEnd$2
            {
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
                l lVar = this.f64290d;
                if (x8.N0(lVar.f64308h, recogQBarOfImageFileFailedEvent.f52009g.f212733a) || !recogQBarOfImageFileFailedEvent.f52009g.f212733a.equals(lVar.f64308h)) {
                    return false;
                }
                if (lVar.f64311k) {
                    m2.j("MicroMsg.OnNetSceneUploadMsgImgEnd", "androidSystemShareFixed(13717), imgLocalId:%d, scene.hash:%d, %s", Long.valueOf(lVar.f64301a), Integer.valueOf(lVar.hashCode()), lVar.f64306f);
                    g0.INSTANCE.kvStat(13717, lVar.f64306f);
                }
                lVar.f64313m.dead();
                lVar.f64314n.dead();
                l.b(lVar, null);
                return false;
            }
        };
        this.f64301a = j16;
        this.f64302b = i8Var;
        this.f64303c = oVar;
        this.f64304d = i16;
        this.f64311k = z16;
        this.f64312l = str;
    }

    public static void a(l lVar, dm.g gVar) {
        lVar.getClass();
        if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(c0.clicfg_c2c_send_img_recognition_report, 1) != 1) {
            m2.j("MicroMsg.OnNetSceneUploadMsgImgEnd", "skip reportSystemShare.", null);
            return;
        }
        lVar.f64309i = 1;
        if (lVar.f64307g) {
            return;
        }
        lVar.f64310j = gVar;
        lVar.f64307g = true;
        oh5 oh5Var = ((kh6) lVar.f64303c.f66620a.f66594a).f403135f;
        String str = oh5Var != null ? oh5Var.f406577d : "";
        boolean z16 = !x8.K0(str) && d3.E4(str);
        StringBuilder sb6 = new StringBuilder("2,");
        sb6.append(z16 ? 2 : 1);
        sb6.append(",,");
        lVar.f64306f = sb6.toString();
        if (lVar.f64305e == null) {
            lVar.f64305e = c2.ya().i2(Long.valueOf(lVar.f64301a));
        }
        e0 e0Var = lVar.f64305e;
        if (e0Var != null) {
            RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
            lVar.f64313m.alive();
            lVar.f64314n.alive();
            lVar.f64308h = ((y40.b) ((t0) n0.c(t0.class))).Ca(lVar.f64302b, t.f378974a.d(e0Var.l()), e0Var.f66880e, "", "", true, false);
            long jNanoTime = System.nanoTime();
            dq dqVar = recogQBarOfImageFileEvent.f52008g;
            dqVar.f212627a = jNanoTime;
            dqVar.f212628b = lVar.f64308h;
            recogQBarOfImageFileEvent.e();
        }
    }

    public static void b(l lVar, String str) {
        lVar.getClass();
        o73.o oVar = new o73.o();
        i8 i8Var = lVar.f64302b;
        oVar.f317177d = i8Var.P0();
        oVar.f317178e = 1;
        int i16 = lVar.f64304d;
        if (i16 == 1 || i16 == 2) {
            oVar.f317179f = 3;
        } else if (i16 != 4) {
            oVar.f317179f = 2;
        } else {
            oVar.f317179f = 1;
        }
        oVar.f317181h = i8Var.V0();
        dm.g gVar = lVar.f64310j;
        oVar.f317183m = gVar == null ? "" : gVar.field_fileId;
        oVar.f317184n = gVar == null ? "" : gVar.field_aesKey;
        oVar.f317185o = gVar != null ? gVar.field_filemd5 : "";
        oVar.f317186p = i8Var.getCreateTime();
        oVar.f317187q = 0;
        oVar.f317188r = 0;
        oVar.f317195y = str;
        oVar.A = lVar.f64312l;
        ((r50.e) ((s50.f) n0.c(s50.f.class))).aa(oVar, d3.E4(i8Var.V0()) ? 2 : 1, i8Var.getCreateTime(), lVar.f64308h);
    }
}
