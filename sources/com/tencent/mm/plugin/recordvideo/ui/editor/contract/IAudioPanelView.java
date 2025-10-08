package com.tencent.mm.plugin.recordvideo.ui.editor.contract;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import di5.l;
import ei3.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&JX\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00060\bj\b\u0012\u0004\u0012\u00020\u0006`\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0002H\u0016J\u00ad\u0001\u0010\"\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010!\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0013H\u0016J\u0010\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0002H\u0016J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0002H\u0016J\u0016\u0010,\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016J\u0010\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020*H\u0016J\u001e\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00132\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016J\b\u00101\u001a\u00020\u0002H\u0016J\b\u00102\u001a\u00020\u0002H\u0016J\b\u00103\u001a\u00020\u0002H\u0016J\b\u00104\u001a\u00020\u0002H&J\b\u00105\u001a\u00020\u0004H&J\b\u00106\u001a\u00020\u0004H&J\b\u00107\u001a\u00020\u0004H&R\u001e\u0010=\u001a\u0004\u0018\u0001088&@&X\u00a6\u000e\u00a2\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b>\u0010?R\u001c\u0010D\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\f\u001a\u0004\bA\u0010?\"\u0004\bB\u0010CR\u001c\u0010G\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\f\u001a\u0004\bE\u0010?\"\u0004\bF\u0010C\u00a8\u0006H\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/contract/IAudioPanelView;", "", "", "on", "Loh5/f0;", "toggleLyrics", "", "videoPath", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "imageList", "", "startTime", "endTime", "isPhotoToVideo", "Lei3/k;", "config", "disableRecommendMusic", "setup", "", "bgResId", "textColor", MimeTypes.BASE_TYPE_TEXT, "textCursor", "videoEditorTextColor", "checkResId", "checkResTintColor", "recMusicCardBgResId", "recMusicIconResId", "recMusicIconColor", "recMusicWaveColor", "recMusicTextColor", "searchMusicEntranceBgResId", "showCloseIcon", "resetStyle", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "resId", "setBackground", "enable", "enableSelectFinderVideo", "setPlayMusicWhenSearchFinish", "", "Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;", "audioList", "setLocalAudioList", "info", "onSelectMusic", b.INDEX, "addAudioListForAudioCache", "isShowFinderSelectPanel", "isShowFinderRedDot", "isClickFinderAudioWhenShowRedDot", "onBackPress", "destroy", "reset", "back", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$a;", "getCallback", "()Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$a;", "setCallback", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$a;)V", "callback", "getShouldShowSelectFinderVideoRedDot", "()Z", "shouldShowSelectFinderVideoRedDot", "getMuteOrigin", "setMuteOrigin", "(Z)V", "muteOrigin", "getWithMusic", "setWithMusic", "withMusic", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public interface IAudioPanelView {
    static /* synthetic */ void resetStyle$default(IAudioPanelView iAudioPanelView, Integer num, Integer num2, String str, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetStyle");
        }
        iAudioPanelView.resetStyle(num, num2, str, num3, (i16 & 16) != 0 ? null : num4, (i16 & 32) != 0 ? null : num5, (i16 & 64) != 0 ? null : num6, (i16 & 128) != 0 ? null : num7, (i16 & 256) != 0 ? null : num8, (i16 & 512) != 0 ? null : num9, (i16 & 1024) != 0 ? null : num10, (i16 & 2048) != 0 ? null : num11, (i16 & 4096) != 0 ? null : num12, (i16 & 8192) != 0 ? false : z16);
    }

    static /* synthetic */ void setup$default(IAudioPanelView iAudioPanelView, String str, ArrayList arrayList, long j16, long j17, boolean z16, k kVar, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setup");
        }
        iAudioPanelView.setup(str, (i16 & 2) != 0 ? new ArrayList() : arrayList, j16, j17, (i16 & 16) != 0 ? false : z16, (i16 & 32) != 0 ? new k() : kVar, (i16 & 64) != 0 ? false : z17);
    }

    default void addAudioListForAudioCache(int i16, List<AudioCacheInfo> audioList) {
        o.g(audioList, "audioList");
    }

    void back();

    void destroy();

    default void enableSelectFinderVideo(boolean z16) {
    }

    EditorAudioView.a getCallback();

    boolean getMuteOrigin();

    default boolean getShouldShowSelectFinderVideoRedDot() {
        return false;
    }

    boolean getWithMusic();

    /* renamed from: isClickFinderAudioWhenShowRedDot */
    default boolean getF146742y0() {
        return false;
    }

    /* synthetic */ boolean isShow();

    default boolean isShowFinderRedDot() {
        return false;
    }

    default boolean isShowFinderSelectPanel() {
        return false;
    }

    boolean onBackPress();

    default void onSelectMusic(AudioCacheInfo info) {
        o.g(info, "info");
    }

    void reset();

    default void resetStyle(Integer bgResId, Integer textColor, String text, Integer textCursor, Integer videoEditorTextColor, Integer checkResId, Integer checkResTintColor, Integer recMusicCardBgResId, Integer recMusicIconResId, Integer recMusicIconColor, Integer recMusicWaveColor, Integer recMusicTextColor, Integer searchMusicEntranceBgResId, boolean showCloseIcon) {
    }

    default void setBackground(int i16) {
    }

    void setCallback(EditorAudioView.a aVar);

    default void setLocalAudioList(List<AudioCacheInfo> audioList) {
        o.g(audioList, "audioList");
    }

    void setMuteOrigin(boolean z16);

    /* synthetic */ void setOnVisibleChangeCallback(l lVar);

    default void setPlayMusicWhenSearchFinish(boolean z16) {
    }

    /* synthetic */ void setShow(boolean z16);

    void setWithMusic(boolean z16);

    default void setup(String videoPath, ArrayList<String> imageList, long j16, long j17, boolean z16, k config, boolean z17) {
        o.g(videoPath, "videoPath");
        o.g(imageList, "imageList");
        o.g(config, "config");
    }

    void toggleLyrics(boolean z16);
}
