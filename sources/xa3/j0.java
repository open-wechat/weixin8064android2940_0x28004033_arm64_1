package xa3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.MvCardActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.MvEnterReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.MvInfoReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.MvVideoEditPlayReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.MvVideoPlayReportStruct;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import nt0.kc;
import ph5.n0;
import wq4.i72;
import wq4.j72;
import wq4.lh4;
import wq4.vh4;

/* loaded from: classes9.dex */
public final class j0 {

    /* renamed from: a */
    public static final j0 f421921a = new j0();

    /* renamed from: b */
    public static int f421922b;

    /* renamed from: c */
    public static vh4 f421923c;

    public final long a(u musicMv) {
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        return musicMv.f421985v > 0 ? (musicMv.f421986w + kc.c()) - musicMv.f421985v : musicMv.f421986w;
    }

    public final k0 b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        f0 f0Var = f0.f421891a;
        HashMap map = f0.f421897g;
        LinkedList<Map.Entry> linkedList = new LinkedList();
        linkedList.addAll(map.entrySet());
        ph5.g0.t(linkedList, i0.f421919d);
        long jIntValue = 1;
        long jIntValue2 = 1;
        for (Map.Entry entry : linkedList) {
            if (jIntValue < ((Number) entry.getKey()).intValue()) {
                jIntValue = ((Number) entry.getKey()).intValue();
            }
            if (jIntValue2 > ((Number) entry.getKey()).intValue()) {
                jIntValue2 = ((Number) entry.getKey()).intValue();
            }
        }
        return new k0(jIntValue, jIntValue2, ((Map.Entry) n0.X(linkedList)) != null ? ((Number) r11.getKey()).intValue() : 0L);
    }

    public final long c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 7, vh4.class);
        if (vh4Var == null) {
            return 0 / 1000;
        }
        if (vh4Var.f412534q <= 0) {
            boolean z16 = x8.f182599a;
            return (SystemClock.elapsedRealtime() - vh4Var.f412532o) - vh4Var.f412533p;
        }
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - vh4Var.f412534q;
        m2.j("MicroMsg.Mv.MvReportLogic", "pause music now, pauseTime:" + jElapsedRealtime, null);
        return (SystemClock.elapsedRealtime() - vh4Var.f412532o) - jElapsedRealtime;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106 A[PHI: r1
  0x0106: PHI (r1v12 com.tencent.mm.protocal.protobuf.FinderObject) = (r1v10 com.tencent.mm.protocal.protobuf.FinderObject), (r1v13 com.tencent.mm.protocal.protobuf.FinderObject) binds: [B:87:0x0104, B:81:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.content.Context r16, wq4.i72 r17, xa3.u r18, int r19, long r20) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xa3.j0.d(android.content.Context, wq4.i72, xa3.u, int, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(android.content.Context r17, wq4.i72 r18, xa3.u r19) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xa3.j0.e(android.content.Context, wq4.i72, xa3.u):void");
    }

    public final void f(Context context, i72 songInfo, u musicMv, int i16, int i17, int i18, int i19, int i26, int i27, String jumpType, int i28) {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        kotlin.jvm.internal.o.g(jumpType, "jumpType");
        m2.j("MicroMsg.Mv.MvReportLogic", "reportMvInfo, action:" + i16, null);
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 7, vh4.class);
        MvInfoReportStruct mvInfoReportStruct = new MvInfoReportStruct();
        if (vh4Var != null) {
            mvInfoReportStruct.f56638d = mvInfoReportStruct.b("ContextId", vh4Var.f412525e, true);
            String string2 = songInfo.getString(0);
            mvInfoReportStruct.f56639e = mvInfoReportStruct.b("SongName", string2 != null ? wk5.i0.r(string2, ",", " ", false) : null, true);
            String string3 = songInfo.getString(5);
            mvInfoReportStruct.f56640f = mvInfoReportStruct.b("SongId", string3 != null ? wk5.i0.r(string3, ",", " ", false) : null, true);
            mvInfoReportStruct.f56641g = mvInfoReportStruct.b("WebUrl", songInfo.getString(4), true);
            mvInfoReportStruct.f56642h = mvInfoReportStruct.b("DataUrl", songInfo.getString(2), true);
            String string4 = songInfo.getString(1);
            mvInfoReportStruct.f56643i = mvInfoReportStruct.b("Singer", string4 != null ? wk5.i0.r(string4, ",", " ", false) : null, true);
            long j16 = i16;
            mvInfoReportStruct.f56644j = j16;
            mvInfoReportStruct.f56645k = mvInfoReportStruct.b("AppId", songInfo.getString(3), true);
            String string5 = songInfo.getString(6);
            mvInfoReportStruct.f56646l = string5 == null || string5.length() == 0 ? 2L : 1L;
            mvInfoReportStruct.f56647m = mvInfoReportStruct.b("Sect", songInfo.getString(9), true);
            mvInfoReportStruct.f56648n = mvInfoReportStruct.b("CoverURL", songInfo.getString(8), true);
            mvInfoReportStruct.f56644j = j16;
            mvInfoReportStruct.f56650p = i17;
            mvInfoReportStruct.f56651q = i18;
            j72 j72Var = (j72) songInfo.getCustom(17);
            mvInfoReportStruct.f56652r = mvInfoReportStruct.b("H5URL", (j72Var == null || (string = j72Var.getString(0)) == null) ? "" : wk5.i0.r(string, ",", " ", false), true);
            mvInfoReportStruct.f56653s = i19;
            mvInfoReportStruct.f56655u = i27;
            mvInfoReportStruct.f56654t = i26;
            mvInfoReportStruct.f56656v = mvInfoReportStruct.b("JumpType", jumpType, true);
            mvInfoReportStruct.f56657w = i28;
        }
        mvInfoReportStruct.k();
        mvInfoReportStruct.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010a A[PHI: r11
  0x010a: PHI (r11v10 com.tencent.mm.protocal.protobuf.FinderObject) = (r11v8 com.tencent.mm.protocal.protobuf.FinderObject), (r11v11 com.tencent.mm.protocal.protobuf.FinderObject) binds: [B:82:0x0108, B:76:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(android.content.Context r10, wq4.i72 r11, xa3.u r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xa3.j0.h(android.content.Context, wq4.i72, xa3.u, int, int):void");
    }

    public final void i(Context context, i72 songInfo, u musicMv, int i16, int i17, String jumpType) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        kotlin.jvm.internal.o.g(jumpType, "jumpType");
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 7, vh4.class);
        f421923c = vh4Var;
        MvEnterReportStruct mvEnterReportStruct = new MvEnterReportStruct();
        if (vh4Var != null) {
            mvEnterReportStruct.f56592d = mvEnterReportStruct.b("ContextId", vh4Var.f412525e, true);
            mvEnterReportStruct.f56597i = vh4Var.f412524d;
            mvEnterReportStruct.f56598j = mvEnterReportStruct.b("FromSourceId", vh4Var.f412527g, true);
            vh4Var.f412535r = 0;
            vh4Var.f412536s = 0;
            vh4Var.f412539v = 0L;
            vh4Var.f412537t = 0;
            vh4Var.f412538u = 2;
            if (vh4Var.f412524d == 18) {
                f421922b = 18;
            }
        }
        if (f421922b == 18 && (context instanceof Activity)) {
            Intent intent = ((Activity) context).getIntent();
            mvEnterReportStruct.B = mvEnterReportStruct.b("SceneNote", intent != null ? intent.getStringExtra("key_mv_scene_note") : null, true);
        }
        String string = songInfo.getString(0);
        mvEnterReportStruct.f56593e = mvEnterReportStruct.b("SongName", string != null ? wk5.i0.r(string, ",", " ", false) : null, true);
        mvEnterReportStruct.f56596h = mvEnterReportStruct.b("AppId", songInfo.getString(3), true);
        mvEnterReportStruct.f56594f = mvEnterReportStruct.b("WebUrl", songInfo.getString(4), true);
        mvEnterReportStruct.f56595g = mvEnterReportStruct.b("DataUrl", songInfo.getString(2), true);
        String string2 = songInfo.getString(6);
        mvEnterReportStruct.f56601m = string2 == null || string2.length() == 0 ? 2L : 1L;
        Long l16 = musicMv.f421966c;
        mvEnterReportStruct.f56599k = mvEnterReportStruct.b("MvObjectId", ah0.v.t(l16 != null ? l16.longValue() : 0L), true);
        mvEnterReportStruct.f56600l = mvEnterReportStruct.b("MvNonceId", musicMv.f421967d, true);
        String string3 = songInfo.getString(5);
        mvEnterReportStruct.f56602n = mvEnterReportStruct.b("SongId", string3 != null ? wk5.i0.r(string3, ",", " ", false) : null, true);
        mvEnterReportStruct.f56603o = 1L;
        String string4 = songInfo.getString(1);
        mvEnterReportStruct.f56610v = mvEnterReportStruct.b("Singer", string4 != null ? wk5.i0.r(string4, ",", " ", false) : null, true);
        mvEnterReportStruct.F = mvEnterReportStruct.b("PlaySameSongSessionId", z.f422016i, true);
        m2.j("MicroMsg.Mv.MvReportLogic", "reportMvMainUIEnter struct.contextId:" + mvEnterReportStruct.f56592d + ", playSameSongSessionId:" + mvEnterReportStruct.F, null);
        mvEnterReportStruct.k();
        mvEnterReportStruct.o();
    }

    public final void j(Context context, lh4 lh4Var, int i16, q qVar, x64.a aVar, x64.b bVar) {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        if (lh4Var == null || qVar == null || aVar == null || bVar == null) {
            return;
        }
        long j16 = aVar.f421124a;
        boolean z16 = x8.f182599a;
        aVar.f421126c = SystemClock.elapsedRealtime() - j16;
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 7, vh4.class);
        MvVideoEditPlayReportStruct mvVideoEditPlayReportStruct = new MvVideoEditPlayReportStruct();
        if (vh4Var != null) {
            mvVideoEditPlayReportStruct.f56691e = mvVideoEditPlayReportStruct.b("contextId", vh4Var.f412525e, true);
            mvVideoEditPlayReportStruct.f56690d = vh4Var.f412524d;
        }
        o oVar = qVar.f421956n;
        boolean zB = oVar != null ? oVar.b() : false;
        boolean z17 = qVar.f421957o != null;
        FinderObject finderObject = (FinderObject) lh4Var.getCustom(0);
        if (finderObject == null || (string = Long.valueOf(finderObject.getId()).toString()) == null) {
            string = "";
        }
        mvVideoEditPlayReportStruct.f56692f = mvVideoEditPlayReportStruct.b("mvObjectId", string, true);
        FinderObject finderObject2 = (FinderObject) lh4Var.getCustom(0);
        mvVideoEditPlayReportStruct.f56693g = mvVideoEditPlayReportStruct.b("mvNonceId", finderObject2 != null ? finderObject2.getObjectNonceId() : null, true);
        mvVideoEditPlayReportStruct.f56694h = i16;
        mvVideoEditPlayReportStruct.f56695i = z17 ? 2 : 1;
        mvVideoEditPlayReportStruct.f56696j = zB ? 1 : 2;
        mvVideoEditPlayReportStruct.f56697k = aVar.f421125b;
        mvVideoEditPlayReportStruct.f56698l = aVar.f421127d;
        mvVideoEditPlayReportStruct.f56699m = aVar.f421133j;
        mvVideoEditPlayReportStruct.f56700n = aVar.f421134k;
        mvVideoEditPlayReportStruct.k();
        aVar.f421124a = SystemClock.elapsedRealtime();
        bVar.f421135a = 0;
        bVar.f421136b = 0L;
        bVar.f421137c = 0;
        bVar.f421138d = 0;
        mvVideoEditPlayReportStruct.o();
    }

    public final void k(Context context, i72 songInfo, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        m2.j("MicroMsg.Mv.MvReportLogic", "reportMvMusicCardAction, action:" + i16, null);
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 7, vh4.class);
        MvCardActionReportStruct mvCardActionReportStruct = new MvCardActionReportStruct();
        if (vh4Var != null) {
            mvCardActionReportStruct.f56543d = mvCardActionReportStruct.b("ContextId", vh4Var.f412525e, true);
            mvCardActionReportStruct.f56550k = vh4Var.f412524d;
            mvCardActionReportStruct.f56551l = mvCardActionReportStruct.b("FromSourceId", vh4Var.f412527g, true);
        }
        String string = songInfo.getString(0);
        mvCardActionReportStruct.f56544e = mvCardActionReportStruct.b("SongName", string != null ? wk5.i0.r(string, ",", " ", false) : null, true);
        String string2 = songInfo.getString(5);
        mvCardActionReportStruct.f56545f = mvCardActionReportStruct.b("SongId", string2 != null ? wk5.i0.r(string2, ",", " ", false) : null, true);
        mvCardActionReportStruct.f56546g = mvCardActionReportStruct.b("WebUrl", songInfo.getString(4), true);
        mvCardActionReportStruct.f56547h = mvCardActionReportStruct.b("DataUrl", songInfo.getString(2), true);
        String string3 = songInfo.getString(1);
        mvCardActionReportStruct.f56548i = mvCardActionReportStruct.b("Singer", string3 != null ? wk5.i0.r(string3, ",", " ", false) : null, true);
        mvCardActionReportStruct.f56552m = mvCardActionReportStruct.b("AppId", songInfo.getString(3), true);
        mvCardActionReportStruct.f56549j = i16;
        mvCardActionReportStruct.k();
        mvCardActionReportStruct.o();
    }

    public final void l(Context context, u musicMv, x64.e eVar) {
        String strR;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        if (eVar == null) {
            return;
        }
        HashMap map = eVar.f421147e;
        if (map.isEmpty()) {
            return;
        }
        long j16 = eVar.f421144b;
        boolean z16 = x8.f182599a;
        eVar.f421145c = SystemClock.elapsedRealtime() - j16;
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 7, vh4.class);
        MvVideoPlayReportStruct mvVideoPlayReportStruct = new MvVideoPlayReportStruct();
        if (vh4Var != null) {
            mvVideoPlayReportStruct.f56702e = mvVideoPlayReportStruct.b("contextId", vh4Var.f412525e, true);
            mvVideoPlayReportStruct.f56701d = vh4Var.f412524d;
        }
        mvVideoPlayReportStruct.f56704g = mvVideoPlayReportStruct.b("mvNonceId", musicMv.f421967d, true);
        Long l16 = musicMv.f421966c;
        mvVideoPlayReportStruct.f56703f = mvVideoPlayReportStruct.b("mvObjectId", l16 != null ? l16.toString() : null, true);
        mvVideoPlayReportStruct.f56705h = eVar.f421146d;
        mvVideoPlayReportStruct.f56707j = eVar.f421145c;
        Collection collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            i16 += ((x64.a) it.next()).f421127d;
        }
        mvVideoPlayReportStruct.f56706i = i16;
        try {
            lf0.g gVar = new lf0.g();
            for (Map.Entry entry : map.entrySet()) {
                lf0.g gVar2 = new lf0.g();
                gVar2.p("firstFrame", ((x64.a) entry.getValue()).f421125b);
                gVar2.p("playTime", ((x64.a) entry.getValue()).f421126c);
                gVar2.o("waitCount", ((x64.a) entry.getValue()).f421127d);
                gVar2.o("renderTime", ((x64.a) entry.getValue()).f421130g);
                if (((x64.a) entry.getValue()).f421134k != 1000) {
                    gVar2.o("errType", ((x64.a) entry.getValue()).f421133j);
                    gVar2.o("errCode", ((x64.a) entry.getValue()).f421134k);
                }
                if (((x64.a) entry.getValue()).f421131h > 0) {
                    gVar2.o("ptsNegative", ((x64.a) entry.getValue()).f421131h);
                }
                if (((x64.a) entry.getValue()).f421132i > 0) {
                    gVar2.o("ptsOutOfBound", ((x64.a) entry.getValue()).f421132i);
                }
                gVar.h(String.valueOf(((Number) entry.getKey()).intValue()), gVar2);
            }
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            strR = wk5.i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            m2.n("MicroMsg.MV.MvReportInfo", e16, "getJson", new Object[0]);
            strR = "";
        }
        mvVideoPlayReportStruct.f56708k = mvVideoPlayReportStruct.b("VideoPlayInfo", strR, true);
        Collection collectionValues2 = map.values();
        kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
        Iterator it5 = collectionValues2.iterator();
        int i17 = 0;
        while (it5.hasNext()) {
            i17 += ((x64.a) it5.next()).f421134k != 1000 ? 1 : 0;
        }
        mvVideoPlayReportStruct.f56709l = i17;
        mvVideoPlayReportStruct.k();
        map.clear();
        x64.b bVar = eVar.f421143a;
        if (bVar != null) {
            bVar.f421135a = 0;
            bVar.f421136b = 0L;
            bVar.f421137c = 0;
            bVar.f421138d = 0;
        }
        mvVideoPlayReportStruct.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d5 A[PHI: r9
  0x00d5: PHI (r9v10 com.tencent.mm.protocal.protobuf.FinderObject) = (r9v6 com.tencent.mm.protocal.protobuf.FinderObject), (r9v11 com.tencent.mm.protocal.protobuf.FinderObject) binds: [B:62:0x00d3, B:56:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(android.content.Context r8, wq4.i72 r9, xa3.u r10, int r11, int r12, java.lang.String r13, int r14) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xa3.j0.m(android.content.Context, wq4.i72, xa3.u, int, int, java.lang.String, int):void");
    }
}
