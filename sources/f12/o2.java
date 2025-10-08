package f12;

import android.graphics.Rect;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.xeffect.effect.EffectManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oe2.p4;
import pp2.f5;
import wq4.c40;
import wq4.q04;
import xm2.l4;
import xm2.na;
import xm2.z8;

@cv4.b
/* loaded from: classes10.dex */
public final class o2 extends bv4.w implements jb0.v {
    public String Ba() {
        hi3.o oVar;
        List listL = vj2.u.f383463a.l(9, 0L);
        if (listL == null || (oVar = (hi3.o) ph5.n0.X(listL)) == null) {
            return null;
        }
        return oVar.f261958c;
    }

    public l65.k Ca(q04 media, int i16, int i17, Object obj) {
        um0.q qVarA;
        kotlin.jvm.internal.o.g(media, "media");
        c40 c40Var = (c40) media.getCustom(21);
        c40 c40Var2 = (c40) media.getCustom(21);
        if (!(!(c40Var2 != null && c40Var2.f396132m)) && c40Var != null) {
            EffectManager effectManager = new EffectManager();
            com.tencent.mm.plugin.vlog.model.h1 h1VarD = com.tencent.mm.plugin.vlog.model.x.d(c40Var, effectManager);
            gk3.c cVarE = com.tencent.mm.plugin.vlog.model.x.e(c40Var);
            ((gk3.f) cVarE).e();
            h1VarD.p(cVarE);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_finder_post_hdr_cover_color_correct, 1) == 1) {
                Iterator it = h1VarD.f165526c.iterator();
                while (it.hasNext()) {
                    com.tencent.mm.plugin.vlog.model.i1 i1Var = (com.tencent.mm.plugin.vlog.model.i1) it.next();
                    if (i1Var.f165546b == 2 && (qVarA = um0.r.f374280a.a(i1Var.f165545a)) != null) {
                        h1VarD.b(qVarA.f374277b, qVarA.f374278c, qVarA.f374279d);
                    }
                }
            }
            return new na(h1VarD.j(), l65.h.f296176h.b(h1VarD.e()), new z8(cVarE, effectManager));
        }
        if (w6.k(media.getString(0))) {
            return new l4(media);
        }
        bv4.m mVarC = bv4.n0.c(f5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p4 p4Var = new p4(media, f40.f119633t, "xV10", 0, 0, null, false, null, 248, null);
        r64.a aVar = new r64.a(p4Var.m(), p4Var.getPath(), p4Var.getUrl() + '/' + p4Var.i(), (int) media.getFloat(4), (int) media.getFloat(5));
        aVar.f342868d = media.getString(17);
        mn2.k kVar = new mn2.k(aVar);
        kVar.f22827a = i16;
        kVar.f22828b = i17;
        return new mn2.j(kVar, obj instanceof y64.h ? (y64.h) obj : null);
    }

    public String Fa(String filePath) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        String strAa = ((um0.s) ((vm0.e) bv4.n0.c(vm0.e.class))).aa(filePath);
        return strAa == null ? "" : strAa;
    }

    public void Ia(String str) {
        kk3.c0.f290904a.r(str);
    }

    public void Ka(int i16, String templateID, boolean z16) {
        kotlin.jvm.internal.o.g(templateID, "templateID");
        ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Pa();
        boolean z17 = w4.z(a3.f181960a);
        vj2.u uVar = vj2.u.f383463a;
        synchronized (vj2.u.class) {
            boolean z18 = true;
            if (!(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderEnableMJCameraPreload", 1) == 1)) {
                com.tencent.mm.sdk.platformtools.m2.j("ShootComposingTemplateManager", "preloadTemplate >> preload switch is off", null);
                return;
            }
            if (!((o2) ((jb0.v) bv4.n0.c(jb0.v.class))).ma(true) || !as0.b.f8844a.a()) {
                z18 = false;
            }
            if (!z18) {
                com.tencent.mm.sdk.platformtools.m2.j("ShootComposingTemplateManager", "preloadTemplate >> template is disabled", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("ShootComposingTemplateManager", "preloadTemplate >> start, enterScene=" + i16 + ", templateID=" + templateID + ", autoDownload=" + z17, null);
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new vj2.s(templateID, 9, i16, z17, z16, null), 2, null);
        }
    }

    public l65.w Ma(c40 proto, EffectManager effectMgr, gk3.c frame, Rect rect, int i16) {
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(effectMgr, "effectMgr");
        kotlin.jvm.internal.o.g(frame, "frame");
        com.tencent.mm.plugin.vlog.model.h1 h1VarD = com.tencent.mm.plugin.vlog.model.x.d(proto, effectMgr);
        h1VarD.p(frame);
        if (rect != null) {
            h1VarD.t(rect);
        }
        if (i16 > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VLogComposition", "setFpsUpperLimit:" + i16, null);
            if (i16 > 0) {
                h1VarD.f165533j = i16;
            }
        }
        return h1VarD.e();
    }

    public com.tencent.mm.plugin.vlog.model.g0 aa(com.tencent.mm.plugin.vlog.model.k0 vlogComposition) {
        kotlin.jvm.internal.o.g(vlogComposition, "vlogComposition");
        return new com.tencent.mm.plugin.vlog.model.p((com.tencent.mm.plugin.vlog.model.h1) vlogComposition);
    }

    public cc4.a da(com.tencent.mm.plugin.vlog.model.l0 track) {
        kotlin.jvm.internal.o.g(track, "track");
        return new cc4.c1((com.tencent.mm.plugin.vlog.model.i1) track);
    }

    public com.tencent.mm.plugin.vlog.model.k0 fa(List trackList) {
        kotlin.jvm.internal.o.g(trackList, "trackList");
        ArrayList arrayList = new ArrayList(ph5.d0.q(trackList, 10));
        Iterator it = trackList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.vlog.model.l0 l0Var = (com.tencent.mm.plugin.vlog.model.l0) it.next();
            kotlin.jvm.internal.o.e(l0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.VLogCompositionTrack");
            arrayList.add((com.tencent.mm.plugin.vlog.model.i1) l0Var);
        }
        return new com.tencent.mm.plugin.vlog.model.h1(arrayList);
    }

    public com.tencent.mm.plugin.vlog.model.l0 ga(String path, boolean z16) {
        kotlin.jvm.internal.o.g(path, "path");
        return new com.tencent.mm.plugin.vlog.model.i1(path, z16 ? 1 : 2, 0);
    }

    public boolean ma(boolean z16) {
        boolean zNa;
        uj2.a aVar = uj2.a.f373432a;
        if (oj.A()) {
            return false;
        }
        Object objD = v55.c1.f378898a.d(v55.y.RepairerConfig_Maas_RecordTemplateEnable_Int, -1);
        kotlin.jvm.internal.o.e(objD, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objD).intValue();
        if (iIntValue == 0) {
            return false;
        }
        if (iIntValue != 1) {
            if (z16) {
                zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sb(iw1.c0.clicfg_finder_improve_record_entrance_p2, false);
            } else {
                zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_finder_improve_record_entrance_p2, false);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordTemplateConfig", "enableTemplate:" + zNa, null);
            if (!zNa || !com.tencent.mm.sdk.platformtools.z.f182626k) {
                return false;
            }
        }
        return true;
    }

    public boolean sa(String src, String dest) {
        kotlin.jvm.internal.o.g(src, "src");
        kotlin.jvm.internal.o.g(dest, "dest");
        return ob4.a.f317683a.a(src, dest);
    }

    public boolean ya(boolean z16, long j16) {
        return com.tencent.mm.plugin.vlog.model.v0.f(z16, j16) || com.tencent.mm.plugin.vlog.model.v0.e();
    }
}
