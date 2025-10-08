package rl2;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorFollowMusicPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.a7;
import iw1.d0;
import iw1.e0;
import m00.k0;
import oy1.e;

/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a */
    public static final b f346851a = new b();

    public final RecordConfigProvider a() {
        m2.j("Finder.FinderVideoEditorConfig", "getAlbumProvider", null);
        go.b bVar = new go.b();
        bVar.e(true);
        bVar.g(true);
        bVar.c(false);
        bVar.b(true);
        bVar.i(R.drawable.jk, 0, "", 0);
        RecordConfigProvider recordConfigProviderD = RecordConfigProvider.d("", "");
        recordConfigProviderD.F = 11;
        recordConfigProviderD.f146463o = bVar.f254736a;
        ((a7) ((k0) n0.c(k0.class))).getClass();
        VideoTransPara videoTransParaF1 = a20.f118939a.f1();
        recordConfigProviderD.f146462n = videoTransParaF1;
        recordConfigProviderD.f146465q = 3;
        recordConfigProviderD.f146471w = videoTransParaF1.f66757h * 1000;
        bVar.h(false);
        b(recordConfigProviderD, false);
        return recordConfigProviderD;
    }

    public final void b(RecordConfigProvider recordConfigProvider, boolean z16) {
        boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_use_timeline_editor, true);
        m2.j("Finder.FinderVideoEditorConfig", "useTimelineEditor: " + zNa, null);
        if (zNa) {
            recordConfigProvider.a(4, TimelineEditorFollowMusicPluginLayout.class.getName());
        } else {
            recordConfigProvider.a(4, MultiVideoFullScreenPluginLayout.class.getName());
        }
        recordConfigProvider.a(3, MultiVideoFullScreenPluginLayout.class.getName());
        recordConfigProvider.a(1, MultiVideoFullScreenPluginLayout.class.getName());
        recordConfigProvider.a(0, FinderRecordPluginLayout.class.getName());
        if (z16) {
            uj2.a aVar = uj2.a.f373432a;
            if (!as0.b.f8844a.a()) {
                recordConfigProvider.a(0, FinderRecordPluginLayout.class.getName());
            } else {
                recordConfigProvider.a(0, ShootComposingPluginLayout.class.getName());
                recordConfigProvider.M.putInt("key_camera_instance", 3);
            }
        }
    }
}
