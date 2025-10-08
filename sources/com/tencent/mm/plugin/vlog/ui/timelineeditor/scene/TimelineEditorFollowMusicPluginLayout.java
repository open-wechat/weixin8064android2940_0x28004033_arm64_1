package com.tencent.mm.plugin.vlog.ui.timelineeditor.scene;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import bv4.n0;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.a8;
import fk2.k2;
import fn0.b;
import gi3.e;
import hc4.f;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import ph5.b0;
import ph5.c0;
import pp2.i9;
import qb4.k;
import uh3.y;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/timelineeditor/scene/TimelineEditorFollowMusicPluginLayout;", "Lcom/tencent/mm/plugin/vlog/ui/timelineeditor/scene/TimelineEditorPlatformVideoPluginLayout;", "Lqb4/k;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Loh5/g;", "getMusicPlugin", "()Lqb4/k;", "musicPlugin", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class TimelineEditorFollowMusicPluginLayout extends TimelineEditorPlatformVideoPluginLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public final g musicPlugin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineEditorFollowMusicPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.musicPlugin = h.a(new f(this));
    }

    private final k getMusicPlugin() {
        return (k) ((n) this.musicPlugin).getValue();
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout, com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout
    public String C() {
        return "MicroMsg.TimelineEditorFollowMusicPluginLayout";
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) throws Resources.NotFoundException {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        m2.j("MicroMsg.TimelineEditorFollowMusicPluginLayout", "init logic " + configProvider, null);
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout, com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout, ui3.z
    public void l(ui3.y status, Bundle bundle) {
        Bundle bundle2;
        AudioCacheInfo audioCacheInfo;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5;
        o.g(status, "status");
        String string = null;
        m2.j("MicroMsg.TimelineEditorFollowMusicPluginLayout", "statusChange " + status + " param:" + bundle, null);
        if (status == ui3.y.f373245t1) {
            e eVar = e.f247261c;
            int i16 = eVar.f247263b.getInt("SOUND_TRACK_TYPE", 0);
            m2.j("MicroMsg.TimelineEditorFollowMusicPluginLayout", "statusChange: EDIT_FINISH currentSoundTrackType=" + i16, null);
            if (i16 <= 0) {
                eVar.e(0);
            }
            k musicPlugin = getMusicPlugin();
            Bundle bundle6 = eVar.f247263b;
            if (musicPlugin != null && (audioCacheInfo = musicPlugin.f335321r) != null) {
                int i17 = audioCacheInfo.f146504p;
                if (audioCacheInfo.f146507s) {
                    m2.j("MicroMsg.TimelineEditorFollowMusicPluginLayout", "statusChange: EDIT_FINISH, audio  local, soundTrackType=" + i17, null);
                    b captureInfo = getCaptureInfo();
                    bundle6.putString("ORIGIN_MUSIC_ID", (captureInfo == null || (bundle5 = captureInfo.f231936n) == null) ? null : bundle5.getString("KEY_ORIGIN_MUSIC_ID"));
                    b captureInfo2 = getCaptureInfo();
                    bundle6.putString("ORIGIN_MUSIC_PATH", (captureInfo2 == null || (bundle4 = captureInfo2.f231936n) == null) ? null : bundle4.getString("KEY_ORIGIN_MUSIC_PATH"));
                    b captureInfo3 = getCaptureInfo();
                    bundle6.putByteArray("ORIGIN_MUSIC_INFO", (captureInfo3 == null || (bundle3 = captureInfo3.f231936n) == null) ? null : bundle3.getByteArray("KEY_ORIGIN_MUSIC_INFO"));
                } else if (audioCacheInfo.f146513y == null) {
                    m2.j("MicroMsg.TimelineEditorFollowMusicPluginLayout", "statusChange: EDIT_FINISH, audio finderObject null, soundTrackType=" + i17, null);
                    bundle6.putByteArray("MEDIA_EXTRA_MUSIC", audioCacheInfo.f146495d.toByteArray());
                }
                eVar.e(i17);
            }
            b captureInfo4 = getCaptureInfo();
            if (captureInfo4 != null && (bundle2 = captureInfo4.f231936n) != null) {
                string = bundle2.getString("KEY_ORIGIN_BGM_URL");
            }
            bundle6.putString("ORIGIN_BGM_URL", string);
            k musicPlugin2 = getMusicPlugin();
            bundle6.putBoolean("MEDIA_IS_MUTE", (musicPlugin2 != null ? musicPlugin2.B() : false) || this.isMediaMute);
            bundle6.putBoolean("MUSIC_IS_MUTE", getMusicPlugin() != null ? !r0.A().getWithMusic() : false);
        }
        super.l(status, bundle);
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout, com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) throws JSONException, IOException {
        k musicPlugin;
        Bundle bundle;
        Bundle bundle2;
        VideoCaptureReportInfo videoCaptureReportInfo;
        VideoCaptureReportInfo videoCaptureReportInfo2;
        Bundle bundle3;
        String string;
        String string2;
        boolean z16;
        Bundle bundle4;
        Bundle bundle5;
        Bundle bundle6;
        String string3;
        Bundle bundle7;
        Bundle bundle8;
        Bundle bundle9;
        Bundle bundle10;
        Integer numValueOf = null;
        m2.j("MicroMsg.TimelineEditorFollowMusicPluginLayout", "loadCurrentPage:" + bVar, null);
        String string4 = (bVar == null || (bundle10 = bVar.f231936n) == null) ? null : bundle10.getString("KEY_ORIGIN_MUSIC_PATH");
        boolean z17 = false;
        if (x8.K0(string4)) {
            AudioCacheInfo audioCacheInfo = (bVar == null || (bundle = bVar.f231936n) == null) ? null : (AudioCacheInfo) bundle.getParcelable("KEY_SELECT_AUDIO_INFO");
            if (audioCacheInfo != null && (musicPlugin = getMusicPlugin()) != null) {
                musicPlugin.J(b0.c(audioCacheInfo));
            }
            m2.j("MicroMsg.TimelineEditorFollowMusicPluginLayout", "initFollowMusicLogic audioInfo2:" + audioCacheInfo, null);
        } else {
            boolean zG = G();
            String str = "";
            if (bVar == null || (bundle9 = bVar.f231936n) == null || (string = bundle9.getString("KEY_ORIGIN_MUSIC_NAME")) == null) {
                string = "";
            }
            int maxCropVideoDurationMs = (bVar == null || (bundle8 = bVar.f231936n) == null) ? 0 : bundle8.getInt("KEY_ORIGIN_MUSIC_PLAY_DURATION", 0);
            if (!zG || maxCropVideoDurationMs <= 0) {
                maxCropVideoDurationMs = (int) getMaxCropVideoDurationMs();
            }
            if (bVar == null || (bundle7 = bVar.f231936n) == null || (string2 = bundle7.getString("KEY_ORIGIN_MUSIC_AUTHOR")) == null) {
                string2 = "";
            }
            ArrayList arrayList = (!zG || o.b(string2, "")) ? new ArrayList() : c0.d(string2);
            if (zG && bVar != null && (bundle6 = bVar.f231936n) != null && (string3 = bundle6.getString("KEY_ORIGIN_MUSIC_COVER_URL")) != null) {
                str = string3;
            }
            AudioCacheInfo audioCacheInfo2 = new AudioCacheInfo();
            audioCacheInfo2.f146496e = (int) System.currentTimeMillis();
            audioCacheInfo2.f146504p = (bVar == null || (bundle5 = bVar.f231936n) == null) ? false : bundle5.getBoolean("KEY_BGM_IF_ORIGIN") ? 1 : 2;
            audioCacheInfo2.f146501m = true;
            audioCacheInfo2.f146507s = true;
            audioCacheInfo2.f146500i = string4;
            audioCacheInfo2.f146508t = string;
            audioCacheInfo2.f146505q = maxCropVideoDurationMs;
            audioCacheInfo2.f146510v = str;
            audioCacheInfo2.f146499h = arrayList;
            k musicPlugin2 = getMusicPlugin();
            if (musicPlugin2 != null) {
                musicPlugin2.J(b0.c(audioCacheInfo2));
            }
            boolean z18 = (bVar == null || (bundle4 = bVar.f231936n) == null) ? false : bundle4.getBoolean("KEY_DISABLE_ADD_MUSIC");
            k musicPlugin3 = getMusicPlugin();
            if (musicPlugin3 != null && musicPlugin3.f335325v != (!z18)) {
                musicPlugin3.f335325v = z16;
            }
            m2.j("MicroMsg.TimelineEditorFollowMusicPluginLayout", "initFollowMusicLogic audioInfo1:" + audioCacheInfo2, null);
        }
        if (bVar != null && (bundle3 = bVar.f231936n) != null) {
            z17 = bundle3.getBoolean("KEY_MEDIA_MUTE", false);
        }
        setMediaMute(z17);
        super.q(bVar);
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            Intent intent = activity.getIntent();
            RecordConfigProvider configProvider = getConfigProvider();
            intent.putExtra("key_ref_feed_id", (configProvider == null || (videoCaptureReportInfo2 = configProvider.I) == null) ? null : Long.valueOf(videoCaptureReportInfo2.f146480h));
            Intent intent2 = activity.getIntent();
            RecordConfigProvider configProvider2 = getConfigProvider();
            if (configProvider2 != null && (videoCaptureReportInfo = configProvider2.I) != null) {
                numValueOf = Integer.valueOf(videoCaptureReportInfo.f146479g);
            }
            intent2.putExtra("key_ref_comment_scene", numValueOf);
            i9 i9Var = (i9) n0.c(i9.class);
            Context context2 = getContext();
            o.f(context2, "getContext(...)");
            ((a8) i9Var).getClass();
            k2.M(k2.f230402a, context2, 67, null, 0L, 0, 28, null);
        }
        RecordConfigProvider configProvider3 = getConfigProvider();
        if (configProvider3 == null || (bundle2 = configProvider3.M) == null || !bundle2.containsKey("SOUND_TRACK_TYPE")) {
            return;
        }
        e.f247261c.e(bundle2.getInt("SOUND_TRACK_TYPE"));
    }
}
