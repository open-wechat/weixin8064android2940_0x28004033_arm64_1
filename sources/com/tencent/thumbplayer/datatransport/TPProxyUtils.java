package com.tencent.thumbplayer.datatransport;

import android.text.TextUtils;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadParam;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.utils.TPCommonUtils;
import com.tencent.thumbplayer.utils.TPLogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes15.dex */
public class TPProxyUtils {
    public static final String PROXY_SO_NAME = "DownloadProxy";
    public static final String TAG = "TPProxyUtils";

    public static TPDownloadParam convertProxyDownloadParams(String str, TPDownloadParamData tPDownloadParamData, Map<String, String> map, Map<String, Object> map2) {
        ArrayList<Map<String, String>> urlCdnidHttpHeaderList;
        ArrayList<Map<String, String>> arrayList = null;
        if (tPDownloadParamData == null) {
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(str);
            return new TPDownloadParam(arrayList2, 0, null);
        }
        ArrayList<String> arrayList3 = new ArrayList<>();
        if (tPDownloadParamData.getUrlCdnidList() == null || tPDownloadParamData.getUrlCdnidList().isEmpty()) {
            if (TextUtils.isEmpty(str)) {
                arrayList3.add(tPDownloadParamData.url);
            } else {
                arrayList3.add(str);
            }
            String[] bakUrl = tPDownloadParamData.getBakUrl();
            if (bakUrl != null && bakUrl.length > 0) {
                for (int i16 = 0; i16 < bakUrl.length; i16++) {
                    if (!TextUtils.isEmpty(bakUrl[i16])) {
                        arrayList3.add(bakUrl[i16]);
                    }
                }
            }
            if (map != null) {
                arrayList = new ArrayList<>();
                arrayList.add(map);
            }
            urlCdnidHttpHeaderList = arrayList;
        } else {
            arrayList3 = tPDownloadParamData.getUrlCdnidList();
            urlCdnidHttpHeaderList = tPDownloadParamData.getUrlCdnidHttpHeaderList();
        }
        HashMap map3 = new HashMap();
        if (!TextUtils.isEmpty(tPDownloadParamData.getFlowId())) {
            TPLogUtil.i(TAG, tPDownloadParamData.getFlowId());
            map3.put(TPDownloadProxyEnum.DLPARAM_PLAY_FLOWID, tPDownloadParamData.getFlowId());
        }
        if (tPDownloadParamData.getUrlExpireTime() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_URL_EXPIRE_TIME, Integer.valueOf(tPDownloadParamData.getUrlExpireTime()));
        }
        if (tPDownloadParamData.getFileSize() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_FILE_SIZE, Long.valueOf(tPDownloadParamData.getFileSize()));
        }
        if (tPDownloadParamData.getFileDuration() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_FILE_DURATION, Long.valueOf(tPDownloadParamData.getFileDuration()));
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getDownloadFileID())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_PLAY_KEYID, tPDownloadParamData.getDownloadFileID());
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getVid())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_VID, tPDownloadParamData.getVid());
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getPlayDefinition())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_PLAY_DEFINITION, tPDownloadParamData.getPlayDefinition());
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getCurrentFormat())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_CURRENT_FORMAT, tPDownloadParamData.getCurrentFormat());
        }
        if (tPDownloadParamData.getCurrentFormatID() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_CURRENT_FORMATID, Integer.valueOf(tPDownloadParamData.getCurrentFormatID()));
        }
        if (!TPCommonUtils.isEmpty(tPDownloadParamData.getFormatInfo())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_FORMAT_INFO, tPDownloadParamData.getFormatInfo());
        }
        if (tPDownloadParamData.getBandwidthLevel() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_BAND_WIDTH_LEVEL, Integer.valueOf(tPDownloadParamData.getBandwidthLevel()));
        }
        map3.put(TPDownloadProxyEnum.DLPARAM_SOURCE_IS_CHARGE, Boolean.valueOf(tPDownloadParamData.isCharge()));
        map3.put(TPDownloadProxyEnum.DLPARAM_CACHE_NEED_ENCRYPT, Boolean.valueOf(tPDownloadParamData.isNeedEncryptCache()));
        map3.put(TPDownloadProxyEnum.DLPARAM_IS_OFFLINE, Boolean.valueOf(tPDownloadParamData.isOffline()));
        map3.put(TPDownloadProxyEnum.DLPARAM_ENABLE_EXPAND_DOWNLOAD_URL, Boolean.valueOf(tPDownloadParamData.isExtraParam()));
        if (urlCdnidHttpHeaderList != null && !urlCdnidHttpHeaderList.isEmpty()) {
            map3.put(TPDownloadProxyEnum.DLPARAM_URL_HEADER, urlCdnidHttpHeaderList);
        }
        if (tPDownloadParamData.getPreloadSize() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_PRELOAD_SIZE, Long.valueOf(tPDownloadParamData.getPreloadSize()));
        }
        if (tPDownloadParamData.getPreloadDuration() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_PRELOAD_DURATION, Long.valueOf(tPDownloadParamData.getPreloadDuration()));
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getSavePath())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_SAVE_PATH, tPDownloadParamData.getSavePath());
        }
        if (tPDownloadParamData.getStarTimeMS() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_PLAY_START_TIME, Integer.valueOf(tPDownloadParamData.getStarTimeMS()));
        }
        if (tPDownloadParamData.getEndTimeMS() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_PLAY_END_TIME, Integer.valueOf(tPDownloadParamData.getEndTimeMS()));
        }
        if (tPDownloadParamData.getClipCount() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_PLAY_CLIP_COUNT, Integer.valueOf(tPDownloadParamData.getClipCount()));
        }
        if (tPDownloadParamData.getClipNo() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_PLAY_CLIP_NO, Integer.valueOf(tPDownloadParamData.getClipNo()));
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getBase())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_VINFO_BASE, tPDownloadParamData.getBase());
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getLinkVid())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_VINFO_LINK_VID, tPDownloadParamData.getLinkVid());
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getFileMD5())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_FILE_MD5, tPDownloadParamData.getFileMD5());
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getM3u8())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_VINFO_M3U8, tPDownloadParamData.getM3u8());
        }
        if (tPDownloadParamData.getTm() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_VINFO_TM, Long.valueOf(tPDownloadParamData.getTm()));
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getNonce())) {
            TPLogUtil.i(TAG, "nonce:" + tPDownloadParamData.getNonce());
            map3.put(TPDownloadProxyEnum.DLPARAM_NONCE, tPDownloadParamData.getNonce());
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getDecKey())) {
            TPLogUtil.i(TAG, "encrypt stream key:" + tPDownloadParamData.getDecKey());
            map3.put(TPDownloadProxyEnum.DLPARAM_ENCRYPT_STREAM_KEY, tPDownloadParamData.getDecKey());
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getRandoms())) {
            TPLogUtil.i(TAG, "encrypt randoms:" + tPDownloadParamData.getRandoms());
            map3.put(TPDownloadProxyEnum.DLPARAM_ENCRYPT_STREAM_RANDOMS, tPDownloadParamData.getRandoms());
        }
        map3.put(TPDownloadProxyEnum.DLPARAM_VINFO_FP2P, Integer.valueOf(tPDownloadParamData.getFp2p()));
        if (tPDownloadParamData.getTestid() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_VINFO_TESTID, Integer.valueOf(tPDownloadParamData.getTestid()));
        }
        if (tPDownloadParamData.getExceptDelay() > 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_EXPECT_DELAY_TIME, Integer.valueOf(tPDownloadParamData.getExceptDelay()));
        }
        if (tPDownloadParamData.getSecondaryM3u8List() != null) {
            map3.put(TPDownloadProxyEnum.DLPARAM_VINFO_SECONDARY_M3U8_LIST, tPDownloadParamData.getSecondaryM3u8List());
        }
        if (tPDownloadParamData.getPreloadHttpStartTimeMs() >= 0) {
            map3.put(TPDownloadProxyEnum.DLPARAM_PREPARE_HTTP_START_TIME, Long.valueOf(tPDownloadParamData.getPreloadHttpStartTimeMs()));
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getSceneId())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_SCENE_ID, tPDownloadParamData.getSceneId());
        }
        if (!TextUtils.isEmpty(tPDownloadParamData.getPcdnChargeId())) {
            map3.put(TPDownloadProxyEnum.DLPARAM_PCDN_CHARGE_ID, tPDownloadParamData.getPcdnChargeId());
        }
        map3.put(TPDownloadProxyEnum.DLPARAM_CACHE_COPY_FIRST, Boolean.valueOf(tPDownloadParamData.isCacheCopyFirst()));
        map3.put(TPDownloadProxyEnum.DLPARAM_NEED_FLOW_CONTROL, Boolean.valueOf(tPDownloadParamData.isNeedFlowControl()));
        if (!TPCommonUtils.isEmpty(tPDownloadParamData.getExtInfoMap())) {
            map3.putAll(tPDownloadParamData.getExtInfoMap());
        }
        map3.put(TPDownloadProxyEnum.DLPARAM_FORMAT_NODES, tPDownloadParamData.getDefInfoList());
        if (map2 != null && !map2.isEmpty()) {
            map3.putAll(map2);
        }
        if (tPDownloadParamData.getPcdnUrlList() != null && !tPDownloadParamData.getPcdnUrlList().isEmpty()) {
            StringBuilder sb6 = new StringBuilder("");
            Iterator<String> it = tPDownloadParamData.getPcdnUrlList().iterator();
            while (it.hasNext()) {
                sb6.append(it.next());
                sb6.append(";");
            }
            if (sb6.length() > 0) {
                sb6.deleteCharAt(sb6.length() - 1);
            }
            TPLogUtil.i(TAG, "pcdn url list: " + sb6.toString());
            map3.put(TPDownloadProxyEnum.DLPARAM_PCDN_URLS, sb6.toString());
        }
        if (tPDownloadParamData.getPcdnVtList() != null && !tPDownloadParamData.getPcdnVtList().isEmpty()) {
            StringBuilder sb7 = new StringBuilder("");
            Iterator<Integer> it5 = tPDownloadParamData.getPcdnVtList().iterator();
            while (it5.hasNext()) {
                sb7.append(it5.next().intValue());
                sb7.append(";");
            }
            if (sb7.length() > 0) {
                sb7.deleteCharAt(sb7.length() - 1);
            }
            map3.put(TPDownloadProxyEnum.DLPARAM_PCDN_VTS, sb7.toString());
        }
        List<Map<String, String>> headersList = tPDownloadParamData.getHeadersList();
        if (headersList != null && !headersList.isEmpty()) {
            map3.put(TPDownloadProxyEnum.DLPARAM_URL_HEADER, headersList);
        }
        return new TPDownloadParam(arrayList3, TPProxyEnumUtils.dlType2Inner(tPDownloadParamData.getDlType()), map3);
    }
}
