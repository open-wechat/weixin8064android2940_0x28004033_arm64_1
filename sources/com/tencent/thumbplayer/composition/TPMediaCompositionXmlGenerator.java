package com.tencent.thumbplayer.composition;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Xml;
import com.tencent.mapsdk.internal.rv;
import com.tencent.thumbplayer.adapter.strategy.utils.TPNativeKeyMap;
import com.tencent.thumbplayer.adapter.strategy.utils.TPNativeKeyMapUtil;
import com.tencent.thumbplayer.api.composition.ITPMediaAsset;
import com.tencent.thumbplayer.api.composition.ITPMediaAssetExtraParam;
import com.tencent.thumbplayer.api.composition.ITPMediaComposition;
import com.tencent.thumbplayer.api.composition.ITPMediaDRMAsset;
import com.tencent.thumbplayer.api.composition.ITPMediaRTCAsset;
import com.tencent.thumbplayer.api.composition.ITPMediaTrack;
import com.tencent.thumbplayer.api.composition.ITPMediaTrackClip;
import com.tencent.thumbplayer.api.composition.ITPMediaUrlAsset;
import com.tencent.thumbplayer.utils.TPCommonUtils;
import com.tencent.thumbplayer.utils.TPLogUtil;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes14.dex */
public class TPMediaCompositionXmlGenerator {
    private static final String TAG = "TPMediaCompositionXmlGenerator";

    private static void appendWithPreferredProperty(XmlSerializer xmlSerializer, ITPMediaAsset iTPMediaAsset) throws IllegalStateException, IOException, IllegalArgumentException {
        ITPMediaAssetExtraParam extraParam = iTPMediaAsset.getExtraParam();
        if (extraParam == null) {
            return;
        }
        appendWithPreferredType(xmlSerializer, extraParam, ITPMediaAssetExtraParam.TP_PLAYER_EXTRA_PARAM_PREFERRED_AUDIO);
        appendWithPreferredType(xmlSerializer, extraParam, ITPMediaAssetExtraParam.TP_PLAYER_EXTRA_PARAM_PREFERRED_SUBTITLE);
        appendWithPreferredType(xmlSerializer, extraParam, ITPMediaAssetExtraParam.TP_PLAYER_EXTRA_PARAM_PREFERRED_VIDEO);
    }

    private static void appendWithPreferredType(XmlSerializer xmlSerializer, ITPMediaAssetExtraParam iTPMediaAssetExtraParam, String str) throws IllegalStateException, IOException, IllegalArgumentException {
        TPMediaAssetOrderedMap tPMediaAssetOrderedMap = (TPMediaAssetOrderedMap) iTPMediaAssetExtraParam.getExtraObject(str);
        if (tPMediaAssetOrderedMap == null) {
            return;
        }
        xmlSerializer.startTag("", str);
        xmlSerializer.text(filterXmlIllegalString(tPMediaAssetOrderedMap.getKeyValueStr()));
        xmlSerializer.endTag("", str);
    }

    public static String buildAssetXmlFromComposition(ITPMediaComposition iTPMediaComposition) throws IllegalStateException, IOException, IllegalArgumentException {
        if (iTPMediaComposition == null) {
            return "";
        }
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        StringWriter stringWriter = new StringWriter();
        xmlSerializerNewSerializer.setOutput(stringWriter);
        xmlSerializerNewSerializer.startDocument(rv.f32703b, Boolean.TRUE);
        xmlSerializerNewSerializer.startTag("", "assets");
        List<ITPMediaTrack> allAVTracks = iTPMediaComposition.getAllAVTracks();
        if (TPCommonUtils.isEmpty(allAVTracks)) {
            List<ITPMediaTrack> allVideoTracks = iTPMediaComposition.getAllVideoTracks();
            List<ITPMediaTrack> allAudioTracks = iTPMediaComposition.getAllAudioTracks();
            if (TPCommonUtils.isEmpty(allVideoTracks) && TPCommonUtils.isEmpty(allAudioTracks)) {
                return "";
            }
            TPMediaComposition tPMediaComposition = (TPMediaComposition) iTPMediaComposition;
            long videoDuration = tPMediaComposition.getVideoDuration();
            dealWithTrackInfo(xmlSerializerNewSerializer, allVideoTracks, 2, tPMediaComposition.getAudioDuration());
            dealWithTrackInfo(xmlSerializerNewSerializer, allAudioTracks, 3, videoDuration);
        } else {
            dealWithTrackInfo(xmlSerializerNewSerializer, allAVTracks, 1, 0L);
        }
        xmlSerializerNewSerializer.endTag("", "assets");
        xmlSerializerNewSerializer.endDocument();
        return stringWriter.toString();
    }

    private static void buildWithTrackClipWithTags(XmlSerializer xmlSerializer, List<ITPMediaTrackClip> list, String str, String str2) throws IllegalStateException, IOException, IllegalArgumentException {
        xmlSerializer.startTag("", str);
        xmlSerializer.startTag("", str2);
        Iterator<ITPMediaTrackClip> it = list.iterator();
        while (it.hasNext()) {
            dealWithClipInfo(xmlSerializer, it.next());
        }
        xmlSerializer.endTag("", str2);
        xmlSerializer.endTag("", str);
    }

    public static String buildXmlPathFromAudioClip(ITPMediaTrackClip iTPMediaTrackClip) throws IllegalStateException, IOException, IllegalArgumentException {
        if (iTPMediaTrackClip == null || iTPMediaTrackClip.getMediaType() != 3) {
            return "";
        }
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        StringWriter stringWriter = new StringWriter();
        xmlSerializerNewSerializer.setOutput(stringWriter);
        xmlSerializerNewSerializer.startDocument(rv.f32703b, Boolean.TRUE);
        xmlSerializerNewSerializer.startTag("", "assets");
        xmlSerializerNewSerializer.startTag("", "audio_tracks");
        xmlSerializerNewSerializer.startTag("", "audio_track");
        dealWithClipInfo(xmlSerializerNewSerializer, iTPMediaTrackClip);
        xmlSerializerNewSerializer.endTag("", "audio_track");
        xmlSerializerNewSerializer.endTag("", "audio_tracks");
        xmlSerializerNewSerializer.endTag("", "assets");
        xmlSerializerNewSerializer.endDocument();
        return stringWriter.toString();
    }

    public static String buildXmlPathFromDrmAsset(ITPMediaDRMAsset iTPMediaDRMAsset) throws IllegalStateException, IOException, IllegalArgumentException {
        if (iTPMediaDRMAsset == null) {
            return "";
        }
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        StringWriter stringWriter = new StringWriter();
        xmlSerializerNewSerializer.setOutput(stringWriter);
        xmlSerializerNewSerializer.startDocument(rv.f32703b, Boolean.TRUE);
        xmlSerializerNewSerializer.startTag("", "assets");
        xmlSerializerNewSerializer.startTag("", "av_tracks");
        xmlSerializerNewSerializer.startTag("", "av_track");
        xmlSerializerNewSerializer.startTag("", "track_clip");
        xmlSerializerNewSerializer.startTag("", "clip_id");
        xmlSerializerNewSerializer.text(Integer.toString(0));
        xmlSerializerNewSerializer.endTag("", "clip_id");
        xmlSerializerNewSerializer.startTag("", "clip_placeHolder");
        xmlSerializerNewSerializer.text("0");
        xmlSerializerNewSerializer.endTag("", "clip_placeHolder");
        xmlSerializerNewSerializer.startTag("", "clip_path");
        xmlSerializerNewSerializer.text(filterXmlIllegalString(iTPMediaDRMAsset.getDrmPlayUrl()));
        xmlSerializerNewSerializer.endTag("", "clip_path");
        xmlSerializerNewSerializer.startTag("", "clip_drmType");
        xmlSerializerNewSerializer.text(String.valueOf(TPNativeKeyMapUtil.toNativeIntValue(TPNativeKeyMap.MapDrmType.class, iTPMediaDRMAsset.getDrmType())));
        xmlSerializerNewSerializer.endTag("", "clip_drmType");
        xmlSerializerNewSerializer.startTag("", "clip_drmProvisionUrl");
        xmlSerializerNewSerializer.text(filterXmlIllegalString(iTPMediaDRMAsset.getDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_PROVISION_URL, "")));
        xmlSerializerNewSerializer.endTag("", "clip_drmProvisionUrl");
        xmlSerializerNewSerializer.startTag("", "clip_drmLicenseUrl");
        xmlSerializerNewSerializer.text(filterXmlIllegalString(iTPMediaDRMAsset.getDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_LICENSE_URL, "")));
        xmlSerializerNewSerializer.endTag("", "clip_drmLicenseUrl");
        xmlSerializerNewSerializer.startTag("", "clip_drmUseL1");
        xmlSerializerNewSerializer.text(iTPMediaDRMAsset.getDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_DRM_USEL1, "1"));
        xmlSerializerNewSerializer.endTag("", "clip_drmUseL1");
        xmlSerializerNewSerializer.startTag("", "clip_drmSavePath");
        xmlSerializerNewSerializer.text(iTPMediaDRMAsset.getDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_SAVE_PATH, ""));
        xmlSerializerNewSerializer.endTag("", "clip_drmSavePath");
        xmlSerializerNewSerializer.startTag("", "clip_drmGuid");
        xmlSerializerNewSerializer.text(iTPMediaDRMAsset.getDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_GUID, ""));
        xmlSerializerNewSerializer.endTag("", "clip_drmGuid");
        xmlSerializerNewSerializer.startTag("", "clip_drmPlatform");
        xmlSerializerNewSerializer.text(iTPMediaDRMAsset.getDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_PLATFORM, ""));
        xmlSerializerNewSerializer.endTag("", "clip_drmPlatform");
        xmlSerializerNewSerializer.startTag("", "clip_drmAppVersion");
        xmlSerializerNewSerializer.text(iTPMediaDRMAsset.getDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_APPVER, ""));
        xmlSerializerNewSerializer.endTag("", "clip_drmAppVersion");
        xmlSerializerNewSerializer.startTag("", "clip_drmCookie");
        xmlSerializerNewSerializer.text(iTPMediaDRMAsset.getDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_COOKIE, ""));
        xmlSerializerNewSerializer.endTag("", "clip_drmCookie");
        xmlSerializerNewSerializer.startTag("", "clip_drmLicenseStandardization");
        xmlSerializerNewSerializer.text(iTPMediaDRMAsset.getDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_LICENSE_STANDARDIZATION, "0"));
        xmlSerializerNewSerializer.endTag("", "clip_drmLicenseStandardization");
        xmlSerializerNewSerializer.startTag("", "clip_drmCommonKey");
        xmlSerializerNewSerializer.text(iTPMediaDRMAsset.getDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_EXT_X_KEY, ""));
        xmlSerializerNewSerializer.endTag("", "clip_drmCommonKey");
        Map<String, String> licenseHttpHeaders = iTPMediaDRMAsset.getLicenseHttpHeaders();
        StringBuilder sb6 = new StringBuilder();
        if (licenseHttpHeaders != null && !licenseHttpHeaders.isEmpty()) {
            xmlSerializerNewSerializer.startTag("", "clip_drmLicenseHttpHeaders");
            for (Map.Entry<String, String> entry : licenseHttpHeaders.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    try {
                        String strEncodeToString = Base64.encodeToString(entry.getValue().getBytes(), 2);
                        sb6.append(entry.getKey());
                        sb6.append(":");
                        sb6.append(strEncodeToString);
                        sb6.append(";");
                    } catch (AssertionError unused) {
                    }
                }
            }
            xmlSerializerNewSerializer.text(sb6.toString());
            xmlSerializerNewSerializer.endTag("", "clip_drmLicenseHttpHeaders");
        }
        xmlSerializerNewSerializer.startTag("", "clip_preferredProperty");
        appendWithPreferredProperty(xmlSerializerNewSerializer, iTPMediaDRMAsset);
        xmlSerializerNewSerializer.endTag("", "clip_preferredProperty");
        xmlSerializerNewSerializer.endTag("", "track_clip");
        xmlSerializerNewSerializer.endTag("", "av_track");
        xmlSerializerNewSerializer.endTag("", "av_tracks");
        xmlSerializerNewSerializer.endTag("", "assets");
        xmlSerializerNewSerializer.endDocument();
        return stringWriter.toString();
    }

    public static String buildXmlPathFromMediaTrackClip(ITPMediaTrackClip iTPMediaTrackClip, ITPMediaTrackClip iTPMediaTrackClip2) throws IllegalStateException, IOException, IllegalArgumentException {
        if (iTPMediaTrackClip == null && iTPMediaTrackClip2 == null) {
            return "";
        }
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        StringWriter stringWriter = new StringWriter();
        xmlSerializerNewSerializer.setOutput(stringWriter);
        xmlSerializerNewSerializer.startDocument(rv.f32703b, Boolean.TRUE);
        xmlSerializerNewSerializer.startTag("", "assets");
        if (iTPMediaTrackClip != null && iTPMediaTrackClip.getMediaType() == 2) {
            xmlSerializerNewSerializer.startTag("", "video_tracks");
            xmlSerializerNewSerializer.startTag("", "video_track");
            dealWithClipInfo(xmlSerializerNewSerializer, iTPMediaTrackClip);
            xmlSerializerNewSerializer.endTag("", "video_track");
            xmlSerializerNewSerializer.endTag("", "video_tracks");
        }
        if (iTPMediaTrackClip2 != null && iTPMediaTrackClip2.getMediaType() == 3) {
            xmlSerializerNewSerializer.startTag("", "audio_tracks");
            xmlSerializerNewSerializer.startTag("", "audio_track");
            dealWithClipInfo(xmlSerializerNewSerializer, iTPMediaTrackClip2);
            xmlSerializerNewSerializer.endTag("", "audio_track");
            xmlSerializerNewSerializer.endTag("", "audio_tracks");
        }
        xmlSerializerNewSerializer.endTag("", "assets");
        xmlSerializerNewSerializer.endDocument();
        return stringWriter.toString();
    }

    public static String buildXmlPathFromRtcAsset(ITPMediaRTCAsset iTPMediaRTCAsset) throws IllegalStateException, IOException, IllegalArgumentException {
        if (iTPMediaRTCAsset == null) {
            return "";
        }
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        StringWriter stringWriter = new StringWriter();
        xmlSerializerNewSerializer.setOutput(stringWriter);
        xmlSerializerNewSerializer.startDocument(rv.f32703b, Boolean.TRUE);
        xmlSerializerNewSerializer.startTag("", "assets");
        xmlSerializerNewSerializer.startTag("", "av_tracks");
        xmlSerializerNewSerializer.startTag("", "av_track");
        xmlSerializerNewSerializer.startTag("", "track_clip");
        xmlSerializerNewSerializer.startTag("", "clip_id");
        xmlSerializerNewSerializer.text(Integer.toString(0));
        xmlSerializerNewSerializer.endTag("", "clip_id");
        xmlSerializerNewSerializer.startTag("", "clip_placeHolder");
        xmlSerializerNewSerializer.text("0");
        xmlSerializerNewSerializer.endTag("", "clip_placeHolder");
        xmlSerializerNewSerializer.startTag("", "clip_path");
        xmlSerializerNewSerializer.text(filterXmlIllegalString(iTPMediaRTCAsset.getRtcStreamUrl()));
        xmlSerializerNewSerializer.endTag("", "clip_path");
        xmlSerializerNewSerializer.startTag("", "clip_rtcServerUrl");
        xmlSerializerNewSerializer.text(filterXmlIllegalString(iTPMediaRTCAsset.getRtcServerUrl()));
        xmlSerializerNewSerializer.endTag("", "clip_rtcServerUrl");
        xmlSerializerNewSerializer.startTag("", "clip_rtcSdpExchangeType");
        xmlSerializerNewSerializer.text(Integer.toString(iTPMediaRTCAsset.getRtcSdpExchangeType()));
        xmlSerializerNewSerializer.endTag("", "clip_rtcSdpExchangeType");
        xmlSerializerNewSerializer.startTag("", "clip_preferredProperty");
        appendWithPreferredProperty(xmlSerializerNewSerializer, iTPMediaRTCAsset);
        xmlSerializerNewSerializer.endTag("", "clip_preferredProperty");
        xmlSerializerNewSerializer.endTag("", "track_clip");
        xmlSerializerNewSerializer.endTag("", "av_track");
        xmlSerializerNewSerializer.endTag("", "av_tracks");
        xmlSerializerNewSerializer.endTag("", "assets");
        xmlSerializerNewSerializer.endDocument();
        return stringWriter.toString();
    }

    public static String buildXmlPathFromTrackInfo(List<ITPMediaTrackClip> list, int i16) throws IllegalStateException, IOException, IllegalArgumentException {
        String str;
        String str2;
        if (TPCommonUtils.isEmpty(list)) {
            return "";
        }
        if (i16 == 1) {
            str = "av_tracks";
            str2 = "av_track";
        } else if (i16 == 2) {
            str = "video_tracks";
            str2 = "video_track";
        } else {
            if (i16 != 3) {
                return "";
            }
            str = "audio_tracks";
            str2 = "audio_track";
        }
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        StringWriter stringWriter = new StringWriter();
        xmlSerializerNewSerializer.setOutput(stringWriter);
        xmlSerializerNewSerializer.startDocument(rv.f32703b, Boolean.TRUE);
        xmlSerializerNewSerializer.startTag("", "assets");
        buildWithTrackClipWithTags(xmlSerializerNewSerializer, list, str, str2);
        xmlSerializerNewSerializer.endTag("", "assets");
        xmlSerializerNewSerializer.endDocument();
        return stringWriter.toString();
    }

    public static String buildXmlPathFromUrlAsset(ITPMediaUrlAsset iTPMediaUrlAsset) throws IllegalStateException, IOException, IllegalArgumentException {
        if (iTPMediaUrlAsset == null) {
            return "";
        }
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        StringWriter stringWriter = new StringWriter();
        xmlSerializerNewSerializer.setOutput(stringWriter);
        xmlSerializerNewSerializer.startDocument(rv.f32703b, Boolean.TRUE);
        xmlSerializerNewSerializer.startTag("", "assets");
        xmlSerializerNewSerializer.startTag("", "av_tracks");
        xmlSerializerNewSerializer.startTag("", "av_track");
        xmlSerializerNewSerializer.startTag("", "track_clip");
        xmlSerializerNewSerializer.startTag("", "clip_id");
        xmlSerializerNewSerializer.text(Integer.toString(0));
        xmlSerializerNewSerializer.endTag("", "clip_id");
        xmlSerializerNewSerializer.startTag("", "clip_placeHolder");
        xmlSerializerNewSerializer.text("0");
        xmlSerializerNewSerializer.endTag("", "clip_placeHolder");
        xmlSerializerNewSerializer.startTag("", "clip_path");
        xmlSerializerNewSerializer.text(filterXmlIllegalString(iTPMediaUrlAsset.getStreamUrl()));
        xmlSerializerNewSerializer.endTag("", "clip_path");
        xmlSerializerNewSerializer.startTag("", "clip_preferredProperty");
        appendWithPreferredProperty(xmlSerializerNewSerializer, iTPMediaUrlAsset);
        xmlSerializerNewSerializer.endTag("", "clip_preferredProperty");
        xmlSerializerNewSerializer.endTag("", "track_clip");
        xmlSerializerNewSerializer.endTag("", "av_track");
        xmlSerializerNewSerializer.endTag("", "av_tracks");
        xmlSerializerNewSerializer.endTag("", "assets");
        xmlSerializerNewSerializer.endDocument();
        return stringWriter.toString();
    }

    public static String buildXmlPathFromVideoClip(ITPMediaTrackClip iTPMediaTrackClip) throws IllegalStateException, IOException, IllegalArgumentException {
        if (iTPMediaTrackClip == null || iTPMediaTrackClip.getMediaType() != 2) {
            return "";
        }
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        StringWriter stringWriter = new StringWriter();
        xmlSerializerNewSerializer.setOutput(stringWriter);
        xmlSerializerNewSerializer.startDocument(rv.f32703b, Boolean.TRUE);
        xmlSerializerNewSerializer.startTag("", "assets");
        xmlSerializerNewSerializer.startTag("", "video_tracks");
        xmlSerializerNewSerializer.startTag("", "video_track");
        dealWithClipInfo(xmlSerializerNewSerializer, iTPMediaTrackClip);
        xmlSerializerNewSerializer.endTag("", "video_track");
        xmlSerializerNewSerializer.endTag("", "video_tracks");
        xmlSerializerNewSerializer.endTag("", "assets");
        xmlSerializerNewSerializer.endDocument();
        return stringWriter.toString();
    }

    private static void dealClipWithInterval(XmlSerializer xmlSerializer, ITPMediaTrackClip iTPMediaTrackClip, long j16) throws IllegalStateException, IOException, IllegalArgumentException {
        if (iTPMediaTrackClip instanceof TPEmptyTrackClip) {
            dealEmptyTrackClip(xmlSerializer, iTPMediaTrackClip, j16);
        } else if (iTPMediaTrackClip instanceof TPMediaCompositionTrackClip) {
            dealNormalTrackClip(xmlSerializer, iTPMediaTrackClip, j16);
        }
    }

    private static void dealEmptyTrackClip(XmlSerializer xmlSerializer, ITPMediaTrackClip iTPMediaTrackClip, long j16) throws IllegalStateException, IOException, IllegalArgumentException {
        xmlSerializer.startTag("", "track_clip");
        xmlSerializer.startTag("", "clip_id");
        xmlSerializer.text(Integer.toString(iTPMediaTrackClip.getClipId()));
        xmlSerializer.endTag("", "clip_id");
        xmlSerializer.startTag("", "clip_placeHolder");
        xmlSerializer.text("1");
        xmlSerializer.endTag("", "clip_placeHolder");
        xmlSerializer.startTag("", "clip_playTimeMs");
        if (j16 > 0) {
            xmlSerializer.text(Long.toString(iTPMediaTrackClip.getOriginalDurationMs() - j16));
        } else {
            xmlSerializer.text(Long.toString(iTPMediaTrackClip.getOriginalDurationMs()));
        }
        xmlSerializer.endTag("", "clip_playTimeMs");
        xmlSerializer.endTag("", "track_clip");
    }

    private static void dealNormalTrackClip(XmlSerializer xmlSerializer, ITPMediaTrackClip iTPMediaTrackClip, long j16) throws IllegalStateException, IOException, IllegalArgumentException {
        xmlSerializer.startTag("", "track_clip");
        xmlSerializer.startTag("", "clip_id");
        xmlSerializer.text(Integer.toString(iTPMediaTrackClip.getClipId()));
        xmlSerializer.endTag("", "clip_id");
        xmlSerializer.startTag("", "clip_placeHolder");
        xmlSerializer.text("0");
        xmlSerializer.endTag("", "clip_placeHolder");
        xmlSerializer.startTag("", "clip_path");
        xmlSerializer.text(filterXmlIllegalString(iTPMediaTrackClip.getFilePath()));
        xmlSerializer.endTag("", "clip_path");
        xmlSerializer.startTag("", "clip_startTimeMs");
        xmlSerializer.text(Long.toString(iTPMediaTrackClip.getStartTimeMs()));
        xmlSerializer.endTag("", "clip_startTimeMs");
        xmlSerializer.startTag("", "clip_durationMs");
        xmlSerializer.text(Long.toString(iTPMediaTrackClip.getOriginalDurationMs()));
        xmlSerializer.endTag("", "clip_durationMs");
        if (j16 > 0) {
            long endTimeMs = iTPMediaTrackClip.getEndTimeMs() - j16;
            long originalDurationMs = iTPMediaTrackClip.getOriginalDurationMs() - j16;
            xmlSerializer.startTag("", "clip_endTimeMs");
            xmlSerializer.text(Long.toString(endTimeMs));
            xmlSerializer.endTag("", "clip_endTimeMs");
            xmlSerializer.startTag("", "clip_playTimeMs");
            xmlSerializer.text(Long.toString(originalDurationMs));
            xmlSerializer.endTag("", "clip_playTimeMs");
        } else {
            xmlSerializer.startTag("", "clip_endTimeMs");
            xmlSerializer.text(Long.toString(iTPMediaTrackClip.getEndTimeMs()));
            xmlSerializer.endTag("", "clip_endTimeMs");
            xmlSerializer.startTag("", "clip_playTimeMs");
            xmlSerializer.text(Long.toString(iTPMediaTrackClip.getOriginalDurationMs()));
            xmlSerializer.endTag("", "clip_playTimeMs");
        }
        xmlSerializer.endTag("", "track_clip");
    }

    private static void dealWithClipInfo(XmlSerializer xmlSerializer, ITPMediaTrackClip iTPMediaTrackClip) throws IllegalStateException, IOException, IllegalArgumentException {
        dealClipWithInterval(xmlSerializer, iTPMediaTrackClip, 0L);
    }

    private static void dealWithTrackInfo(XmlSerializer xmlSerializer, List<ITPMediaTrack> list, int i16, long j16) throws IllegalStateException, IOException, IllegalArgumentException {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    String trackTagWithMediaType = getTrackTagWithMediaType(i16, true);
                    String trackTagWithMediaType2 = getTrackTagWithMediaType(i16, false);
                    xmlSerializer.startTag("", trackTagWithMediaType);
                    for (ITPMediaTrack iTPMediaTrack : list) {
                        if (iTPMediaTrack.getMediaType() == i16) {
                            xmlSerializer.startTag("", trackTagWithMediaType2);
                            xmlSerializer.startTag("", "track_id");
                            xmlSerializer.text(Integer.toString(iTPMediaTrack.getTrackId()));
                            xmlSerializer.endTag("", "track_id");
                            if (i16 != 1 && TPMediaCompositionHelper.composition_duration_strategy.equals("base_audio") && iTPMediaTrack.getTimelineDurationMs() > j16) {
                                Iterator<ITPMediaTrackClip> it = iTPMediaTrack.getAllTrackClips().iterator();
                                long originalDurationMs = 0;
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    ITPMediaTrackClip next = it.next();
                                    originalDurationMs += next.getOriginalDurationMs();
                                    if (originalDurationMs > j16) {
                                        dealClipWithInterval(xmlSerializer, next, originalDurationMs - j16);
                                        break;
                                    }
                                    dealWithClipInfo(xmlSerializer, next);
                                }
                            } else {
                                Iterator<ITPMediaTrackClip> it5 = iTPMediaTrack.getAllTrackClips().iterator();
                                while (it5.hasNext()) {
                                    dealWithClipInfo(xmlSerializer, it5.next());
                                }
                            }
                            xmlSerializer.endTag("", trackTagWithMediaType2);
                        }
                    }
                    xmlSerializer.endTag("", trackTagWithMediaType);
                }
            } catch (IOException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
    }

    private static String filterXmlIllegalString(String str) {
        return str.replaceAll("[^\t\r\n -\ud7ff\ue000-\ufffd\u10000-\u10ffff]+", "");
    }

    private static String getTrackTagWithMediaType(int i16, boolean z16) {
        return i16 == 1 ? z16 ? "av_tracks" : "av_track" : i16 == 2 ? z16 ? "video_tracks" : "video_track" : i16 == 3 ? z16 ? "audio_tracks" : "audio_track" : "";
    }
}
