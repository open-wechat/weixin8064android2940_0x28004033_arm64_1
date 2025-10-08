package xh3;

import android.os.Process;
import bv4.n0;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.bb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import rd5.t0;
import wq4.lj0;
import wq4.te0;

/* loaded from: classes13.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f423886d;

    public o(q qVar) {
        this.f423886d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m2.j("MicroMsg.mix_background.VideoMixHandler", "call background mix " + this.f423886d.f423891f.field_taskId + ", mixRetryTime:" + this.f423886d.f423891f.field_mixRetryTime, null);
        te0 te0Var = new te0();
        byte[] bArr = this.f423886d.f423891f.field_baseItemData;
        if (bArr == null) {
            te0Var = null;
        } else {
            try {
                te0Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (te0Var != null) {
            if (this.f423886d.f423891f.field_fromScene == 3) {
                boolean z16 = te0Var.f410716y;
                m2.j("MicroMsg.StoryRemuxDetailIDKeyStat", "markRemuxStart, isCaptureVideo:" + z16, null);
                g0 g0Var = g0.INSTANCE;
                g0Var.B(1005L, 1L, 1L);
                if (z16) {
                    g0Var.B(1005L, 2L, 1L);
                } else {
                    g0Var.B(1005L, 3L, 1L);
                }
            }
        }
        g gVar = this.f423886d.f423891f;
        if (gVar.field_mixRetryTime >= 3) {
            m2.j("MicroMsg.mix_background.VideoMixHandler", "retry mix taskId:" + this.f423886d.f423891f.field_taskId + " third and still failed", null);
            if (te0Var != null) {
                if (this.f423886d.f423891f.field_fromScene == 3) {
                    boolean z17 = te0Var.f410716y;
                    m2.j("MicroMsg.StoryRemuxDetailIDKeyStat", "markFail", null);
                    g0 g0Var2 = g0.INSTANCE;
                    g0Var2.B(1005L, 21L, 1L);
                    if (z17) {
                        g0Var2.B(1005L, 22L, 1L);
                    } else {
                        g0Var2.B(1005L, 23L, 1L);
                    }
                }
            }
            this.f423886d.b(pj0.u.f327775g);
            return;
        }
        n nVar = n.f423880a;
        String field_taskId = gVar.field_taskId;
        kotlin.jvm.internal.o.f(field_taskId, "field_taskId");
        h hVar = n.f423881b;
        g gVarX0 = hVar.x0(field_taskId);
        if (gVarX0 != null) {
            gVarX0.field_mixRetryTime++;
            hVar.G0(field_taskId, gVarX0);
        }
        if (te0Var != null) {
            q qVar = this.f423886d;
            String field_taskId2 = qVar.f423891f.field_taskId;
            kotlin.jvm.internal.o.f(field_taskId2, "field_taskId");
            g gVarB = nVar.b(field_taskId2);
            if (gVarB != null) {
                qVar.f423891f = gVarB;
            }
        }
        lj0 lj0Var = new lj0();
        byte[] bArr2 = this.f423886d.f423891f.field_extraConfig;
        if (bArr2 == null) {
            lj0Var = null;
        } else {
            try {
                lj0Var.parseFrom(bArr2);
            } catch (Exception e17) {
                m2.m("safeParser", "", e17);
            }
        }
        q qVar2 = this.f423886d;
        qVar2.getClass();
        m2.j("MicroMsg.mix_background.VideoMixHandler", "runMix from VideoMixHandler extraConfig:" + lj0Var, null);
        if (lj0Var == null) {
            if (qVar2.f423891f.field_fromScene == 3) {
                m2.j("MicroMsg.StoryRemuxDetailIDKeyStat", "markMixErrorData", null);
                g0.INSTANCE.B(1005L, 8L, 1L);
            }
            qVar2.b(pj0.u.f327775g);
            return;
        }
        HashMap map = ai3.h.f3658a;
        g editorData = qVar2.f423891f;
        kotlin.jvm.internal.o.g(editorData, "editorData");
        ai3.f fVar = (ai3.f) ai3.h.f3658a.get(Integer.valueOf(lj0Var.f404105r));
        if (fVar == null) {
            ai3.e eVar = (ai3.e) n0.c(ai3.e.class);
            int i16 = lj0Var.f404105r;
            bb bbVar = (bb) eVar;
            if (i16 == 0) {
                fVar = (ai3.i) ((oh5.n) bbVar.f217090d).getValue();
            } else if (i16 != 1) {
                bbVar.getClass();
                fVar = null;
            } else {
                fVar = (ob4.m) ((oh5.n) bbVar.f217091e).getValue();
            }
        }
        m2.j("MicroMsg.VideoMixFactory", "getMixer extraConfig.mixerType:" + lj0Var.f404105r + " mixInstanceManager:" + fVar, null);
        ai3.g gVarA = fVar != null ? fVar.a(editorData, lj0Var) : null;
        int iStartPerformance = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcEncodeVideoEnable(), WXHardCoderJNI.getInstance().getHcEncodeVideoDelay(), WXHardCoderJNI.getInstance().getHcEncodeVideoCPU(), WXHardCoderJNI.getInstance().getHcEncodeVideoIO(), WXHardCoderJNI.getInstance().getHcEncodeVideoThr() ? Process.myTid() : 0, 35000, 603, WXHardCoderJNI.getInstance().getHcEncodeVideoAction(), "MicroMsg.mix_background.VideoMixHandler");
        qVar2.f423893h = iStartPerformance;
        m2.j("MicroMsg.mix_background.VideoMixHandler", "hardcoder summerPerformance startPerformance: %s", Integer.valueOf(iStartPerformance));
        v.f423898b = true;
        e eVar2 = e.f423829a;
        g gVar2 = qVar2.f423891f;
        int i17 = gVar2.field_fromScene;
        String field_taskId3 = gVar2.field_taskId;
        kotlin.jvm.internal.o.f(field_taskId3, "field_taskId");
        int i18 = qVar2.f423891f.field_mixRetryTime;
        m2.j("MicroMsg.mix_background.BgMixManager", "notifyRun, taskId:" + field_taskId3 + ", runNum:" + i18, null);
        ((t0) t0.f344539d).h(new c(i17, field_taskId3, i18), "BgMixManager_notifyRun");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (gVarA != null) {
            gVarA.a(new p(qVar2, jCurrentTimeMillis2, jCurrentTimeMillis, lj0Var));
        }
        if (gVarA == null) {
            if (qVar2.f423891f.field_fromScene == 3) {
                m2.j("MicroMsg.StoryRemuxDetailIDKeyStat", "markMixErrorData", null);
                g0.INSTANCE.B(1005L, 8L, 1L);
            }
            qVar2.b(pj0.u.f327775g);
        }
    }
}
