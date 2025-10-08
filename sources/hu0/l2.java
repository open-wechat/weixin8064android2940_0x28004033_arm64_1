package hu0;

import com.tencent.mm.autogen.events.OnlineVideoEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jn;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f265019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dm.f f265020e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dm.g f265021f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w2 f265022g;

    public l2(w2 w2Var, String str, dm.f fVar, dm.g gVar) {
        this.f265022g = w2Var;
        this.f265019d = str;
        this.f265020e = fVar;
        this.f265021f = gVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        w2 w2Var = this.f265022g;
        HashMap map = (HashMap) w2Var.f265163f;
        String str = this.f265019d;
        dm.n nVar = (dm.n) map.get(str);
        if (nVar == null) {
            if (str.contains("AdLandingGeneralVideo_")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1579, 11);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OnlineVideoService", "download adLandingGeneralVideo task callback but task is null, %s, %s", str, Integer.valueOf(w2Var.hashCode()));
                return;
            }
            return;
        }
        dm.m mVar = nVar.T1;
        dm.f fVar = this.f265020e;
        dm.g gVar = this.f265021f;
        if (mVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "cdn callback %s route to videoCallback", str);
            if (fVar != null) {
                nVar.T1.f(this.f265019d, fVar.field_finishedLength, fVar.field_toltalLength);
                return;
            }
            if (gVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "cdn callback %s route to videoCallback, sceneResult.retCode:%s", str, Integer.valueOf(gVar.field_retCode));
                nVar.T1.e(str, gVar.field_retCode, gVar);
                ((HashMap) w2Var.f265163f).remove(str);
                if (gVar.field_retCode == 0) {
                    ((HashMap) w2Var.f265164g).put(nVar.field_mediaId, nVar);
                    ((HashMap) w2Var.f265165h).put(nVar.field_mediaId, gVar);
                    return;
                }
                return;
            }
            return;
        }
        aw0.t2 t2VarH = aw0.b3.h(nVar.f214977v1, nVar.S1, nVar.O1);
        if (t2VarH == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OnlineVideoService", "stream download video callback, but video info is null.[%s]", nVar.f214977v1);
            return;
        }
        dm.j jVar = nVar.f214949f;
        if (jVar != null) {
            jVar.N5(this.f265019d, 0, this.f265020e, this.f265021f, nVar.field_onlycheckexist);
            if (gVar != null) {
                ((HashMap) w2Var.f265163f).remove(str);
                return;
            }
            return;
        }
        if (fVar != null) {
            long j16 = fVar.field_finishedLength;
            if (j16 == t2VarH.f9969f) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "stream download finish.", null);
                return;
            }
            if (t2VarH.f9972i != 130) {
                int i16 = t2VarH.f9968e;
                if (i16 > j16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OnlineVideoService", "set video error. db now size %d, cdn callback %d.", Integer.valueOf(i16), Long.valueOf(fVar.field_finishedLength));
                    int i17 = t2VarH.f9969f;
                    long j17 = fVar.field_toltalLength;
                    if (i17 == ((int) j17)) {
                        return;
                    } else {
                        t2VarH.f9969f = (int) j17;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "callback progress info " + fVar.field_finishedLength, null);
            t2VarH.f9974k = x8.i1();
            t2VarH.f9968e = (int) fVar.field_finishedLength;
            t2VarH.U = 1040;
            aw0.b3.R(t2VarH);
            OnlineVideoEvent onlineVideoEvent = new OnlineVideoEvent();
            jn jnVar = onlineVideoEvent.f51936g;
            jnVar.f213290a = 5;
            jnVar.f213292c = str;
            jnVar.f213293d = (int) fVar.field_finishedLength;
            jnVar.f213294e = (int) fVar.field_toltalLength;
            onlineVideoEvent.e();
            return;
        }
        if (gVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "callback result info " + gVar.field_retCode + ", filesize:" + gVar.field_fileLength + ",recved:" + gVar.field_recvedBytes, null);
            int i18 = gVar.field_retCode;
            if (i18 != 0) {
                if (i18 != -10012) {
                    aw0.b3.H(t2VarH.d());
                }
                boolean zH = nVar.h();
                int i19 = gVar.field_retCode;
                int i26 = nVar.f214980y1;
                w2Var.getClass();
                if (zH) {
                    if (i26 == 1) {
                        if (i19 == -5103059) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 111L, 1L, false);
                        } else if (i19 == -5103087) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 112L, 1L, false);
                        } else if (i19 == -10012) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 113L, 1L, false);
                        } else {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 114L, 1L, false);
                        }
                    } else if (i19 == -5103059) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 116L, 1L, false);
                    } else if (i19 == -5103087) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 117L, 1L, false);
                    } else if (i19 == -10012) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 118L, 1L, false);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 119L, 1L, false);
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13836, 101, Long.valueOf(x8.i1()), Integer.valueOf(i19));
                } else {
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var.idkeyStat(354L, 213L, 1L, false);
                    if (i26 == 1) {
                        g0Var.idkeyStat(354L, 214L, 1L, false);
                    } else {
                        g0Var.idkeyStat(354L, 215L, 1L, false);
                    }
                    g0Var.c(13836, 201, Long.valueOf(x8.i1()), Integer.valueOf(i19));
                }
            } else {
                w2Var.j(t2VarH, (int) gVar.field_fileLength, nVar.f214978w1, nVar);
                ((HashMap) w2Var.f265164g).put(nVar.field_mediaId, nVar);
                ((HashMap) w2Var.f265165h).put(nVar.field_mediaId, gVar);
            }
            OnlineVideoEvent onlineVideoEvent2 = new OnlineVideoEvent();
            jn jnVar2 = onlineVideoEvent2.f51936g;
            jnVar2.f213290a = 4;
            jnVar2.f213292c = str;
            jnVar2.f213293d = 0;
            jnVar2.f213291b = gVar.field_retCode;
            jnVar2.f213294e = (int) gVar.field_fileLength;
            onlineVideoEvent2.e();
            ((HashMap) w2Var.f265163f).remove(str);
        }
    }
}
