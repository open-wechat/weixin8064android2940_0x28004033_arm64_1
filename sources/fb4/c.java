package fb4;

import ah0.v;
import android.os.Bundle;
import android.view.View;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.vlog.model.i0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.el;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.l;
import ph5.b1;
import ph5.c1;
import ph5.q0;
import rj2.p;
import w00.e;
import wq4.gb2;
import wq4.ks;
import wq4.u54;
import wq4.v64;
import zj3.n;

/* loaded from: classes12.dex */
public class c implements EditorAudioView.a, sj3.b {

    /* renamed from: a */
    public final Bundle f227679a;

    /* renamed from: b */
    public final i0 f227680b;

    /* renamed from: c */
    public final /* synthetic */ EditorAudioView.a f227681c;

    /* renamed from: d */
    public AudioCacheInfo f227682d;

    /* renamed from: e */
    public String f227683e;

    /* renamed from: f */
    public final g f227684f;

    /* renamed from: g */
    public final g f227685g;

    public c(Bundle extra, i0 scene) throws IllegalArgumentException {
        o.g(extra, "extra");
        o.g(scene, "scene");
        this.f227679a = extra;
        this.f227680b = scene;
        if (!EditorAudioView.a.class.isInterface()) {
            throw new IllegalArgumentException("T must be an interface".toString());
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(EditorAudioView.a.class.getClassLoader(), new Class[]{EditorAudioView.a.class}, v.f3297b);
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.AudioCallback");
        }
        this.f227681c = (EditorAudioView.a) objNewProxyInstance;
        this.f227684f = h.a(new b(this));
        this.f227685g = h.a(new a(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void a() {
        this.f227681c.a();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void b(AudioCacheInfo info) {
        o.g(info, "info");
        this.f227681c.b(info);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void c(AudioCacheInfo info) {
        o.g(info, "info");
        this.f227681c.c(info);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void d(boolean z16, List lyricsInfos) {
        o.g(lyricsInfos, "lyricsInfos");
        this.f227681c.d(z16, lyricsInfos);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void e() {
        this.f227681c.e();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void f(String searchWord) {
        o.g(searchWord, "searchWord");
        this.f227683e = searchWord;
        Map mapL = c1.l(gb4.b.f237161a.c(this.f227679a), c1.j(new l("search_word", searchWord), new l("bgm_panel_tab", 1000)));
        m mVarC = n0.c(lq1.v.class);
        o.f(mVarC, "getService(...)");
        kq1.a aVar = (kq1.a) ((lq1.v) mVarC);
        aVar.xd(null, 8, 1, false);
        aVar.yc("bgm_panel_search_song", "search_trigger", mapL, 25496);
        aVar.gc("bgm_panel_search_song", "search_trigger", mapL, 1, false);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void g(boolean z16) {
        p("toggleOrigin", this.f227682d, "remove:" + z16);
        gb4.b bVar = gb4.b.f237161a;
        AudioCacheInfo audioCacheInfo = this.f227682d;
        Bundle bundle = this.f227679a;
        int i16 = !z16 ? 1 : 0;
        el reportInfoScene = o();
        o.g(reportInfoScene, "reportInfoScene");
        Map mapA = bVar.a("bgm_panel_acoustic", audioCacheInfo);
        mapA.put("status", Integer.valueOf(i16));
        bVar.g(25496, "bgm_panel_acoustic", bundle, (80 & 8) != 0 ? q0.f327432d : mapA, (80 & 16) != 0 ? null : null, (80 & 32) != 0 ? false : true, (80 & 64) != 0 ? false : false);
        gb2 gb2VarB = bVar.b(reportInfoScene);
        gb2VarB.set(6, Integer.valueOf(i16 ^ 1));
        bVar.i(reportInfoScene, gb2VarB);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void h(ks item, View itemView, boolean z16) {
        o.g(item, "item");
        o.g(itemView, "itemView");
        gb4.b.f237161a.g(0, "bgm_panel_classification", this.f227679a, b1.d(new l("bgm_classification_id", item.f403402d)), itemView, z16, !z16);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void i(AudioCacheInfo audioCacheInfo, String sourceTabType, View view, boolean z16, boolean z17, Bundle bundle) {
        o.g(sourceTabType, "sourceTabType");
        p("onAudioItemViewBehaviorReport", audioCacheInfo, null);
        gb4.b bVar = gb4.b.f237161a;
        Bundle bundle2 = this.f227679a;
        String str = this.f227683e;
        if (audioCacheInfo == null) {
            return;
        }
        int i16 = audioCacheInfo.f146504p;
        int i17 = 0;
        String str2 = i16 == 15 || i16 == 16 ? "bgm_panel_soundtrack" : "bgm_panel_song";
        Map mapA = bVar.a(str2, audioCacheInfo);
        int i18 = audioCacheInfo.f146504p;
        if (i18 == 15 || i18 == 16) {
            FinderObject finderObject = audioCacheInfo.f146513y;
            mapA.put("soundtrack_feedid", v.t(finderObject != null ? finderObject.getId() : 0L));
            mapA.put("soundtrack_scene", Integer.valueOf(audioCacheInfo.f146504p != 16 ? 1 : 2));
            mapA.put("card_index", Integer.valueOf(audioCacheInfo.f146511w + 1));
            m mVarC = n0.c(e.class);
            o.f(mVarC, "getService(...)");
            mapA.put("finder_post_sessionid", ((p) ((e) mVarC)).Ka());
            bVar.g(25496, str2, bundle2, mapA, view, z17, z16);
            return;
        }
        if (o.b(sourceTabType, "recommend")) {
            i17 = 1;
        } else if (o.b(sourceTabType, "like")) {
            i17 = 2;
        } else if (o.b(sourceTabType, oa.a.SEARCH) && audioCacheInfo.H != null) {
            i17 = 10001;
        } else if (o.b(sourceTabType, oa.a.SEARCH)) {
            i17 = 1000;
        }
        mapA.put("bgm_panel_tab", Integer.valueOf(i17));
        m mVarC2 = n0.c(e.class);
        o.f(mVarC2, "getService(...)");
        mapA.put("finder_post_sessionid", ((p) ((e) mVarC2)).Ka());
        if (o.b(oa.a.SEARCH, sourceTabType)) {
            if (str == null) {
                str = "";
            }
            mapA.put("search_word", str);
        }
        ks ksVar = audioCacheInfo.H;
        if (ksVar != null) {
            String category_id = ksVar.f403402d;
            o.f(category_id, "category_id");
            mapA.put("bgm_classification_id", category_id);
        }
        bVar.g(25496, str2, bundle2, mapA, view, z17, z16);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void j(AudioCacheInfo audioCacheInfo) {
        p("onAudioSelected", audioCacheInfo, null);
        this.f227682d = audioCacheInfo;
        if (audioCacheInfo == null) {
            yi3.h hVar = yi3.h.f437076a;
            hVar.f("KEY_MUSIC_ID_STRING");
            hVar.f("KEY_MUSIC_LIKE_FINDER_FEED_ID_STRING");
            hVar.f("KEY_SOUND_TRACK_TYPE");
            hVar.f("KEY_MUSIC_SESSION_BUFFER");
        } else {
            yi3.h hVar2 = yi3.h.f437076a;
            hVar2.n("KEY_MUSIC_ID_STRING", audioCacheInfo.b());
            u54 u54Var = audioCacheInfo.A;
            String str = u54Var != null ? u54Var.f411349m : null;
            if (str == null) {
                str = "";
            }
            hVar2.n("KEY_MUSIC_LIKE_FINDER_FEED_ID_STRING", str);
            hVar2.n("KEY_SOUND_TRACK_TYPE", Integer.valueOf(audioCacheInfo.f146504p));
            String str2 = audioCacheInfo.D;
            hVar2.n("KEY_MUSIC_SESSION_BUFFER", str2 != null ? str2 : "");
            int i16 = audioCacheInfo.f146504p;
            int i17 = 1;
            if (i16 != 7) {
                if (i16 == 8) {
                    i17 = 2;
                } else if (i16 == 9) {
                    i17 = 3;
                } else {
                    if (i16 == 10 || i16 == 12) {
                        i17 = 4;
                    } else {
                        if (i16 == 11 || i16 == 13) {
                            i17 = 5;
                        } else {
                            if (i16 != 1 && i16 != 2) {
                                i17 = 0;
                            }
                            i17 = i17 != 0 ? 6 : 0;
                        }
                    }
                }
            }
            hVar2.n("KEY_MUSIC_TYPE_INT", Integer.valueOf(i17));
            n nVar = n.f445315a;
            i0 scene = this.f227680b;
            o.g(scene, "scene");
            m2.j("MicroMsg.MusicPlayFirstFrameEventManager", "subscribeEvent " + scene, null);
            n.f445316b.put(scene, this);
            ((xj3.c) ((oh5.n) this.f227685g).getValue()).b((long) audioCacheInfo.f146496e);
        }
        gb4.b.f237161a.e(audioCacheInfo, o());
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void k(View view, ks ksVar) {
        gb4.b bVar = gb4.b.f237161a;
        Bundle bundle = this.f227679a;
        if (ksVar != null) {
            bVar.g(0, "bgm_classification_list", bundle, (80 & 8) != 0 ? q0.f327432d : b1.d(new l("bgm_classification_id", ksVar.f403402d)), (80 & 16) != 0 ? null : view, (80 & 32) != 0 ? false : false, (80 & 64) != 0 ? false : true);
            return;
        }
        m mVarC = n0.c(lq1.v.class);
        o.f(mVarC, "getService(...)");
        ((kq1.a) ((lq1.v) mVarC)).Wc(view);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void l() {
        gb4.b.f237161a.g(25496, "bgm_panel_search_song", this.f227679a, (80 & 8) != 0 ? q0.f327432d : null, (80 & 16) != 0 ? null : null, (80 & 32) != 0 ? false : true, (80 & 64) != 0 ? false : false);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void m(View view) {
        gb4.b.f237161a.g(0, "bgm_panel_classification", this.f227679a, (80 & 8) != 0 ? q0.f327432d : null, (80 & 16) != 0 ? null : view, (80 & 32) != 0 ? false : false, (80 & 64) != 0 ? false : true);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void n(boolean z16, AudioCacheInfo audioCacheInfo) {
        p("toggleMusic", audioCacheInfo, "isSelected:" + z16);
        this.f227682d = audioCacheInfo;
        gb4.b bVar = gb4.b.f237161a;
        Bundle bundle = this.f227679a;
        el reportInfoScene = o();
        o.g(reportInfoScene, "reportInfoScene");
        Map mapA = bVar.a("bgm_panel_music", audioCacheInfo);
        mapA.put("status", Integer.valueOf(audioCacheInfo != null ? 1 : 0));
        bVar.g(25496, "bgm_panel_music", bundle, (80 & 8) != 0 ? q0.f327432d : mapA, (80 & 16) != 0 ? null : null, (80 & 32) != 0 ? false : true, (80 & 64) != 0 ? false : false);
        gb2 gb2VarB = bVar.b(reportInfoScene);
        gb2VarB.set(4, Integer.valueOf(z16 ? 1 : 0));
        bVar.i(reportInfoScene, gb2VarB);
    }

    public final el o() {
        return (el) ((oh5.n) this.f227684f).getValue();
    }

    public final void p(String str, AudioCacheInfo audioCacheInfo, String str2) {
        u54 u54Var;
        v64 v64Var;
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(str);
        sb6.append("] selected:");
        sb6.append(audioCacheInfo != null);
        sb6.append(" reportInfoScene:");
        sb6.append(o());
        sb6.append(" itemType:");
        sb6.append(audioCacheInfo != null ? Integer.valueOf(audioCacheInfo.G) : null);
        sb6.append(" index:");
        sb6.append(audioCacheInfo != null ? Integer.valueOf(audioCacheInfo.f146511w) : null);
        sb6.append(" songId:");
        sb6.append(audioCacheInfo != null ? audioCacheInfo.b() : null);
        sb6.append(" musicId=");
        sb6.append(audioCacheInfo != null ? Integer.valueOf(audioCacheInfo.f146496e) : null);
        sb6.append(" listenId:");
        sb6.append(v.t((audioCacheInfo == null || (v64Var = audioCacheInfo.f146495d) == null) ? 0L : v64Var.f412301w));
        sb6.append(" mjMusicId=");
        sb6.append(audioCacheInfo != null ? audioCacheInfo.C : null);
        sb6.append(" finderFeedId=");
        sb6.append((audioCacheInfo == null || (u54Var = audioCacheInfo.A) == null) ? null : u54Var.f411349m);
        sb6.append(" source=");
        sb6.append(audioCacheInfo != null ? Integer.valueOf(audioCacheInfo.f146504p) : null);
        sb6.append(' ');
        if (str2 == null) {
            str2 = null;
        }
        sb6.append(str2);
        m2.j("MusicPickerReportCallback", sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void toggleLyrics(boolean z16) {
        p("toggleLyrics", this.f227682d, "isSelected:" + z16);
        gb4.b bVar = gb4.b.f237161a;
        AudioCacheInfo audioCacheInfo = this.f227682d;
        Bundle bundle = this.f227679a;
        el reportInfoScene = o();
        o.g(reportInfoScene, "reportInfoScene");
        Map mapA = bVar.a("bgm_panel_lyric", audioCacheInfo);
        mapA.put("status", Integer.valueOf(z16 ? 1 : 0));
        bVar.g(25496, "bgm_panel_lyric", bundle, (80 & 8) != 0 ? q0.f327432d : mapA, (80 & 16) != 0 ? null : null, (80 & 32) != 0 ? false : true, (80 & 64) != 0 ? false : false);
        gb2 gb2VarB = bVar.b(reportInfoScene);
        gb2VarB.set(5, Integer.valueOf(z16 ? 1 : 0));
        bVar.i(reportInfoScene, gb2VarB);
    }
}
