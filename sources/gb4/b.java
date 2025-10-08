package gb4;

import ah0.v;
import android.os.Bundle;
import android.view.View;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.k2;
import gf5.el;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.b1;
import ph5.c1;
import rj2.p;
import w00.e;
import wq4.gb2;
import wq4.u54;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a */
    public static final b f237161a = new b();

    public final Map a(String str, AudioCacheInfo audioCacheInfo) {
        if (audioCacheInfo == null) {
            return new LinkedHashMap();
        }
        u54 u54Var = audioCacheInfo.A;
        String str2 = u54Var != null ? u54Var.f411349m : null;
        if (str2 == null) {
            str2 = "";
        }
        String strB = audioCacheInfo.b();
        if (strB == null) {
            strB = "";
        }
        l[] lVarArr = new l[4];
        lVarArr[0] = new l("view_id", str);
        lVarArr[1] = new l("songid", strB);
        lVarArr[2] = new l("like_feedid", str2);
        String str3 = audioCacheInfo.D;
        lVarArr[3] = new l("session_buffer", str3 != null ? str3 : "");
        return c1.k(lVarArr);
    }

    public final gb2 b(el reportInfoScene) {
        m mVarC = n0.c(e.class);
        o.f(mVarC, "getService(...)");
        o.g(reportInfoScene, "reportInfoScene");
        return k2.f230402a.m(reportInfoScene);
    }

    public final Map c(Bundle bundle) {
        int i16;
        String string;
        String string2;
        String string3;
        long j16 = 0;
        if (bundle != null) {
            j16 = bundle.getLong("key_ref_feed_id", 0L);
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderRefFeedId by parse:" + j16, null);
        } else {
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderRefFeedId by default", null);
        }
        int i17 = 0;
        if (bundle != null) {
            i16 = bundle.getInt("key_ref_enter_scene", 0);
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderRefEnterScene by parse:" + i16, null);
        } else {
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderRefEnterScene by default:", null);
            i16 = 0;
        }
        l[] lVarArr = new l[8];
        String string4 = "";
        if (bundle != null) {
            string = bundle.getString("key_click_tab_context_id", "");
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderContextId by parse:" + string, null);
            o.d(string);
        } else {
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderClickTabContextId by default:", null);
            string = "";
        }
        lVarArr[0] = new l("finder_tab_context_id", string);
        if (bundle != null) {
            string2 = bundle.getString("FINDER_CONTEXT_ID", "");
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderContextId by parse:" + string2, null);
            o.d(string2);
        } else {
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderContextId by default:", null);
            string2 = "";
        }
        lVarArr[1] = new l("finder_context_id", string2);
        if (bundle != null) {
            i17 = bundle.getInt("key_from_comment_scene", 0);
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderCommentScene by parse:" + i17, null);
        } else {
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderCommentScene by default:", null);
        }
        lVarArr[2] = new l("comment_scene", Integer.valueOf(i17));
        lVarArr[3] = new l("source_feedid", v.t(j16));
        lVarArr[4] = new l("enterscene", Integer.valueOf(i16));
        if (bundle != null) {
            string3 = bundle.getString("KEY_EDIT_ID", "");
            m2.j("MicroMsg.TimelineEditorModelParser", "getEditId by parse:" + string3, null);
            o.d(string3);
        } else {
            m2.j("MicroMsg.TimelineEditorModelParser", "getEditId by default", null);
            string3 = "";
        }
        lVarArr[5] = new l("editid", string3);
        if (bundle != null) {
            string4 = bundle.getString("KEY_TEMPLATE_ID", "");
            m2.j("MicroMsg.TimelineEditorModelParser", "getTemplateId by parse:" + string4, null);
            o.d(string4);
        } else {
            m2.j("MicroMsg.TimelineEditorModelParser", "getTemplateId by default", null);
        }
        lVarArr[6] = new l("templateid", string4);
        lVarArr[7] = new l("video_music_bussid", 8);
        return c1.j(lVarArr);
    }

    public final void d(AudioCacheInfo audioCacheInfo, String viewId, String eventId, Bundle bundle, int i16, long j16) {
        o.g(viewId, "viewId");
        o.g(eventId, "eventId");
        Map mapL = c1.l(c(bundle), a(viewId, audioCacheInfo));
        m mVarC = n0.c(e.class);
        o.f(mVarC, "getService(...)");
        Map mapL2 = c1.l(mapL, c1.j(new l("finder_post_sessionid", ((p) ((e) mVarC)).Ka()), new l("bgm_panel_tab", Integer.valueOf(i16)), new l("bgm_play_time", Long.valueOf(j16))));
        m mVarC2 = n0.c(lq1.v.class);
        o.f(mVarC2, "getService(...)");
        ((kq1.a) ((lq1.v) mVarC2)).gc(viewId, eventId, mapL2, 1, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r14, gf5.el r15) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gb4.b.e(com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo, gf5.el):void");
    }

    public final void f(int i16, Bundle bundle) {
        Map mapL = c1.l(c(bundle), b1.d(new l("view_id", "bgm_panel")));
        m mVarC = n0.c(lq1.v.class);
        o.f(mVarC, "getService(...)");
        kq1.a aVar = (kq1.a) ((lq1.v) mVarC);
        aVar.lc("view_exp", mapL, i16);
        aVar.gc("bgm_panel", "view_exp", mapL, 1, false);
    }

    public final void g(int i16, String viewId, Bundle bundle, Map dynamicMap, View view, boolean z16, boolean z17) {
        o.g(viewId, "viewId");
        o.g(dynamicMap, "dynamicMap");
        Map mapL = c1.l(c(bundle), dynamicMap);
        if (z16) {
            m mVarC = n0.c(lq1.v.class);
            o.f(mVarC, "getService(...)");
            kq1.a aVar = (kq1.a) ((lq1.v) mVarC);
            aVar.lc("view_clk", mapL, i16);
            aVar.gc(viewId, "view_clk", mapL, 1, false);
        }
        if (!z17 || view == null) {
            return;
        }
        m mVarC2 = n0.c(lq1.v.class);
        o.f(mVarC2, "getService(...)");
        kq1.a aVar2 = (kq1.a) ((lq1.v) mVarC2);
        aVar2.pe(view, viewId);
        aVar2.xd(view, 32, 1, false);
        ((kq1.a) aVar2.ae(view, 32, i16)).Xd(view, mapL);
    }

    public final void i(el reportInfoScene, gb2 gb2Var) {
        m mVarC = n0.c(e.class);
        o.f(mVarC, "getService(...)");
        o.g(reportInfoScene, "reportInfoScene");
        k2.f230402a.R(reportInfoScene, gb2Var);
    }

    public final int j(int i16, AudioCacheInfo audioCacheInfo) {
        int i17;
        switch (i16) {
            case 1:
            case 4:
            case 7:
            case 8:
                i17 = 1;
                break;
            case 2:
            case 9:
                i17 = 2;
                break;
            case 3:
            case 10:
                i17 = 1000;
                break;
            case 5:
            case 6:
            default:
                i17 = 0;
                break;
        }
        if (i17 != 1000) {
            return i17;
        }
        if ((audioCacheInfo != null ? audioCacheInfo.H : null) != null) {
            return 10001;
        }
        return i17;
    }
}
