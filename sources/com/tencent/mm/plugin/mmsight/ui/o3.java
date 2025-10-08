package com.tencent.mm.plugin.mmsight.ui;

import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightSettingsUI f140584d;

    public o3(SightSettingsUI sightSettingsUI) {
        this.f140584d = sightSettingsUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightSettingsUI", "has connect", null);
        SightSettingsUI sightSettingsUI = this.f140584d;
        LinkedList linkedList = sightSettingsUI.i;
        linkedList.add(new t3(sightSettingsUI, "\u6253\u5f00\u6d4b\u8bd5\u4fe1\u606f", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_DEBUGINFO_INT_SYNC, new String[]{"Y", "N"}, new int[]{1, 0}));
        linkedList.add(new t3(sightSettingsUI, "\u62cd\u7167\u65b9\u5f0f", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_CAPTURE_TYPE_INT_SYNC, new String[]{"Image\u6d41", "\u9884\u89c8\u5e27"}, new int[]{1, 2}));
        linkedList.add(new t3(sightSettingsUI, "CameraApi", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_CAMERA_API_INT_SYNC, new String[]{"Camera2", "Camera1"}, new int[]{2, 1}));
        linkedList.add(new t3(sightSettingsUI, "\u5bf9\u7126\u65b9\u6848", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_FOCUS_INT_SYNC, new String[]{"System", "\u554a..."}, new int[]{1, 0}));
        linkedList.add(new t3(sightSettingsUI, "\u88c1\u526a\u65b9\u6848", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_FFMMPEGCUT_INT_SYNC, new String[]{"default", "mediacodecv21", "mediacodecv", "ffmpeg"}, new int[]{-1, 1, 2, 3}));
        linkedList.add(new t3(sightSettingsUI, "\u662f\u5426\u628a\u53cc\u901a\u97f3\u9891\u538b\u6210\u5355\u901a\u9053", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_COMPRESS_TO_SINGLE_CHANNEL_INT_SYNC, new String[]{"-1", "yes", "no"}, new int[]{-1, 1, 0}));
        linkedList.add(new t3(sightSettingsUI, "Thread", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_THREADCOUNT_INT_SYNC, new String[]{"-1", "1", "2", "3", "4", "5", "6"}, new int[]{-1, 1, 2, 3, 4, 5, 6}));
        linkedList.add(new t3(sightSettingsUI, "\u88c1\u526a\u9884\u89c8MediaPlayer", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_CLIP_PREVIEW_MEDIA_PLAYER_INT_SYNC, new String[]{"default", "\u7cfb\u7edf\u65b9\u6848", "MediaCodec\u89e3\u7801\u64ad\u653e\u65b9\u6848"}, new int[]{-1, 1, 2}));
        linkedList.add(new t3(sightSettingsUI, "\u97f3\u9891\u5f55\u5236\u65b9\u6848", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_AUDIO_RECORDER_TYPE_INT_SYNC, new String[]{"-1", "MediaCodec", "MediaRecorder"}, new int[]{-1, 1, 2}));
        linkedList.add(new t3(sightSettingsUI, "\u9884\u89c8\u88c1\u526a\u65b9\u5f0f", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_PREVIEW_CROP_INT_SYNC, new String[]{"\u8ddf\u968f\u914d\u7f6e", "\u9884\u89c8GPU\u88c1\u526a", "\u9884\u89c8CPU\u88c1\u526a"}, new int[]{-1, 1, 2}));
        linkedList.add(new t3(sightSettingsUI, "\u9884\u8bbe\u914d\u7f6e", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_SETTING_PRESET_INT_SYNC, new String[]{"\u8ddf\u540e\u53f0\u914d\u7f6e", "MediaCodec+540p\u5f55\u5236", "MediaCodec+720p\u53cc\u500d\u7801\u7387\u5f55\u5236+\u540e\u671f\u538b\u7f29", "FFMpeg+540p\u5f55\u5236", "FFMpeg+720p\u53cc\u500d\u7801\u7387\u5f55\u5236+\u540e\u671f\u538b\u7f29", "MediaCodec+720p\u539f\u7801\u7387\u5f55\u5236", "FFMpeg+720p\u539f\u7801\u7387\u5f55\u5236", "MediaCodec+1080p+\u5b9e\u65f6\u538b\u7f29", "MediaCodec+1080p+\u5b9e\u65f6\u538b\u7f29/\u65cb\u8f6c", "FFMpeg+1080p+\u5b9e\u65f6\u538b\u7f29", "FFMpeg+1080p+\u5b9e\u65f6\u538b\u7f29/\u65cb\u8f6c", "MediaCodec+1080p\u53cc\u500d\u7801\u7387+\u540e\u538b+\u5b9e\u65f6\u538b\u7f29"}, new int[]{-1, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11}));
        linkedList.add(new t3(sightSettingsUI, "\u91cd\u7f16\u7801\u629b\u5f02\u5e38\u5230\u515c\u5e95\u903b\u8f91", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_REMUX_THROW_ERROR_INT_SYNC, new String[]{"\u4e0d\u629b\u5f02\u5e38", "\u629b\u5f02\u5e38"}, new int[]{-1, 1}));
        linkedList.add(new t3(sightSettingsUI, "\u5f55\u5236\u521b\u5efa\u7f16\u7801\u5668\u629b\u5f02\u5e38", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_RECORD_THROW_ERROR_INT_SYNC, new String[]{"\u4e0d\u629b\u5f02\u5e38", "\u629b\u5f02\u5e38"}, new int[]{-1, 1}));
        linkedList.add(new t3(sightSettingsUI, "\u8f6c\u7801\u4f7f\u7528ffmpeg\u5408\u6210\u5668", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_RECORD_USE_FFMPEG_INT_SYNC, new String[]{"\u4f7f\u7528\u9ed8\u8ba4\u914d\u7f6e", "\u4f7f\u7528MP4V2", "\u4f7f\u7528FFMPEG"}, new int[]{-1, 1, 2}));
        linkedList.add(new t3(sightSettingsUI, "\u62cd\u6444\u4f7f\u7528ffmpeg\u5408\u6210\u5668", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_CAPTURE_USE_FFMPEG_INT_SYNC, new String[]{"\u4f7f\u7528\u9ed8\u8ba4\u914d\u7f6e", "\u4f7f\u7528MP4V2", "\u4f7f\u7528FFMPEG"}, new int[]{-1, 1, 2}));
        linkedList.add(new t3(sightSettingsUI, "ffmpeg\u5408\u6210\u5668\u5199\u5165Codec PTS", com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_RECORD_USE_FFMPEG_CODEC_PTS_INT_SYNC, new String[]{"\u4f7f\u7528\u9ed8\u8ba4\u914d\u7f6e", "\u5199\u5165Codec pts", "\u4e0d\u5199\u5165Codec pts\uff0c\u81ea\u5df1\u8ba1\u7b97"}, new int[]{-1, 1, 2}));
        sightSettingsUI.e = (ListView) sightSettingsUI.findViewById(R.id.i3y);
        r3 r3Var = new r3(sightSettingsUI);
        sightSettingsUI.f = r3Var;
        sightSettingsUI.e.setAdapter((ListAdapter) r3Var);
    }
}
