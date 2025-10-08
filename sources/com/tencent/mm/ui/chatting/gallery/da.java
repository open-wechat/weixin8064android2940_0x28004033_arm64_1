package com.tencent.mm.ui.chatting.gallery;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class da implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fa f188866d;

    public da(fa faVar) {
        this.f188866d = faVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        ImageGalleryUI imageGalleryUI;
        HashMap map;
        HashMap map2;
        HashMap map3;
        HashMap map4;
        HashMap map5;
        HashMap map6;
        fa faVar = this.f188866d;
        boolean z16 = true;
        faVar.f188916d.f188952b.f189142g.V8(true);
        ga gaVar = faVar.f188916d;
        n0 n0Var = gaVar.f188952b;
        int i16 = gaVar.f188953c;
        ((w9) n0Var.f189148p).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "removePlayingCache", null);
        faVar.f188916d.f188952b.f189142g.getClass();
        w9 w9Var = (w9) faVar.f188916d.f188952b.f189148p;
        w9Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onVideoCompletion", null);
        n0 n0Var2 = w9Var.f188867d;
        ga gaVarV = n0Var2 != null ? n0Var2.v() : null;
        if (gaVarV == null) {
            return;
        }
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = gaVarV.f188966p;
        d74.d dVar = w3Var instanceof d74.d ? (d74.d) w3Var : null;
        if (dVar == null) {
            return;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_c2c_video_seek_bar_new_enable, 1) == 1) {
            com.tencent.mm.pluginsdk.ui.tools.w3 w3Var2 = gaVarV.f188966p;
            kotlin.jvm.internal.o.e(w3Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.view.IThumbPlayerVideoView");
            float f16 = ((d74.d) w3Var2).getF();
            long duration = gaVarV.f188966p.getDuration() - w9Var.f189503z;
            w9Var.A += duration;
            wy4.p pVar = w9Var.B;
            ArrayList arrayList = (pVar == null || (map6 = pVar.f418206k) == null) ? null : (ArrayList) map6.get(Float.valueOf(f16));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(Long.valueOf(duration));
            wy4.p pVar2 = w9Var.B;
            if (pVar2 != null && (map5 = pVar2.f418206k) != null) {
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - w9Var.f189501x;
            w9Var.f189502y += jCurrentTimeMillis;
            wy4.p pVar3 = w9Var.B;
            ArrayList arrayList2 = (pVar3 == null || (map4 = pVar3.f418207l) == null) ? null : (ArrayList) map4.get(Float.valueOf(f16));
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            arrayList2.add(Long.valueOf(jCurrentTimeMillis));
            wy4.p pVar4 = w9Var.B;
            if (pVar4 != null && (map3 = pVar4.f418207l) != null) {
            }
            StringBuilder sb6 = new StringBuilder();
            wy4.p pVar5 = w9Var.B;
            if (pVar5 != null && (map2 = pVar5.f418206k) != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    Iterator it = ((Iterable) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        if (sb6.length() > 0) {
                            sb6.append("#");
                        }
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(((Number) entry.getKey()).floatValue());
                        sb7.append('|');
                        sb7.append(jLongValue);
                        sb6.append(sb7.toString());
                    }
                }
            }
            StringBuilder sb8 = new StringBuilder();
            wy4.p pVar6 = w9Var.B;
            if (pVar6 != null && (map = pVar6.f418207l) != null) {
                for (Map.Entry entry2 : map.entrySet()) {
                    Iterator it5 = ((Iterable) entry2.getValue()).iterator();
                    while (it5.hasNext()) {
                        long jLongValue2 = ((Number) it5.next()).longValue();
                        if (sb8.length() > 0 ? z16 : false) {
                            sb8.append("#");
                        }
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(((Number) entry2.getKey()).floatValue());
                        sb9.append('|');
                        sb9.append(jLongValue2);
                        sb8.append(sb9.toString());
                        z16 = true;
                    }
                }
            }
            wy4.p pVar7 = w9Var.B;
            if (pVar7 != null) {
                pVar7.f418208m = w9Var.f189502y;
            }
            if (pVar7 != null) {
                pVar7.f418209n = w9Var.A;
            }
            n0 n0Var3 = w9Var.f188867d;
            if (n0Var3 == null || (imageGalleryUI = n0Var3.f189142g) == null) {
                imageGalleryUI = null;
            }
            oh5.l[] lVarArr = new oh5.l[11];
            lVarArr[0] = new oh5.l("playeridentifier", Long.valueOf(wy4.p.f418194p));
            wy4.p pVar8 = w9Var.B;
            lVarArr[1] = new oh5.l("chat_username", pVar8 != null ? pVar8.f418203h : null);
            lVarArr[2] = new oh5.l("msgid", pVar8 != null ? Long.valueOf(pVar8.f418205j) : null);
            wy4.p pVar9 = w9Var.B;
            lVarArr[3] = new oh5.l("chat_type", pVar9 != null ? Integer.valueOf(pVar9.f418204i) : null);
            lVarArr[4] = new oh5.l("report_scene", Integer.valueOf(wy4.p.f418195q));
            lVarArr[5] = new oh5.l("video_stay_time_ms", Long.valueOf(System.currentTimeMillis() - (imageGalleryUI != null ? imageGalleryUI.H1 : 0L)));
            lVarArr[6] = new oh5.l("speed_paly_process_list", sb6.toString());
            lVarArr[7] = new oh5.l("speed_paly_real_list", sb8.toString());
            wy4.p pVar10 = w9Var.B;
            lVarArr[8] = new oh5.l("play_real_time_ms", pVar10 != null ? Long.valueOf(pVar10.f418208m) : null);
            wy4.p pVar11 = w9Var.B;
            lVarArr[9] = new oh5.l("play_process_time_ms", pVar11 != null ? Long.valueOf(pVar11.f418209n) : null);
            wy4.p pVar12 = w9Var.B;
            lVarArr[10] = new oh5.l("video_time_ms", pVar12 != null ? Long.valueOf(pVar12.f418210o) : null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("video_end_play", ph5.c1.j(lVarArr), 31762);
            w9Var.B = null;
            wy4.p.f418194p = System.currentTimeMillis();
            w9Var.f188867d.f189142g.e9(false);
            z16 = true;
        }
        w9Var.L(gaVarV, z16);
        ImageGalleryUI imageGalleryUI2 = w9Var.f188867d.f189142g;
        imageGalleryUI2.L7();
        imageGalleryUI2.D1.a(0);
        gaVarV.g(false, 0.0f);
        aw0.b3.y(w9Var.f189496s, 0, dVar.getIsOnlineVideo());
        dVar.stop();
        w9Var.O(false);
    }
}
